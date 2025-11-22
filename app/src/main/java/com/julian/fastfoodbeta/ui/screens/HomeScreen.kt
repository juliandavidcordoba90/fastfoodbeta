package com.julian.fastfoodbeta.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.julian.fastfoodbeta.data.Restaurant
import com.julian.fastfoodbeta.data.RestaurantRepository
import com.julian.fastfoodbeta.ui.components.FastFoodLogo
import com.julian.fastfoodbeta.ui.theme.FastFoodbetaTheme
import com.julian.fastfoodbeta.ui.theme.DarkBlue40
import com.julian.fastfoodbeta.ui.theme.LightGray40
import com.julian.fastfoodbeta.ui.theme.Orange40

@Composable
fun HomeScreen(
    userName: String,
    restaurants: List<Restaurant>,
    onLogoutClick: () -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    val featuredRestaurants = remember(restaurants) { restaurants.filter { it.isFeatured } }
    val filteredRestaurants = remember(searchQuery, restaurants) {
        if (searchQuery.isBlank()) {
            restaurants
        } else {
            restaurants.filter { restaurant ->
                val query = searchQuery.lowercase()
                restaurant.name.lowercase().contains(query) ||
                        restaurant.address.lowercase().contains(query) ||
                        restaurant.tags.any { it.lowercase().contains(query) } ||
                        restaurant.description.lowercase().contains(query)
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGray40),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            HeaderSection(userName = userName)
        }

        item {
            SearchSection(
                query = searchQuery,
                onQueryChange = { searchQuery = it }
            )
        }

        if (featuredRestaurants.isNotEmpty()) {
            item {
                Text(
                    text = "Imperdibles en Pasto",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue40
                )
            }

            item {
                FeaturedCarousel(restaurants = featuredRestaurants)
            }
        }

        item {
            Text(
                text = "Resultados (${filteredRestaurants.size})",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = DarkBlue40
            )
        }

        if (filteredRestaurants.isEmpty()) {
            item {
                EmptyState(query = searchQuery)
            }
        } else {
            items(filteredRestaurants, key = { it.id }) { restaurant ->
                RestaurantCard(restaurant = restaurant)
            }
        }

        item {
            Button(
                onClick = onLogoutClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Text(
                    text = "Cerrar sesión",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun HeaderSection(userName: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Hola, $userName",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = DarkBlue40
            )
            Text(
                text = "Descubre restaurantes en Pasto",
                style = MaterialTheme.typography.bodyLarge,
                color = DarkBlue40.copy(alpha = 0.7f)
            )
        }
        Surface(
            tonalElevation = 6.dp,
            shape = CircleShape,
            color = Color.White
        ) {
            FastFoodLogo(
                modifier = Modifier.padding(8.dp),
                size = 56
            )
        }
    }
}

@Composable
private fun SearchSection(
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("Buscar por nombre, barrio o especialidad") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Orange40,
            cursorColor = Orange40,
            focusedTrailingIconColor = Orange40,
            focusedLabelColor = Orange40
        )
    )
}

@Composable
private fun FeaturedCarousel(restaurants: List<Restaurant>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(restaurants, key = { it.id }) { restaurant ->
            FeaturedBanner(restaurant = restaurant)
        }
    }
}

@Composable
private fun FeaturedBanner(restaurant: Restaurant) {
    Card(
        modifier = Modifier
            .size(width = 260.dp, height = 160.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box {
            AsyncImage(
                model = restaurant.imageUrl,
                contentDescription = restaurant.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                            startY = 100f
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = restaurant.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = restaurant.tags.joinToString(" • "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
private fun RestaurantCard(restaurant: Restaurant) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = restaurant.imageUrl,
                    contentDescription = restaurant.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(88.dp)
                        .clip(RoundedCornerShape(18.dp))
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = restaurant.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue40
                    )
                    Text(
                        text = restaurant.city,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkBlue40.copy(alpha = 0.7f)
                    )
                    Text(
                        text = restaurant.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkBlue40.copy(alpha = 0.8f),
                        maxLines = 2
                    )
                }
            }

            TagRow(tags = restaurant.tags)

            InfoRow(
                label = "Horario",
                value = restaurant.openingHours
            )
            InfoRow(
                label = "Dirección",
                value = restaurant.address
            )
            InfoRow(
                label = "Contacto",
                value = restaurant.contactNumber
            )
        }
    }
}

@Composable
private fun TagRow(tags: List<String>) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        tags.take(3).forEach { tag ->
            Text(
                text = tag,
                style = MaterialTheme.typography.labelSmall,
                color = Orange40,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(Orange40.copy(alpha = 0.1f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = DarkBlue40.copy(alpha = 0.7f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            color = DarkBlue40
        )
    }
}

@Composable
private fun EmptyState(query: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "No encontramos resultados",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = DarkBlue40
            )
            Text(
                text = "Prueba con otro nombre, barrio o especialidad${if (query.isNotBlank()) " para \"$query\"" else ""}.",
                style = MaterialTheme.typography.bodyLarge,
                color = DarkBlue40.copy(alpha = 0.7f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    FastFoodbetaTheme {
        HomeScreen(
            userName = "Mariana",
            restaurants = RestaurantRepository.restaurants
        )
    }
}


package com.julian.fastfoodbeta.data

data class Restaurant(
    val id: Int,
    val name: String,
    val description: String,
    val address: String,
    val openingHours: String,
    val contactNumber: String,
    val imageUrl: String,
    val tags: List<String>,
    val city: String = "Pasto, Colombia",
    val isFeatured: Boolean = false
)

object RestaurantRepository {
    val restaurants: List<Restaurant> = listOf(
        Restaurant(
            id = 1,
            name = "La Casona Pastusa",
            description = "Comida típica nariñense con cuy, empanadas de añejo y sopas ancestrales.",
            address = "Cra. 25 #17-36, Centro Histórico",
            openingHours = "09:00 a. m. - 10:00 p. m.",
            contactNumber = "+57 317 555 2234",
            imageUrl = "https://images.unsplash.com/photo-1470337458703-46ad1756a187?auto=format&fit=crop&w=1200&q=80",
            tags = listOf("Típico", "Familiar", "Fogón de leña"),
            isFeatured = true
        ),
        Restaurant(
            id = 2,
            name = "El Arca del Sabor",
            description = "Parrilla moderna con cortes madurados, cervezas artesanales y vista al Galeras.",
            address = "Av. Colombia #6-25, Barrio Venecia",
            openingHours = "12:00 m. - 11:00 p. m.",
            contactNumber = "+57 320 888 1199",
            imageUrl = "https://images.unsplash.com/photo-1559339352-11d035aa65de?auto=format&fit=crop&w=1200&q=80",
            tags = listOf("Parrilla", "Terraza", "Música en vivo"),
            isFeatured = true
        ),
        Restaurant(
            id = 3,
            name = "Chakana Andina",
            description = "Fusión peruano-colombiana con ceviches, quinua y postres de maracuyá.",
            address = "Calle 18 #22-45, Barrio Palermo",
            openingHours = "01:00 p. m. - 11:30 p. m.",
            contactNumber = "+57 315 774 0085",
            imageUrl = "https://images.unsplash.com/photo-1546069901-ba9599a7e63c?auto=format&fit=crop&w=1200&q=80",
            tags = listOf("Fusión", "Pisco Bar", "Veggie friendly")
        ),
        Restaurant(
            id = 4,
            name = "La Fogata de Juan",
            description = "Asados campestres, trucha fresca y café especial en medio de naturaleza.",
            address = "Kilómetro 5 vía Pasto-Obonuco",
            openingHours = "10:00 a. m. - 09:00 p. m.",
            contactNumber = "+57 301 566 4410",
            imageUrl = "https://images.unsplash.com/photo-1455619452474-d2be8b1e70cd?auto=format&fit=crop&w=1200&q=80",
            tags = listOf("Campestre", "Fogón", "Café de origen"),
            isFeatured = true
        ),
        Restaurant(
            id = 5,
            name = "Dulce y Sal Pasto",
            description = "Panadería creativa con postres de nariño, brunch y café de origen.",
            address = "Cra. 27 #15-78, Barrio Champagnat",
            openingHours = "07:30 a. m. - 08:30 p. m.",
            contactNumber = "+57 300 225 9001",
            imageUrl = "https://images.unsplash.com/photo-1481833761820-0509d3217039?auto=format&fit=crop&w=1200&q=80",
            tags = listOf("Brunch", "Panadería", "Café especial")
        )
    )
}


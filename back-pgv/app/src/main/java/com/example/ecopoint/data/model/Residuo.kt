package com.example.ecopoint.data.model

data class Residuo(
    val idResiduo: Int? = null,
    val nombre: String,
    val categoria: String
) {
    // No viene de la API: se deduce de la categoría, como en la web.
    // AJUSTA los textos si tus categorías se llaman distinto.
    val contenedor: String
        get() {
            val c = categoria.lowercase()
            return when {
                "envase" in c || "plástico" in c || "plastico" in c -> "Amarillo"
                "papel" in c || "cartón" in c || "carton" in c -> "Azul"
                "vidrio" in c -> "Verde"
                "orgánico" in c || "organico" in c -> "Marrón"
                "especial" in c -> "Punto limpio"
                else -> "Gris"
            }
        }
}
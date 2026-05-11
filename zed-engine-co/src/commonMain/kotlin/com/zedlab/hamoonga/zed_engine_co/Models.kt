package com.zedlab.hamoonga.zed_engine_co


/**
 * This represents a home being sold or rented in Zambia.
 */
data class HomeListing(
    val id: String,          // Unique ID for the house
    val price: Double,       // e.g., 5000.0
    val area: String,        // e.g., "Chelston", "Avondale", "Kitwe"
    val bedrooms: Int,       // e.g., 3
    val hasBorehole: Boolean,// Important for Zambian utility needs
    val imageUrl: String     // Link to the photo of the house
)

/**
 *
 * This represents what a user is looking for.
 * Instead of searching, the user "subscribes" to this wish.
 */
data class UserWish(
    val userId: String,
    val maxPrice: Double,    // The most they are willing to pay
    val targetArea: String,  // Where they want to live
    val minBedrooms: Int     // Minimum rooms needed
)
package com.zedlab.hamoonga.zed_engine_co



class MatchingEngine {

    // The "Brain" function
    fun checkMatch(home: HomeListing, wish: UserWish): Boolean {
        val areaMatch = home.area.equals(wish.targetArea, ignoreCase = true)
        val priceMatch = home.price <= wish.maxPrice
        val roomMatch = home.bedrooms >= wish.minBedrooms

        // If all three are true, the engine triggers a "Match!"
        return areaMatch && priceMatch && roomMatch
    }
}
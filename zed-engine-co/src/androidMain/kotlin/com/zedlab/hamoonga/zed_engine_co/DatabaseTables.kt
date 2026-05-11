package com.zedlab.hamoonga.zed_engine_co
import org.jetbrains.exposed.sql.Table

object ListingsTable : Table("listings") {
    val id = varchar("id", 50)
    val price = double("price")
    val area = varchar("area", 100)
    val bedrooms = integer("bedrooms")
    val hasBorehole = bool("has_borehole")
    override val primaryKey = PrimaryKey(id)
}

object WishesTable : Table("wishes") {
    val userId = varchar("user_id", 50)
    val targetArea = varchar("target_area", 100)
    val maxPrice = double("max_price")
    val minBedrooms = integer("min_bedrooms")
}
package com.zedlab.hamoonga.zed_engine_co

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.SchemaUtils
class DatabaseManager {
    fun init() {
        try {
            // 1. Force the driver to load
            Class.forName("org.postgresql.Driver")

            // 2. Setup connection properties explicitly
            val props = java.util.Properties()
            props.setProperty("user", "postgres")
            props.setProperty("password", "0964587282joanita")
            props.setProperty("maxResultBuffer", "0") // Force bypass

            // 3. Connect using the properties object
            val url = "jdbc:postgresql://192.168.224.63:5432/zed_utility_db"

            Database.connect({
                java.sql.DriverManager.getConnection(url, props)
            })

            transaction {
                SchemaUtils.create(ListingsTable, WishesTable)
            }
            android.util.Log.d("Z_UTILITY", "Success: Connected!")

        } catch (e: Exception) {
            android.util.Log.e("Z_UTILITY", "Critical Failure: ${e.message}", e)
        }
    }


    // 2. The Engine Action: Save a home and look for people to notify
    fun addHomeAndFindMatches(home: HomeListing): List<String> {
        return transaction {
            // Save the home
            ListingsTable.insert { row ->
                row[ListingsTable.id] = home.id
                row[ListingsTable.price] = home.price
                row[ListingsTable.area] = home.area
                row[ListingsTable.bedrooms] = home.bedrooms
                row[ListingsTable.hasBorehole] = home.hasBorehole
            }

            // IMMEDIATELY find users whose "Wish" matches this home
            val engine = MatchingEngine()

            WishesTable.selectAll().mapNotNull { row ->
                val wish = UserWish(
                    userId = row[WishesTable.userId],
                    maxPrice = row[WishesTable.maxPrice],
                    targetArea = row[WishesTable.targetArea],
                    minBedrooms = row[WishesTable.minBedrooms],
                )

                if (engine.checkMatch(home, wish)) wish.userId else null
            }
        }
    }

    fun saveUserWish(wish: UserWish) {
        transaction {
            // Safe check: ensure table exists before inserting
            SchemaUtils.create(WishesTable)

            WishesTable.insert {
                it[userId] = wish.userId
                it[targetArea] = wish.targetArea
                it[maxPrice] = wish.maxPrice
                it[minBedrooms] = wish.minBedrooms
            }
        }
        println("Database: Wish saved for area ${wish.targetArea}")
    }

}
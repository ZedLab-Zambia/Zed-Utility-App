package com.zedlab.hamoonga.z_utility

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.zedlab.hamoonga.zed_engine_co.UserWish

@Composable
fun WishlistScreen(onWishActivated: (UserWish) -> Unit) {
    var area by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var rooms by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("What home should I find for you?", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(value = area, onValueChange = { area = it }, label = { Text("Area (e.g. Avondale)") })

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Max Price (ZMW)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = rooms,
            onValueChange = { rooms = it },
            label = { Text("Min Bedrooms") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Button(
            onClick = {
                val wish = UserWish("User_1", price.toDoubleOrNull() ?: 0.0, area, rooms.toIntOrNull() ?: 0)
                onWishActivated(wish)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Activate Finding Engine")
        }
    }
}
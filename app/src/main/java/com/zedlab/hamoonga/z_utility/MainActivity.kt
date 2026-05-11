package com.zedlab.hamoonga.z_utility

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.zedlab.hamoonga.z_utility.ui.theme.ZUTILITYTheme
import com.zedlab.hamoonga.zed_engine_co.DatabaseManager
import com.zedlab.hamoonga.zed_engine_co.UserWish
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val engine = DatabaseManager()

        setContent {
            ZUTILITYTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {

                        WishlistScreen(onWishActivated = { wish ->
                            // 1. Immediate visual feedback
                            Toast.makeText(this@MainActivity, "Connecting to MX Linux...", Toast.LENGTH_SHORT).show()

                            lifecycleScope.launch(Dispatchers.IO) {
                                try {
                                    engine.init()
                                    engine.saveUserWish(wish)

                                    // 2. Success feedback back on Main thread
                                    withContext(Dispatchers.Main) {
                                        Toast.makeText(this@MainActivity, "Saved to Database!", Toast.LENGTH_LONG).show()
                                    }
                                } catch (e: Exception) {
                                    // 3. Error logging
                                    println("ENGINE ERROR: ${e.message}")
                                    e.printStackTrace()
                                }
                            }
                        })
                    }
                }
            }
        }
    }
}
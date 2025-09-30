package com.example.acetrade.ecommerce.displays

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.acecommerce.data.models.Product

@Composable
fun ProductDisplay(product: Product){
    Card(modifier = Modifier.fillMaxSize().clickable(onClick = {})) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Row {
                Column {  }
                Column {
                    Row {
                        Text("Product: " + product.name)
                    }
                    Row {
                        Text("Price: " + product.price)
                    }
                    Row {
                        TextButton(onClick = {}) {
                            Text("Order")
                        }
                    }
                }
            }
        }
    }
}
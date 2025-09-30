package com.example.acetrade.ecommerce.displays

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.acecommerce.data.repository.ProductRepoImpl
import com.example.acecommerce.viewmodel.ProductViewModel
import com.example.acecommerce.viewmodel.ProductViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcommerceDashboard(
    navController: NavController,
    viewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(ProductRepoImpl()))
){
    val products by viewModel.products.collectAsState()
    ModalNavigationDrawer(
        drawerContent = {}
    ) {
        Scaffold(topBar = {
            TopAppBar(
                title =  { Text("Ace-State") }
            )}
        ) {padding ->
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(products) { product -> ProductDisplay(
                    product = product
                )
                }
            }
        }
    }
}
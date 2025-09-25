
package com.example.myapplication

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState


@Composable
fun MainScreen(
    navController: NavController,
    viewModel: ShopViewModel
) {
    val cars by viewModel.allCARs.collectAsState(initial = emptyList())
    val cartItems by viewModel.cartItems.collectAsState(initial = emptyList())
    val cartCarIds by remember(cartItems) {
        derivedStateOf {
            cartItems.map { it.carId }.toSet()
        }
    }
    val currentUserId by viewModel.currentUserId.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route



    Scaffold(
        containerColor = androidx.compose.ui.graphics.Color(0xFFE8E6DE),
        bottomBar = {
            BottomNavigationBar(navController, currentUserId, currentRoute)
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(cars, key = { it.id }) { car ->
                val isInCart = car.id in cartCarIds
                val cartItem = cartItems.find { it.carId == car.id }
                CARCard(
                    car = car,
                    isInCart = isInCart,
                    onAddToCart = { viewModel.addToCart(car.id) },
                    onRemoveFromCart = { cartItem?.let { viewModel.deleteCartItem(it) }},
                    onItemClick = { navController.navigate(Screen.Item.createRoute(car.id)) }
                )
            }
        }
    }
}
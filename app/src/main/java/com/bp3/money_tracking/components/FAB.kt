package com.bp3.money_tracking.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController

@Composable
fun FAB(navController: NavController) {
    FloatingActionButton(
        onClick = {
            navController.navigate("add_transaction")
        },
        containerColor = MaterialTheme.colorScheme.secondary,
        shape = CircleShape
    ) {
        Icon(Icons.Filled.Add, "Floating action button.")
    }
}

//@Preview(showBackground = true)
//@Composable
//fun FABPreview(onClick: () -> Unit = {}) {
//    FloatingActionButton(
//        onClick = { onClick() },
//        containerColor = MaterialTheme.colorScheme.primary,
//        shape = CircleShape
//    ) {
//        Icon(Icons.Filled.Add, "Floating action button.")
//    }
//}

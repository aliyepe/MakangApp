package com.example.makangapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.makangapp.ui.theme.MakangAppTheme
import androidx.lifecycle.ViewModel


class profilePage {

    @Composable
    fun ProfileScreen(navController: NavController, viewModel: MainViewModel) {
        ProfilePageContent(
            viewModel = viewModel,
            onBackClick = { navController.popBackStack() },
            bottomBar = { BottomNavigationBar(navController)}
        )
    }

    @Composable
    fun ProfilePageContent(
        viewModel: MainViewModel,
        onBackClick: () -> Unit = {},
        bottomBar: @Composable () -> Unit = {}
    ) {

        val userName = viewModel.userName

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = bottomBar


        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding).fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Spacer(modifier = Modifier.height(24.dp))
                Surface(modifier = Modifier.size(120.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer) {
                    Icon(imageVector = Icons.Default.Person, contentDescription = null, Modifier.padding(24.dp), tint = MaterialTheme.colorScheme.primary)
                }
                Text (
                    text = userName.ifBlank {"User name"},
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    ProfileMenuItem(Icons.Default.History, title = "order history")
                    ProfileMenuItem(Icons.Default.Payment, title = "payment Menthod")
                    ProfileMenuItem(Icons.Default.Settings, title = "Settings")
                }
            }
        }
    }


    @Composable
    fun ProfileMenuItem(icon: ImageVector, title: String) {
        Card(
            modifier = Modifier.fillMaxWidth().clickable { },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(title, fontWeight = FontWeight.Medium)
                Spacer(Modifier.weight(1f))
                Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ProfilePagePreview() {
    MakangAppTheme {
        profilePage().ProfilePageContent(
            viewModel = MainViewModel()
        )
    }
}
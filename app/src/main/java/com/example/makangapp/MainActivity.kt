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
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.makangapp.ui.theme.MakangAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MakangAppTheme {
                val mainViewModel: MainViewModel = viewModel()
                val checkoutViewModel: CheckoutViewModel = viewModel()
                val orderModel: OrderModel = viewModel()

                AppNavigation(mainViewModel, checkoutViewModel, orderModel)
            }
        }
    }
}


@Composable
fun AppNavigation(mainViewModel: MainViewModel, checkoutViewModel: CheckoutViewModel, orderModel: OrderModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable(route = "home") {
            MainScreen(navController, mainViewModel)
        }
        composable(route = "stores") {
            StorePage().StoreScreen(navController, mainViewModel)
        }
        composable(route = "profile") {
            profilePage().ProfileScreen(navController, mainViewModel)
        }
        composable(route = "checkout") {
            CheckoutPage().CheckOutScreen(navController, checkoutViewModel)
        }

        composable(route = "order") {
            OrderPage().OrderScreen(navController, orderModel, checkoutViewModel)
        }
    }
}


@Composable
fun MainScreen(navController: NavController, viewModel: MainViewModel) {
    MainScreenContent(
        viewModel = viewModel,
        navController = navController,
        bottomBar = {
            BottomNavigationBar(navController)
        }
    )
}


@Composable
fun MainScreenContent(
    viewModel: MainViewModel,
    navController: NavController,
    bottomBar: @Composable () -> Unit = {}
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background, // ← changed
        bottomBar = bottomBar
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(paddingValues = innerPadding)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(state = rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            LocationHeader()
            CategorySection()
            UserInputSection(viewModel = viewModel)
            ValueBagSection(navController = navController)
        }
    }
}


@Composable
fun LocationHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(size = 24.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant) // ← changed
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = Color.White
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Current Location",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = null,
                        )
                        Text(
                            text = "Bandar Seri Putra",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = Color.LightGray,
                modifier = Modifier.width(8.dp)
            )
            Text(
                "Search",
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.Default.Tune,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}


@Composable
fun CategorySection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            "Browse By Category",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            CategoryItem(lable = "Meals", icon = Icons.Default.Restaurant)
            CategoryItem(lable = "Groceries", icon = Icons.Default.ShoppingBasket)
            CategoryItem("Breads", Icons.Default.BakeryDining)
            CategoryItem("Others", Icons.Default.AddBox)
        }
    }
}


@Composable
fun CategoryItem(lable: String, icon: ImageVector) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(80.dp)
    ) {
        Surface(
            modifier = Modifier.size(60.dp),
            shape = RoundedCornerShape(size = 16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant, // ← changed
            shadowElevation = 2.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary, // ← changed
                    modifier = Modifier.size(28.dp)
                )
            }
        }
        Text(
            lable,
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}


@Composable
fun ValueBagSection(navController: NavController) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = "All Value Bags",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        StoreItem(
            name = "McDonald",
            description = "Bandar Seri Putra",
            price = "RM4.00 - RM5.00",
            imageRes = R.drawable.mcd,
            navController = navController
        )

        StoreItem(
            name = "KFC",
            description = "Bandar Seri Putra",
            price = "RM3.00 - RM7.00",
            imageRes = R.drawable.kfc,
            navController = navController
        )

        StoreItem(
            name = "A&W",
            description = "Kajang",
            price = "RM4.00 - RM5.00",
            imageRes = R.drawable.a_w,
            navController = navController
        )

        StoreItem(
            name = "SUBWAY",
            description = "Bandar Seri Putra",
            price = "RM3.00 - RM4.00",
            imageRes = R.drawable.subway,
            navController = navController
        )

        StoreItem(
            name = "BAKERS COTTAGE",
            description = "Kajang",
            price = "RM3.00 - RM8.00",
            imageRes = R.drawable.bakers_cottage,
            navController = navController
        )
    }
}


@Composable
fun StoreItem(name: String, description: String, price: String, imageRes: Int, navController: NavController) {
    var expanded by remember { mutableStateOf(value = false) }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = name,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(20.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(description, color = Color(0xFF49454F))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        price,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary, // ← changed
                        fontSize = 16.sp
                    )
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = Color(0xFF49454F)
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFCAC4C0))
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Order on this app, and pick up at the premise by your own. \n\n* its better to give food for cheaper price than throwing them out for free",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { navController.navigate("order") },
                    modifier = Modifier.align(Alignment.End),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiary // ← changed
                    )
                ) {
                    Text("Order Now")
                }
            }
        }
    }
}


@Composable
fun BottomNavigationBar(navController: NavController) {
    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceVariant) { // ← changed
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == "home" } == true,
            onClick = {
                navController.navigate("home") {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = { Icon(imageVector = Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == "stores" } == true,
            onClick = {
                navController.navigate("stores") {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = { Icon(imageVector = Icons.Default.Storefront, contentDescription = null) },
            label = { Text("Stores") }
        )

        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == "profile" } == true,
            onClick = {
                navController.navigate("profile") {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = { Icon(imageVector = Icons.Default.Person, contentDescription = null) },
            label = { Text("Profile") }
        )

        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == "checkout" } == true,
            onClick = {
                navController.navigate("checkout") {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = { Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = null) },
            label = { Text("Checkout") }
        )

        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == "order" } == true,
            onClick = {
                navController.navigate("order") {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = { Icon(imageVector = Icons.Default.RestaurantMenu, contentDescription = null) },
            label = { Text("Order") }
        )
    }
}


@Composable
fun UserInputSection(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Welcome to Makang!",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        OutlinedTextField(
            value = viewModel.userName,
            onValueChange = { viewModel.onUserNameChange(it) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        Button(
            onClick = { viewModel.onSubmit() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary // ← changed
            )
        ) {
            Text("Submit")
        }
        if (viewModel.greetingMessage.isNotEmpty()) {
            Text(
                text = viewModel.greetingMessage,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.primary, // ← changed
                textAlign = TextAlign.Center
            )
        }
    }
}


private class PreviewMainViewModel : MainViewModel()

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MakangAppTheme {
        MainScreenContent(
            viewModel = PreviewMainViewModel(),
            navController = rememberNavController()
        )
    }
}
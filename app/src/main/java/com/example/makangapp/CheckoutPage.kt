package com.example.makangapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.makangapp.CheckoutViewModel.OrderItem //
import com.example.makangapp.ui.theme.MakangAppTheme

class CheckoutPage {

    @Composable
    fun CheckOutScreen(navController: NavController, viewModel: CheckoutViewModel) {
        CheckoutPageContent(
            viewModel = viewModel,
            onBackClick = { navController.popBackStack() },
            onOrderPlaced = { navController.navigate("home") }
        )
    }

    @Composable
    fun CheckoutPageContent(
        viewModel: CheckoutViewModel,
        onBackClick: () -> Unit = {},
        onOrderPlaced: () -> Unit = {}
    ) {
        if (viewModel.orderPlaced) {
            AlertDialog(
                onDismissRequest = { viewModel.resetOrder() },
                title = {
                    Text(
                        text = "Order Confirmed",
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Text("Your order has been placed successfully")
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.resetOrder()
                            onOrderPlaced()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary // ← changed
                        )
                    ) {
                        Text("OK")
                    }
                }
            )
        }

        Scaffold(
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.primary) // ← changed
                        .statusBarsPadding()
                        .padding(horizontal = 4.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    Text(
                        text = "Checkout",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            containerColor = MaterialTheme.colorScheme.background // ← changed
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SectionCard(title = "Order Summary") {
                    viewModel.orderItems.forEach { item ->
                        OrderItemRow(item)
                        HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant) // ← changed
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    PriceRow(label = "Subtotal", value = "RM%.2f".format(viewModel.subtotal))
                    PriceRow(label = "Delivery Fee", value = "RM%.2f".format(viewModel.deliveryFee))
                    Spacer(modifier = Modifier.height(8.dp))
                    PriceRow(
                        label = "Total",
                        value = "RM%.2f".format(viewModel.total),
                        isBold = true,
                        valueColor = MaterialTheme.colorScheme.tertiary // ← changed
                    )
                }

                SectionCard(title = "Delivery Address") {
                    OutlinedTextField(
                        value = viewModel.deliveryAddress,
                        onValueChange = { viewModel.onAddressChange(it) },
                        label = { Text("Enter delivery address") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary // ← changed
                            )
                        }
                    )
                }

                SectionCard(title = "Payment Method") {
                    listOf("Cash", "Online Banking", "Credit Card").forEach { method ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = viewModel.selectedPayment == method,
                                onClick = { viewModel.onPaymentChange(method) },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = MaterialTheme.colorScheme.primary // ← changed
                                )
                            )
                            Text(method, fontSize = 14.sp)
                        }
                    }
                }

                Button(
                    onClick = { viewModel.onPlaceOrder() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary // ← changed
                    ),
                    enabled = viewModel.deliveryAddress.isNotBlank()
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Place Order",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                if (viewModel.deliveryAddress.isBlank()) {
                    Text(
                        text = "* Please enter your delivery address to proceed",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.error, // ← changed
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
        }
    }

    @Composable
    fun SectionCard(
        title: String,
        content: @Composable ColumnScope.() -> Unit
    ) {
        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary // ← changed
                )
                Spacer(modifier = Modifier.height(12.dp))
                content()
            }
        }
    }
}

@Composable
fun OrderItemRow(item: OrderItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.name,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp
            )
            Text(
                text = "x${item.quantity}",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
        Text(
            text = "RM%.2f".format(item.price * item.quantity),
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.tertiary // ← changed
        )
    }
}

@Composable
fun PriceRow(
    label: String,
    value: String,
    isBold: Boolean = false,
    valueColor: Color = MaterialTheme.colorScheme.onSurface // ← changed
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = if (isBold) 16.sp else 14.sp,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
            color = Color.Gray
        )
        Text(
            text = value,
            fontSize = if (isBold) 16.sp else 14.sp,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
            color = valueColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CheckoutPagePreview() {
    MakangAppTheme {
        CheckoutPage().CheckoutPageContent(
            viewModel = CheckoutViewModel()
        )
    }
}
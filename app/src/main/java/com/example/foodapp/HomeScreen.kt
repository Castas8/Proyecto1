package com.example.foodapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter // Mantener si RestaurantItem lo usa

// =================================================================================
// 🚀 HOMESCREEN CORREGIDO Y MEJORADO
// =================================================================================

@Composable
fun HomeScreen(userName: String, onLogout: () -> Unit) {
    val scrollState = rememberScrollState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 30.dp)
        ) {

            // Header: saludo + logout
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // perfil circular simple
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(color = Color.Red),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(32.dp),
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Perfil",
                            tint = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text("Hola, $userName", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.7f)))
                    }
                }

                IconButton(onClick = onLogout) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ExitToApp,
                        contentDescription = "Cerrar sesión"
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Categories header
            Text("Nuestras categorias", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.7f)))
            Spacer(modifier = Modifier.height(12.dp))

            // Categories list horizontal
            LazyRow(content = {
                items(SampleData.categories) { cat ->
                    Category(cat)
                }

            }, horizontalArrangement = Arrangement.spacedBy(12.dp))


            Spacer(modifier = Modifier.height(20.dp))

            // Restaurants header
            Text("Busca los mejores restaurantes", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.7f)))
            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                items(SampleData.restaurants) { r ->
                    Restaurant(r)
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Foods header
            Text("Nuestras mejores comidas", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = Color.Black.copy(alpha = 0.7f)))
            Spacer(modifier = Modifier.height(12.dp))

            // Grid of recommended foods
            // 3. Eliminamos el Box y el .weight(1f) ya que el padre tiene scroll
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                // Usar height en lugar de fillMaxSize para que se adapte al contenido
                modifier = Modifier.heightIn(max = 2000.dp) // Limite alto solo como precaución
                    .fillMaxWidth(),
                userScrollEnabled = false, // Deshabilitar el scroll interno, lo maneja el padre
                content = {
                    items(SampleData.foods.size) { idx ->
                        val food = SampleData.foods[idx]
                        FoodCard(food = food)
                    }
                })
        }
    }
}
@Composable
fun Category(category: Category) {
    Box(
        modifier = Modifier
            .size(90.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
            .padding(4.dp),
        contentAlignment = Alignment.Center
    )
    {
        AsyncImage(
            model = category.imageUrl,
            contentDescription = category.name,
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape),
            placeholder = painterResource(R.drawable.ic_launcher_background),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun Restaurant(restaurant: Restaurant) {
    Column(
        modifier = Modifier.width(110.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val painter = rememberAsyncImagePainter(restaurant.imageUrl)
        Card(
            shape = RoundedCornerShape(60.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Image(
                painter = painter,
                contentDescription = restaurant.name,
                modifier = Modifier
                    .size(90.dp)
                    .padding(8.dp),
                contentScale = ContentScale.Fit
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(restaurant.name, style = MaterialTheme.typography.bodyMedium, maxLines = 1)
    }
}

// Suponiendo la existencia de la clase de datos 'Food'
@Composable
fun FoodCard(food: Food) {
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {

            // 2. MEJORA: Usar AsyncImage directamente
            Box(
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth(),
                contentAlignment = Alignment.TopEnd
            ) {
                AsyncImage(
                    model = food.imageUrl,
                    contentDescription = food.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    placeholder = painterResource(R.drawable.ic_launcher_background),
                    contentScale = ContentScale.Crop
                )

                // Price badge
                Box(
                    modifier = Modifier
                        .padding(6.dp)
                        .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(text = "$${"%.1f".format(food.price)}", color = Color.White, fontSize = 14.sp)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Start) {
                Icon(Icons.Default.Star, contentDescription = "Rating", tint = Color(0xFF2E7D32))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "${food.rating} ${food.name}", style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}
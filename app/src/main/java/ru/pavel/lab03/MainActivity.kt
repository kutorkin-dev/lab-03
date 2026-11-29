package ru.pavel.lab03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Surface(Modifier.fillMaxSize()) { Lab3Screen() } } }
    }
}

@Composable
fun Lab3Screen() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text("Лабораторная работа 3 · Компоновка", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        ProfileScreen()
        HorizontalDivider()
        Text("Адаптивная карточка товара", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        ProductCard()
        HorizontalDivider()
        Text("Компоновка 70 / 30", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        SplitLayout()
    }
}

@Composable
fun ProfileScreen() {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val wide = maxWidth > 600.dp
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (wide) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                        Avatar(64)
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Павел Куторкин", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            Text("Студент · В сети", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                } else {
                    Avatar(64)
                    Text("Павел Куторкин", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Студент · В сети", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Metric("Подписчики", "128")
                    Spacer(Modifier.weight(1f))
                    Metric("Подписки", "94")
                }
                Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Подписаться") }
                    OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Сообщение") }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Home, "Главная")
                    Icon(Icons.Default.ChatBubbleOutline, "Сообщения")
                    Icon(Icons.Default.FavoriteBorder, "Избранное")
                }
            }
        }
    }
}

@Composable private fun Avatar(size: Int) {
    Box(Modifier.size(size.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
        Text("ПК", color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.Bold)
    }
}

@Composable private fun Metric(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun ProductCard() {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val wide = maxWidth > 600.dp
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
            if (wide) {
                Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ProductImage(Modifier.size(200.dp))
                    ProductDetails(Modifier.weight(1f))
                }
            } else {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ProductImage(Modifier.fillMaxWidth().height(180.dp))
                    ProductDetails(Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
private fun ProductImage(modifier: Modifier = Modifier) {
    Box(modifier.clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(R.drawable.ic_backpack),
            contentDescription = "Изображение городского рюкзака",
            modifier = Modifier.fillMaxSize().padding(24.dp)
        )
    }
}

@Composable
private fun ProductDetails(modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Рюкзак городской", fontWeight = FontWeight.SemiBold)
        Text("Удобный рюкзак для учёбы и поездок", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
        Text("2 490 ₽", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Купить") }
    }
}

@Composable
fun SplitLayout() {
    Row(Modifier.fillMaxWidth().height(140.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(Modifier.weight(7f).fillMaxHeight().clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) { Text("Основной блок · 70%") }
        Box(Modifier.weight(3f).fillMaxHeight().clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.tertiaryContainer), contentAlignment = Alignment.Center) { Text("Блок · 30%") }
    }
}

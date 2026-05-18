package com.example.karunadakala.ui.theme

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.karunadakala.ArtForm
import com.example.karunadakala.karnatakaArts

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtExplorerScreen(onArtClick: (ArtForm) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F8F8))) {
        Column(modifier = Modifier.fillMaxWidth().background(Color(0xFFFFCD00)).padding(20.dp)) {
            Text("Karunada-Kala", color = Color(0xFFCE1126), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(12.dp)),
                placeholder = { Text("Search heritage art...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                shape = RoundedCornerShape(12.dp)
            )
        }

        LazyColumn(contentPadding = PaddingValues(16.dp)) {
            val filteredList = karnatakaArts.filter { it.name.contains(searchQuery, ignoreCase = true) }
            items(filteredList) { art ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable { onArtClick(art) },
                    elevation = CardDefaults.cardElevation(6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = art.imageRes),
                            contentDescription = null,
                            modifier = Modifier.size(90.dp).clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(art.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(art.location, color = Color(0xFFCE1126), fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }
    }
}
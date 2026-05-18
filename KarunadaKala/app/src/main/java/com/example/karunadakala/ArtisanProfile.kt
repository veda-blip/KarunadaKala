package com.example.karunadakala.ui.theme

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.karunadakala.ArtForm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtisanProfileScreen(art: ArtForm, onBack: () -> Unit) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(art.name, color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFCE1126))
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(scrollState)) {
            Image(
                painter = painterResource(id = art.imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(300.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(60.dp).clip(CircleShape).background(Color(0xFFFFCD00)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.AccountCircle, null, modifier = Modifier.size(50.dp), tint = Color.White)
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(art.artisanName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Traditional Artisan • ${art.location}", color = Color.Gray)
                    }
                }

                Spacer(Modifier.height(24.dp))
                Text("Kala", fontWeight = FontWeight.Bold, color = Color(0xFFCE1126))
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp).width(50.dp), thickness = 3.dp, color = Color(0xFFFFCD00))

                Text(
                    text = art.description,
                    style = MaterialTheme.typography.bodyLarge,
                    lineHeight = 26.sp,
                    textAlign = TextAlign.Justify
                )

                Spacer(Modifier.height(32.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+919900711222"))) },
                        modifier = Modifier.weight(1f).height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCD00))
                    ) {
                        Icon(Icons.Default.Call, null, tint = Color.Black)
                        Text(" CALL", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=${art.location}, Karnataka"))) },
                        modifier = Modifier.weight(1f).height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCE1126))
                    ) {
                        Icon(Icons.Default.LocationOn, null)
                        Text(" MAP", fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(40.dp))
            }
        }
    }
}
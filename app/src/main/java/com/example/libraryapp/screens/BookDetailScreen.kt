package com.example.libraryapp.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.libraryapp.models.books
import com.example.libraryapp.ui.theme.LibraryAppTheme

@Composable
fun BookDetailScreen(
    id:Int
){
    val book = books.firstOrNull{ b -> b.id == id }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0XFFFAF5EB))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                //.weight(1f) // Esto hace que ocupe la parte de arriba
                .fillMaxHeight(0.65f)
                .background(
                    color = Color(0xFF769482),
                    shape = RoundedCornerShape(
                        bottomStart = 40.dp,
                        bottomEnd = 40.dp
                    ) // Curva abajo
                )
                .padding(top = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            // Voy a emular que hago una peticion a una API / DB
            // MUY IMPORTANTE!!!!!

            // Con ciclo for
//        var bookFor : Book? = null
//        for(b in books){
//            if(b.id == id){
//                bookFor = b
//            }
//        }
            // REEMPLAZA TU SELECCIÓN POR ESTO:
            Image(
                painter = painterResource(id = book?.image ?: com.example.libraryapp.R.drawable.ic_launcher_background),
                contentDescription = book?.title,
                modifier = Modifier
                    .size(width = 160.dp, height = 240.dp) // Proporción de libro
                    .shadow(elevation = 20.dp, shape = RoundedCornerShape(8.dp)) // Sombra pesada
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Text(
                text = book?.title ?: "Sin titulo",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = book?.author ?: "Sin autor",
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun BookDetailScreenPreview() {
    LibraryAppTheme {
        BookDetailScreen(id = 1)
    }
}


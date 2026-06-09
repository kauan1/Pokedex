package com.example.pokedex.presenter.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pokedex.R
import com.example.pokedex.domain.remote.model.Pokemon
import java.util.Locale

@Composable
fun GridItemView(
    pokemon: Pokemon,
    onClick: () -> Unit
){
    Box(
      modifier = Modifier
          .wrapContentHeight()
          .shadow(
              elevation = 2.dp,
              shape = RoundedCornerShape(12.dp),
              ambientColor = Color.Black,
              spotColor = Color.Black
          )
          .background(
              color = Color.White,
              shape = RoundedCornerShape(12.dp)
          )
          .clip(RoundedCornerShape(12.dp))
          .clickable{onClick.invoke()}
    ){
        BoxWithConstraints(
            modifier = Modifier.matchParentSize()
        ){
            val panelHeight = maxHeight / 3
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(panelHeight)
                    .align(Alignment.BottomCenter)
                    .background(
                        Color(0xFFF1F1F1),
                        shape = RoundedCornerShape(12.dp)
                    )
            )
        }
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    pokemon.id.let { String.format(Locale.US, "#%03d", it) },
                    style = TextStyle(
                        fontFamily = FontFamily.Serif,
                        fontSize = 14.sp,
                        letterSpacing = 0.sp,
                        lineHeight = 16.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xFF666666)
                    )
                )
            }
            AsyncImage(
                model = pokemon.image,
                contentDescription = null,
                placeholder = painterResource(R.drawable.ic_tag),
                error = painterResource(R.drawable.ic_tag),
                modifier = Modifier.size(72.dp)
            )
            Text(
                pokemon.name?.replaceFirstChar { it.uppercase() } ?: "",
                style = TextStyle(
                    fontFamily = FontFamily.Serif,
                    fontSize = 14.sp,
                    letterSpacing = 0.sp,
                    lineHeight = 16.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF000000)
                )
            )
        }
    }
}



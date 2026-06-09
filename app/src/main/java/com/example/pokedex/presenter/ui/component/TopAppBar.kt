package com.example.pokedex.presenter.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokedex.R
import com.example.pokedex.presenter.ui.screen.Home.action.HomeAction
import com.example.pokedex.presenter.ui.screen.Home.state.HomeState

@Composable
fun TopAppBar(
    state: HomeState,
    action: (HomeAction) -> Unit,
    icon: Painter? = null,
    iconAction: () -> Unit = {},
    pokemonName: String? = null,
    pokemonId: String? = null,
    color: Color? = null
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = color ?: Color(0xFFDC0A2D)
            )
            .statusBarsPadding()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            verticalAlignment = Alignment.CenterVertically,
             horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IconButton(
                onClick = iconAction
            ){
                Icon(
                    painter = icon ?: painterResource(R.drawable.ic_pokeball),
                    contentDescription = "ic_pokeball",
                    modifier = Modifier.size(24.dp),
                    tint = Color(0xFFFFFFFF)
                )
            }
            Text(
                pokemonName ?: "Pokédex",
                style = TextStyle(
                    fontFamily = FontFamily.Serif,
                    fontSize = 24.sp,
                    letterSpacing = 0.sp,
                    lineHeight = 32.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFFFFFF)
                )
            )
            if (!pokemonId.isNullOrBlank()){
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    pokemonId,
                    style = TextStyle(
                        fontFamily = FontFamily.Serif,
                        fontSize = 12.sp,
                        letterSpacing = 0.sp,
                        lineHeight = 16.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFFFFFF)
                    ),
                    modifier = Modifier.padding(end = 24.dp)
                )
            }
        }
        if(pokemonName.isNullOrBlank() && pokemonId.isNullOrBlank()){
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                TextField(
                    value = state.searchText,
                    onValueChange = { input ->
                        val digits = input.filter { it.isDigit() }.take(3)
                        action(HomeAction.UpdateSearch(digits))
                    },
                    prefix = {
                        Text("#")
                    },
                    shape = RoundedCornerShape(50),
                    textStyle = TextStyle(
                        fontSize = 14.sp,
                        color = Color(0xFF1D1D1D),
                        fontFamily = FontFamily.Serif
                    ),
                    placeholder = {
                        Text(
                            "Search",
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
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_search),
                            contentDescription = "search icon",
                            modifier = Modifier.size(18.dp),
                            tint = Color(0xFFDC0A2D)
                        )
                    },
                    trailingIcon = {
                        if (state.searchText.isNotEmpty()) {
                            IconButton(
                                onClick = { action(HomeAction.UpdateSearch("")) },
                                content = {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_close),
                                        contentDescription = "close icon",
                                        modifier = Modifier.size(18.dp),
                                        tint = Color(0xFFDC0A2D)
                                    )
                                }
                            )
                        }
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFFFFFFF),
                        unfocusedContainerColor = Color(0xFFFFFFFF),
                        disabledContainerColor = Color(0xFFFFFFFF),
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent
                    ),
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                )
                IconButton(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            Color(0xFFFFFFFF),
                            shape = CircleShape
                        ),
                    onClick = { },
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_tag),
                        contentDescription = "tag icon",
                        modifier = Modifier.size(24.dp),
                        tint = Color(0xFFDC0A2D)
                    )
                }
            }
        }
    }
}
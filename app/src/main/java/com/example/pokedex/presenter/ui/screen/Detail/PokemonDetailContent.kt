package com.example.pokedex.presenter.ui.screen.Detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.pokedex.R
import com.example.pokedex.domain.remote.model.Pokemon
import com.example.pokedex.presenter.ui.component.TopAppBar
import com.example.pokedex.presenter.ui.screen.Home.viewmodel.HomeViewModel
import com.example.pokedex.utils.PokemonTypes
import com.example.pokedex.utils.getPokemonTypeColor
import java.util.Locale

@Composable
fun PokemonDetailContent(
    viewModel: HomeViewModel,
    onBack: () -> Unit,
    pokemonId: Int
){
    val state = viewModel.state.collectAsState().value
    val id = remember { mutableIntStateOf(pokemonId) }

    val pokemon = state.pokemonList.first { it.id == id.intValue }

    val color = getPokemonTypeColor(pokemon.types?.firstOrNull() ?: PokemonTypes.Default)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                state = state,
                action = viewModel::action,
                icon = painterResource(R.drawable.ic_arrow_back),
                iconAction = onBack,
                pokemonName = pokemon.name?.replaceFirstChar { it.uppercase() },
                pokemonId = pokemon.id.let { String.format(Locale.US, "#%03d", it) },
                color = color
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color)
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 4.dp, horizontal = 8.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(start = 12.dp, end = 12.dp, top = 24.dp, bottom = 0.dp),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround
                ){
                    if (id.intValue > 1) {
                        IconButton(
                            onClick = {
                                id.intValue -= 1
                            }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_chevron_left),
                                contentDescription = null,
                                tint = Color.Black
                            )
                        }
                    } else{
                        Box(modifier = Modifier.size(48.dp))
                    }
                    AsyncImage(
                        model = pokemon.image,
                        contentDescription = pokemon.name,
                        placeholder = painterResource(R.drawable.ic_tag),
                        error = painterResource(R.drawable.ic_tag),
                        modifier = Modifier.size(200.dp)
                    )
                    if (id.intValue < 151) {
                        IconButton(
                            onClick = {
                                id.intValue += 1
                            }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_chevron_right),
                                contentDescription = null,
                                tint = Color.Black
                            )
                        }
                    } else{
                        Box(modifier = Modifier.size(48.dp))
                    }
                }
            }
        }
    }
}
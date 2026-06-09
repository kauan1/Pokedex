package com.example.pokedex.presenter.ui.screen.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pokedex.domain.remote.model.Pokemon
import com.example.pokedex.presenter.ui.component.GridItemView
import com.example.pokedex.presenter.ui.component.TopAppBar
import com.example.pokedex.presenter.ui.screen.Home.viewmodel.HomeViewModel

@Composable
fun MainHomeContent(
    homeViewModel: HomeViewModel,
    onClick: (Pokemon) -> Unit
) {
    val state = homeViewModel.state.collectAsState().value

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                state = state,
                action = homeViewModel::action
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFDC0A2D))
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
                if(state.isLoading){
                    CircularProgressIndicator(
                        color = Color(0xFFDC0A2D),
                        strokeWidth = 2.dp
                    )
                }else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(3),
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),

                    ) {
                        items(state.pokemonList) { pokemon ->
                            GridItemView(
                                pokemon,
                                onClick = {
                                    onClick(pokemon)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}


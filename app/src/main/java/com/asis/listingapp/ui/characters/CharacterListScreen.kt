package com.asis.listingapp.ui.characters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.asis.listingapp.domain.model.Character
import com.asis.listingapp.ui.characters.components.CharacterCard
import androidx.compose.runtime.getValue


@Composable
fun CharacterListScreen(
    onCharacterClick: (Int) -> Unit,
    modifier: Modifier= Modifier,
    viewModel: CharacterListViewModel = hiltViewModel()
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when(val state =uiState){
        is CharacterListUiState.Loading ->{
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()
            }
        }
        is CharacterListUiState.Success ->{
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = modifier.fillMaxSize(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items=state.characters,
                    key={character ->character.id }
                ){
                    character ->
                    CharacterCard(
                        character=character,
                        onClick = { onCharacterClick(character.id) }


                    )
                }
            }
        }

     is CharacterListUiState.Error ->{
         Box(
             modifier= modifier.fillMaxSize().padding(21.dp),
             contentAlignment = Alignment.Center
         ){
             Text(
                 text = state.message,
                 style = MaterialTheme.typography.bodyLarge,
                 color = MaterialTheme.colorScheme.error
             )
         }
     }
    }
}
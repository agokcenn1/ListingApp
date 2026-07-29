package com.asis.listingapp.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.asis.listingapp.data.repository.CharacterRepository
import com.asis.listingapp.domain.model.Character
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharacterListUiState>(
        CharacterListUiState.Loading
    )
    val uiState: StateFlow<CharacterListUiState> = _uiState.asStateFlow()

    // --- Pagination durumunu HATIRLAMAK icin dahili degiskenler ---
    // Bunlar StateFlow degil, cunku UI'in gormesine gerek yok; sadece ViewModel'in ic hafizasi.
    private val loadedCharacters = mutableListOf<Character>()  // simdiye kadar TUM yuklenen karakterler (birikimli)
    private var currentPage = 1                                // su an kacinci sayfadayiz
    private var hasNextPage = true                             // daha sayfa var mi
    private var isLoadingMore = false                          // su an yeni sayfa yukleniyor mu (cift istek engeli)

    init {
        loadFirstPage()
    }

    /**
     * ILK sayfayi yukler. Tum ekrani kaplayan Loading gosterilir (henuz hic veri yok).
     */
    private fun loadFirstPage() {
        viewModelScope.launch {
            _uiState.value = CharacterListUiState.Loading
            try {
                val page = repository.getCharacters(1)
                loadedCharacters.clear()               // temiz baslangic
                loadedCharacters.addAll(page.characters)
                currentPage = 1
                hasNextPage = page.hasNextPage
                _uiState.value = CharacterListUiState.Success(
                    characters = loadedCharacters.toList(),  // .toList() -> DEGISMEZ bir kopya (Compose'un fark etmesi icin)
                    endReached = !hasNextPage
                )
            } catch (e: Exception) {
                _uiState.value = CharacterListUiState.Error(
                    e.message ?: "Bir hata oluştu"
                )
            }
        }
    }

    /**
     * SONRAKI sayfayi yukler (kullanici listenin sonuna yaklasinca UI cagirir).
     * Yeni karakterleri mevcut listeye EKLER (birikim).
     */
    fun loadNextPage() {
        // GUARD 1: zaten yukluyorsak VEYA sayfalar bittiyse -> hicbir sey yapma.
        // Bu, ayni anda 10 kez tetiklenip 10 istek atmayi engeller. COK ONEMLI.
        if (isLoadingMore || !hasNextPage) return

        // GUARD 2: sadece basarili haldeyken sonraki sayfa yuklenebilir.
        val currentState = _uiState.value
        if (currentState !is CharacterListUiState.Success) return

        isLoadingMore = true
        // Alttaki kucuk spinner'i gostermek icin state'i guncelle (liste aynen kalir).
        _uiState.value = currentState.copy(isLoadingMore = true)

        viewModelScope.launch {
            try {
                val nextPage = currentPage + 1
                val page = repository.getCharacters(nextPage)
                loadedCharacters.addAll(page.characters)   // YENILERI EKLE (eskiyi silme)
                currentPage = nextPage
                hasNextPage = page.hasNextPage
                _uiState.value = CharacterListUiState.Success(
                    characters = loadedCharacters.toList(),
                    isLoadingMore = false,
                    endReached = !hasNextPage
                )
            } catch (e: Exception) {
                // Sonraki sayfa hatasi: elimizdeki listeyi KORU, sadece yuklemeyi durdur.
                // (Tum ekrani hataya cevirmiyoruz; kullanicinin gordugu 20 karakter kaybolmasin.)
                _uiState.value = (_uiState.value as? CharacterListUiState.Success)
                    ?.copy(isLoadingMore = false)
                    ?: CharacterListUiState.Error(e.message ?: "Bir hata oluştu")
            } finally {
                // Basari da olsa hata da olsa: yukleme bayragini indir ki tekrar denenebilsin.
                isLoadingMore = false
            }
        }
    }

    /**
     * Hata ekranindaki "Tekrar Dene" butonu bunu cagirir.
     * Ilk sayfayi bastan yukler.
     */
    fun retry() {
        loadFirstPage()
    }
}
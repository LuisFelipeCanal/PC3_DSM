package com.example.marsphotos.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewModelScope
import com.example.marsphotos.R
import com.example.marsphotos.MarsPhotosApplication
import com.example.marsphotos.data.BooksRepository
import com.example.marsphotos.model.BookUiModel
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface BooksUiState {
    data object Loading : BooksUiState
    data class Success(val books: List<BookUiModel>) : BooksUiState
    data class Error(val messageRes: Int) : BooksUiState
}

class MarsViewModel(private val booksRepository: BooksRepository) : ViewModel() {
    var booksUiState: BooksUiState by mutableStateOf(BooksUiState.Loading)
        private set

    init {
        getBooks()
    }

    fun getBooks(query: String = "jazz+history") {
        viewModelScope.launch {
            booksUiState = BooksUiState.Loading
            booksUiState = try {
                BooksUiState.Success(booksRepository.getBooks(query))
            } catch (e: IOException) {
                Log.e("MarsViewModel", "Network error while fetching books", e)
                BooksUiState.Error(R.string.error_no_connection)
            } catch (e: HttpException) {
                Log.e("MarsViewModel", "Http error ${e.code()} while fetching books", e)
                if (e.code() == 429) {
                    BooksUiState.Error(R.string.error_rate_limited)
                } else {
                    BooksUiState.Error(R.string.loading_failed)
                }
            } catch (e: Exception) {
                Log.e("MarsViewModel", "Unexpected error while fetching books", e)
                BooksUiState.Error(R.string.loading_failed)
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application =
                    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as MarsPhotosApplication
                MarsViewModel(application.container.booksRepository)
            }
        }
    }
}
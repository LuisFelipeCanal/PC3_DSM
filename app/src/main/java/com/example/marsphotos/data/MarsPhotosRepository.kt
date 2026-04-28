/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.marsphotos.data

import com.example.marsphotos.model.BookUiModel
import com.example.marsphotos.network.BooksApiService

interface BooksRepository {
    suspend fun getBooks(query: String = "jazz+history"): List<BookUiModel>
}

class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {

    override suspend fun getBooks(query: String): List<BookUiModel> {
        val response = booksApiService.getBooks(query)

        return response.items.mapNotNull { item ->
            val volumeInfo = item.volumeInfo ?: return@mapNotNull null
            val title = volumeInfo.title.ifBlank { "Sin titulo" }
            val imageUrl = volumeInfo.imageLinks?.thumbnail
                ?: volumeInfo.imageLinks?.smallThumbnail
                ?: return@mapNotNull null

            BookUiModel(
                id = item.id.ifBlank { title },
                title = title,
                imageUrl = imageUrl.toHttpsUrl(),
                authors = volumeInfo.authors?.joinToString(", ") ?: "Autor desconocido"
            )
        }
    }
}

private fun String.toHttpsUrl(): String =
    if (startsWith("http://")) replace("http://", "https://") else this

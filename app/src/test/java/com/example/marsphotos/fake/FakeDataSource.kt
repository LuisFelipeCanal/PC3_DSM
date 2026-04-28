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
package com.example.marsphotos.fake

import com.example.marsphotos.model.BookItemDto
import com.example.marsphotos.model.BookListResponse
import com.example.marsphotos.model.BookUiModel
import com.example.marsphotos.model.ImageLinksDto
import com.example.marsphotos.model.VolumeInfoDto

object FakeDataSource {

    val bookListResponse = BookListResponse(
        items = listOf(
            BookItemDto(
                id = "book1",
                volumeInfo = VolumeInfoDto(
                    title = "The History of Jazz",
                    authors = listOf("Ted Gioia"),
                    imageLinks = ImageLinksDto(thumbnail = "http://books.google.com/book1.jpg")
                )
            ),
            BookItemDto(
                id = "book2",
                volumeInfo = VolumeInfoDto(
                    title = "Early Jazz",
                    authors = listOf("Gunther Schuller"),
                    imageLinks = ImageLinksDto(thumbnail = "https://books.google.com/book2.jpg")
                )
            )
        )
    )

    val expectedUiBooks = listOf(
        BookUiModel(
            id = "book1",
            title = "The History of Jazz",
            imageUrl = "https://books.google.com/book1.jpg",
            authors = "Ted Gioia"
        ),
        BookUiModel(
            id = "book2",
            title = "Early Jazz",
            imageUrl = "https://books.google.com/book2.jpg",
            authors = "Gunther Schuller"
        )
    )
}

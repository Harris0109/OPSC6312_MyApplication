package com.example.myapplication
class BookHandler(private val api: ApiService) {

        suspend fun createBook(book: Book): Result<Book> {
            return try {
                val createdBook = api.createBook(book)
                Result.success(createdBook)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

}
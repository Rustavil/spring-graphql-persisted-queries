package org.rustavil.graphql.controller

import org.rustavil.graphql.model.Book
import org.springframework.graphql.data.method.annotation.Argument
import org.springframework.graphql.data.method.annotation.MutationMapping
import org.springframework.graphql.data.method.annotation.QueryMapping
import org.springframework.stereotype.Controller
import java.util.UUID

@Controller
class BookController {

    private val books = mutableListOf(
        Book("1", "The Hobbit", "J.R.R. Tolkien", 310),
        Book("2", "1984", "George Orwell", 328),
        Book("3", "To Kill a Mockingbird", "Harper Lee", 281)
    )

    @QueryMapping
    fun hello(@Argument name: String?): String {
        return if (name != null) {
            "Hello, $name!"
        } else {
            "Hello, World!"
        }
    }

    @QueryMapping
    fun books(): List<Book> {
        return books
    }

    @QueryMapping
    fun bookById(@Argument id: String): Book? {
        return books.find { it.id == id }
    }

    @MutationMapping
    fun addBook(
        @Argument title: String,
        @Argument author: String,
        @Argument pages: Int
    ): Book {
        val newBook = Book(
            id = UUID.randomUUID().toString(),
            title = title,
            author = author,
            pages = pages
        )
        books.add(newBook)
        return newBook
    }
}


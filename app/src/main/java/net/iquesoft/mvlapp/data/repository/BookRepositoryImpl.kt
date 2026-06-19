package net.iquesoft.mvlapp.data.repository

import net.iquesoft.mvlapp.domain.model.Book
import net.iquesoft.mvlapp.domain.model.LocationInfo
import net.iquesoft.mvlapp.domain.repository.BookRepository
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor() : BookRepository {

    override suspend fun book(a: LocationInfo, b: LocationInfo): Book {
        return Book(
            a = a,
            b = b,
            price = (5000..20000).random().toDouble(),
            id = java.util.UUID.randomUUID().toString()
        )
    }

    override suspend fun getHistory(year: Int, month: Int): List<Book> {
        return emptyList()
    }
}

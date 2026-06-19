package net.iquesoft.mvlapp.domain.repository

import net.iquesoft.mvlapp.domain.model.Book
import net.iquesoft.mvlapp.domain.model.LocationInfo

interface BookRepository {
    suspend fun book(a: LocationInfo, b: LocationInfo): Book
    suspend fun getHistory(year: Int, month: Int): List<Book>
}

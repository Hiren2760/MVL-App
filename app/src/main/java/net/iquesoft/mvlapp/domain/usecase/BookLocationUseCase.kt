package net.iquesoft.mvlapp.domain.usecase

import net.iquesoft.mvlapp.domain.model.Book
import net.iquesoft.mvlapp.domain.model.LocationInfo
import net.iquesoft.mvlapp.domain.repository.BookRepository
import javax.inject.Inject

class BookLocationUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(a: LocationInfo, b: LocationInfo): Book {
        return bookRepository.book(a, b)
    }
}

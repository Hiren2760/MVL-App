package net.iquesoft.mvlapp.domain.usecase

import net.iquesoft.mvlapp.domain.model.Book
import net.iquesoft.mvlapp.domain.repository.BookRepository
import javax.inject.Inject

class GetHistoryUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(year: Int, month: Int): List<Book> {
        return bookRepository.getHistory(year, month)
    }
}

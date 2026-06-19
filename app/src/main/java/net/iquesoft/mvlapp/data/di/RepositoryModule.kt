package net.iquesoft.mvlapp.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import net.iquesoft.mvlapp.data.repository.BookRepositoryImpl
import net.iquesoft.mvlapp.data.repository.LocationRepositoryImpl
import net.iquesoft.mvlapp.domain.repository.BookRepository
import net.iquesoft.mvlapp.domain.repository.LocationRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindLocationRepository(
        locationRepositoryImpl: LocationRepositoryImpl
    ): LocationRepository

    @Binds
    @Singleton
    abstract fun bindBookRepository(
        bookRepositoryImpl: BookRepositoryImpl
    ): BookRepository
}

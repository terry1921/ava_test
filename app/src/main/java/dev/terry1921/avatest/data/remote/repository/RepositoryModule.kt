package dev.terry1921.avatest.data.remote.repository

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCostumerFieldRepository(
        impl: CostumerFieldRepository
    ): ICostumerFieldRepository

}

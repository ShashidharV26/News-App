package com.kotlincompose.newsapp.di

import android.app.Application
import androidx.room.Room
import com.kotlincompose.newsapp.data.local.NewsDao
import com.kotlincompose.newsapp.data.local.NewsDataBase
import com.kotlincompose.newsapp.data.local.NewsTypeConvertor
import com.kotlincompose.newsapp.data.local.UserDao
import com.kotlincompose.newsapp.data.local.repository.UserRepositoryImpl
import com.kotlincompose.newsapp.data.manager.LocalUserManagerImpl
import com.kotlincompose.newsapp.data.remote.NewsApi
import com.kotlincompose.newsapp.data.remote.repository.NewsRepositoryImpl
import com.kotlincompose.newsapp.domain.manager.LocalUserManager
import com.kotlincompose.newsapp.domain.repository.NewsRepository
import com.kotlincompose.newsapp.domain.repository.UserRepository
import com.kotlincompose.newsapp.domain.useCases.app_entry.AppEntryUseCases
import com.kotlincompose.newsapp.domain.useCases.app_entry.ReadAppEntry
import com.kotlincompose.newsapp.domain.useCases.app_entry.SaveAppEntry
import com.kotlincompose.newsapp.domain.useCases.news.DeleteArticle
import com.kotlincompose.newsapp.domain.useCases.news.GetNews
import com.kotlincompose.newsapp.domain.useCases.news.NewsUseCases
import com.kotlincompose.newsapp.domain.useCases.news.SearchNews
import com.kotlincompose.newsapp.domain.useCases.news.SelectArticle
import com.kotlincompose.newsapp.domain.useCases.news.SelectArticles
import com.kotlincompose.newsapp.domain.useCases.news.UpsertArticle
import com.kotlincompose.newsapp.domain.useCases.users.AddUser
import com.kotlincompose.newsapp.domain.useCases.users.DeleteUser
import com.kotlincompose.newsapp.domain.useCases.users.GetUser
import com.kotlincompose.newsapp.domain.useCases.users.UpdateUser
import com.kotlincompose.newsapp.domain.useCases.users.UpdateUserDetails
import com.kotlincompose.newsapp.domain.useCases.users.UsersUseCases
import com.kotlincompose.newsapp.presentation.search.SearchEvent
import com.kotlincompose.newsapp.util.Constants.BASE_URL
import com.kotlincompose.newsapp.util.Constants.NEWS_DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocalUserManager(
        application: Application
    ): LocalUserManager = LocalUserManagerImpl(application)


    @Provides
    @Singleton
    fun provideAppEntryUseCases(
        localUserManager: LocalUserManager
    ) = AppEntryUseCases(
        readAppEntry = ReadAppEntry(localUserManager),
        saveAppEntry = SaveAppEntry(localUserManager)
    )

    @Provides
    @Singleton
    fun provideNewsApi(): NewsApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideNewsRepository(
        newsApi: NewsApi,
        newsDao: NewsDao
    ): NewsRepository {
        return NewsRepositoryImpl(newsApi, newsDao)
    }

    @Provides
    @Singleton
    fun provideNewsUseCases(
        newsRepository: NewsRepository,
        newsDao: NewsDao
    ): NewsUseCases {
        return NewsUseCases(
            getNews = GetNews(newsRepository = newsRepository),
            searchNews = SearchNews(newsRepository = newsRepository),
            upsertArticle = UpsertArticle(newsRepository),
            selectArticles = SelectArticles(newsRepository),
            deleteArticle = DeleteArticle(newsRepository),
            selectArticle = SelectArticle(newsRepository)

        )
    }

    @Provides
    @Singleton
    fun providesNewsDatabase(
        application: Application
    ): NewsDataBase {
        return Room.databaseBuilder(
            context = application,
            klass = NewsDataBase::class.java,
            name = NEWS_DATABASE_NAME
        ).addTypeConverter(NewsTypeConvertor())
            .fallbackToDestructiveMigration()
            .build()
    }


    @Provides
    @Singleton
    fun provideNewsDao(
        newsDataBase: NewsDataBase
    ): NewsDao = newsDataBase.newsDao

    @Provides
    @Singleton
    fun provideUserDao(
        newsDataBase: NewsDataBase
    ): UserDao = newsDataBase.userDao

    @Provides
    @Singleton
    fun providesUserRepository(
        userDao: UserDao
    ): UserRepository = UserRepositoryImpl(userDao)

    @Provides
    @Singleton
    fun providesUserUseCases(
        userRepository: UserRepository
    ): UsersUseCases {
        return UsersUseCases(
            addUser = AddUser(userRepository),
            getUser = GetUser(userRepository),
            updateUser = UpdateUser(userRepository),
            deleteUser = DeleteUser(userRepository),
            updateUserDetails = UpdateUserDetails(userRepository)
        )
    }

}
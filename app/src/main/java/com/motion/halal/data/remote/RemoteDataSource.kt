package com.motion.halal.data.remote


import com.motion.halal.network.BaseDataSource
import com.motion.halal.helper.Question
import org.koin.dsl.module

val remoteDataSourceModule = module {
    factory { RemoteDataSource(get()) }
}

class RemoteDataSource(private val apiService: Service) : BaseDataSource() {


    suspend fun postQuestion(question: Question) = getResult {
        apiService.postQuestion(question)
    }

    suspend fun getQuestionById(id: Int) = getResult {
        apiService.getQuestionById(id)
    }

    suspend fun getAllQuestion() = getResult {
        apiService.getAllQuestions()
    }

    suspend fun getAllCodes() = getResult {
        apiService.getAllCodes()
    }

    suspend fun getCodeById(id: Int) = getResult {
        apiService.getCodeByID(id)
    }
    suspend fun getAllTime() = getResult {
     apiService.getAllTimes()
    }
    suspend fun getDateTime(date:String) = getResult {
        apiService.getAllDateTime(date)
    }

    suspend fun deleteDateTime(date:String) = getResult {
        apiService.deleteDate(date)
    }
    suspend fun getAllBanner() = getResult {
        apiService.getAllBanner()
    }


}
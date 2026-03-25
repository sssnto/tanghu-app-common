package com.tanghu.sdk.common.api

import retrofit2.http.*
import com.tanghu.sdk.common.dto.*

/**
 * 糖护API接口定义
 */
interface TangHuApi {
    
    // ==================== 用户相关 ====================
    
    @GET("users/{userId}")
    suspend fun getUserProfile(@Path("userId") userId: Long): ApiResponse<UserProfile>
    
    @PUT("users/{userId}")
    suspend fun updateUserProfile(
        @Path("userId") userId: Long,
        @Body profile: UserProfile
    ): ApiResponse<UserProfile>
    
    // ==================== 血糖记录 ====================
    
    @GET("users/{userId}/blood-glucose")
    suspend fun getBloodGlucoseRecords(
        @Path("userId") userId: Long,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): ApiResponse<List<BloodGlucoseRecord>>
    
    @POST("users/{userId}/blood-glucose")
    suspend fun addBloodGlucoseRecord(
        @Path("userId") userId: Long,
        @Body record: BloodGlucoseRecord
    ): ApiResponse<BloodGlucoseRecord>
    
    @DELETE("blood-glucose/{recordId}")
    suspend fun deleteBloodGlucoseRecord(
        @Path("recordId") recordId: Long
    ): ApiResponse<Unit>
}

data class ApiResponse<T>(
    val code: Int,
    val message: String,
    val data: T?
)

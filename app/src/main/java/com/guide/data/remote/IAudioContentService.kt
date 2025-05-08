package com.guide.data.remote

import com.guide.data.remote.response.R
import com.guide.data.remote.response.TableDataInfo
import com.guide.model.Exhibit
import com.guide.model.ExhibitDetail
import com.guide.model.ExhibitSimplifyInfo
import com.guide.model.Exhibition
import com.guide.model.ExhibitionSimplifyInfo
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface IAudioContentService {

    @GET("system/exhibition/simplify/list")
    suspend fun listAllExhibitions(
        @Query("title") title: String = "",
        @Query("subTitle") subTitle: String = "",
        @Query("pageNum") pageNum: Int = 1,
        @Query("pageSize") pageSize: Int = 10
    ): TableDataInfo<ExhibitionSimplifyInfo>

    @GET("system/exhibition/{id}")
    suspend fun getExhibitionDetailById(@Path("id") id: Int): R<Exhibition>

    @GET("system/exhibit/detail/{id}")
    suspend fun getExhibitDetailById(@Path("id") id: Int): R<ExhibitDetail>

    // by normal exhibit list
    @GET("system/exhibit/simplify/list")
    suspend fun listExhibitSimplifyInfo(
        @Query("exhibitionId") exhibitionId: Int? = null,
        @Query("title") title: String? = null,
        @Query("pageNum") pageNum: Int = 1,
        @Query("pageSize") pageSize: Int = 10,
        @Query("accessToken") accessToken: String? = null
    ): TableDataInfo<ExhibitSimplifyInfo>

    // by exhibition detail screen  -> exhibit detail screen
    @GET("system/exhibit/list")
    suspend fun listAllExhibitsByExhibitionId(
        @Query("exhibitionId") exhibitionId: Int
    ): TableDataInfo<Exhibit>

}


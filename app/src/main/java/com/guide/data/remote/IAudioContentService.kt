package com.guide.data.remote

import com.guide.data.remote.response.TableDataInfo
import com.guide.model.Exhibit
import com.guide.model.Exhibition
import retrofit2.http.GET
import retrofit2.http.Query

interface IAudioContentService {

    @GET("system/exhibition/list")
    suspend fun listAllExhibitions(
        @Query("title") title: String = "",
        @Query("subTitle") subTitle: String = "",
        @Query("pageNum") pageNum: Int = 1,
        @Query("pageSize") pageSize: Int = 10
    ): TableDataInfo<Exhibition>

    @GET("system/exhibit/list")
    suspend fun listAllExhibitsByExhibitionId(
        @Query("exhibitionId") exhibitionId: Int
    ): TableDataInfo<Exhibit>

}


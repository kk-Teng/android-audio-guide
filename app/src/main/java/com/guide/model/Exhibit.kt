package com.guide.model


data class Exhibit(
    val picUrl: String = "",
    val era: String = "",
    val title: String = "",
    val information: String = "",
    val introduction: String = "",
    val exhibitionId: Int = 1,
    val audioUrl: String = ""
)

data class ExhibitSimplifyInfo(
    val exhibitId: Int = 1,
    val title: String,
    val picUrl: String,
    val era: String,
    val exhibitionId: Int,
    val exhibitionTitle: String,
)


data class ExhibitDetail(
    val picUrl: String = "",
    val era: String = "",
    val title: String = "",
    val information: String = "",
    val introduction: String = "",
    val exhibitionId: Int = 1,
    val exhibitionTitle: String = "",
    val exhibitionSubTitle: String = "",
    val exhibitionPicUrl: String = "",
    val audioUrl: String = "",
)


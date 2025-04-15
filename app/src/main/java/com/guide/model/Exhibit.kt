package com.guide.model

data class Exhibit(
    val exhibitId: Int = 1,
    val picUrl: String = "",
    val era: String = "",
    val title: String = "",
    val information: String = "",
    val introduction: String = ""
) {

    companion object {
        val samples = listOf(
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/0a49b6ac217146979da13606300255d6.jpg",
                era = "清 1644-1911",
                title = "白玉勺",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/3b708be8026b48c79142791a781676e9.jpg",
                era = "清 1644-1911",
                title = "图配",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/3a0d559e3ae242d59c753a2a8ee6779f.jpg",
                era = "清 1644-1911",
                title = "白玉子料",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/3f55cb46c40143a886230042632bfa61.jpg",
                era = "清 1644-1911",
                title = "白玉",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/1af5d74b1c9741e79fc0aacd03815796.jpg",
                era = "清 1644-1911",
                title = "白玉双立人耳朵炉",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/4c359e920c5049ddb442f2b503c49924.jpg",
                era = "清 1644-1911",
                title = "墨鱼卧牛",
            ),
        )
    }
}
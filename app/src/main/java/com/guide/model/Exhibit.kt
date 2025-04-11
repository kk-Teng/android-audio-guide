package com.guide.model

data class Exhibit(
    val picUrl: String,
    val period: String,
    val title: String,
    val information: String = "明 （1368-1644年）\n纵28横1241.5厘米",
    val introduction: String = "雍正帝曾仿绍兴古兰亭，在圆明园建造" +
            "流杯亭。乾隆帝改造此亭，于亭之八根石柱" +
            "分别摹刻《兰亭》八种，传拓装裱为八册," +
            "即《兰亭八柱帖》册。此为第二册《褚遂良" +
            "摹兰亭序》、第三册《冯承素摹兰亭序》。" +
            "咸丰时，圆明园被焚，兰亭八柱幸未被毁，" +
            "今存中山公园。",
    val belongTo: String = "乐林泉",
) {


    companion object {
        val samples = listOf(
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/0a49b6ac217146979da13606300255d6.jpg",
                period = "清 1644-1911",
                title = "白玉勺",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/3b708be8026b48c79142791a781676e9.jpg",
                period = "清 1644-1911",
                title = "图配",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/3a0d559e3ae242d59c753a2a8ee6779f.jpg",
                period = "清 1644-1911",
                title = "白玉子料",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/3f55cb46c40143a886230042632bfa61.jpg",
                period = "清 1644-1911",
                title = "白玉",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/1af5d74b1c9741e79fc0aacd03815796.jpg",
                period = "清 1644-1911",
                title = "白玉双立人耳朵炉",
            ),
            Exhibit(
                picUrl = "https://ggzl-img.dpm.org.cn/ggbwg8/4c359e920c5049ddb442f2b503c49924.jpg",
                period = "清 1644-1911",
                title = "墨鱼卧牛",
            ),
        )
    }
}
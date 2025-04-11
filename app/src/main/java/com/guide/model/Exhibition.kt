package com.guide.model

import com.guide.R

data class Exhibition(
    val picture: Int,
    val title: String,
    val introduction: String,
    val isRecommend: Boolean,
    val hours: String,
    val spend: String,
    val description: String
) {
    companion object {
        val exhibitions = listOf(
            Exhibition(
                title = "乐林泉",
                introduction = "中外园林文化展",
                picture = R.drawable.exhibition_pic,
                isRecommend = true,
                hours = "2.5",
                spend = "12",
                description = "\t\t\t\t凌家滩遗址，是中华文明古国时代第一阶段标志性遗址之一，距今已有5800年至5300年的历史。这颗深藏于安徽省含山县铜闸镇凌家滩村的璀璨明珠，是长江下游同时期面积最大、保存最完整的聚落遗址，与红山文化、良渚文化并称“史前三大玉文化中心”。严文明先生认为：“在长江中下游，凌家滩是首先走上文明化道路的先锋队。”它以发达的治玉水平、神秘的宗教信仰、开放的交流共生，实证了中华五千多年的文明史。 "
            ),
            Exhibition(
                title = "业守精勤 匠心永驻",
                introduction = "罗哲文百年文化诞辰纪念展",
                picture = R.drawable.exhibition_pic_1,
                isRecommend = true,
                hours = "2.5h",
                spend = "12",

                description = ""
            ),
            Exhibition(
                title = "业守精勤 匠心永驻",
                introduction = "罗哲文百年文化诞辰纪念展",
                picture = R.drawable.exhibition_pic_1,
                isRecommend = false,
                hours = "2.5h",
                spend = "12",
                description = ""
            ),
            Exhibition(
                title = "业守精勤 匠心永驻",
                introduction = "罗哲文百年文化诞辰纪念展",
                picture = R.drawable.exhibition_pic_1,
                isRecommend = true,
                hours = "2.5h",
                spend = "12",
                description = ""
            ),
        )
    }
}
package com.guide.model

import kotlinx.serialization.Serializable

data class ExhibitionSimplifyInfo(
    val exhibitionId: Int,
    val title: String,
    val subTitle: String,
    val picUrl: String
)

@Serializable
data class Exhibition(
    val exhibitionId: Int = 1,
    val picUrl: String = "",
    val title: String = "",
    val subTitle: String = "",
    val hours: String = "",
    val spend: String = "",
    val description: String = ""
) {
    companion object {
        val exhibitions = listOf(
            Exhibition(
                title = "乐林泉",
                subTitle = "中外园林文化展",
                picUrl = "https://www.dpm.org.cn/Uploads/image/2025/03/31/%E5%B1%95%E8%A7%88%E6%B5%B7%E6%8A%A5wap600-384%E4%B9%90%E6%9E%97%E6%B3%89%E2%80%94%E2%80%94%E4%B8%AD%E5%A4%96%E5%9B%AD%E6%9E%97%E6%96%87%E5%8C%96%E5%B1%95-LGlzoPLGZ313.jpg",
                hours = "2.5",
                spend = "12",
                description = "\t\t\t\t凌家滩遗址，是中华文明古国时代第一阶段标志性遗址之一，距今已有5800年至5300年的历史。这颗深藏于安徽省含山县铜闸镇凌家滩村的璀璨明珠，是长江下游同时期面积最大、保存最完整的聚落遗址，与红山文化、良渚文化并称“史前三大玉文化中心”。严文明先生认为：“在长江中下游，凌家滩是首先走上文明化道路的先锋队。”它以发达的治玉水平、神秘的宗教信仰、开放的交流共生，实证了中华五千多年的文明史。 "
            ),
            Exhibition(
                title = "业守精勤 匠心永驻",
                subTitle = "罗哲文百年文化诞辰纪念展",
                picUrl = "https://www.dpm.org.cn/Uploads/image/2025/03/31/%E5%B1%95%E8%A7%88%E6%B5%B7%E6%8A%A5wap600-384%E4%B9%90%E6%9E%97%E6%B3%89%E2%80%94%E2%80%94%E4%B8%AD%E5%A4%96%E5%9B%AD%E6%9E%97%E6%96%87%E5%8C%96%E5%B1%95-LGlzoPLGZ313.jpg",
                hours = "2.5h",
                spend = "13",
                description = "\t\t\t\t凌家滩遗址，是中华文明古国时代第一阶段标志性遗址之一，距今已有5800年至5300年的历史。这颗深藏于安徽省含山县铜闸镇凌家滩村的璀璨明珠，是长江下游同时期面积最大、保存最完整的聚落遗址，与红山文化、良渚文化并称“史前三大玉文化中心”。严文明先生认为：“在长江中下游，凌家滩是首先走上文明化道路的先锋队。”它以发达的治玉水平、神秘的宗教信仰、开放的交流共生，实证了中华五千多年的文明史。 "
            ),
            Exhibition(
                title = "业守精勤 匠心永驻",
                subTitle = "罗哲文百年文化诞辰纪念展",
                picUrl = "https://www.dpm.org.cn/Uploads/image/2025/03/31/%E5%B1%95%E8%A7%88%E6%B5%B7%E6%8A%A5wap600-384%E4%B9%90%E6%9E%97%E6%B3%89%E2%80%94%E2%80%94%E4%B8%AD%E5%A4%96%E5%9B%AD%E6%9E%97%E6%96%87%E5%8C%96%E5%B1%95-LGlzoPLGZ313.jpg",
                hours = "2.5h",
                spend = "14",
                description = "\t\t\t\t凌家滩遗址，是中华文明古国时代第一阶段标志性遗址之一，距今已有5800年至5300年的历史。这颗深藏于安徽省含山县铜闸镇凌家滩村的璀璨明珠，是长江下游同时期面积最大、保存最完整的聚落遗址，与红山文化、良渚文化并称“史前三大玉文化中心”。严文明先生认为：“在长江中下游，凌家滩是首先走上文明化道路的先锋队。”它以发达的治玉水平、神秘的宗教信仰、开放的交流共生，实证了中华五千多年的文明史。 "
            ),
            Exhibition(
                title = "业守精勤 匠心永驻",
                subTitle = "罗哲文百年文化诞辰纪念展",
                picUrl = "https://www.dpm.org.cn/Uploads/image/2025/03/31/%E5%B1%95%E8%A7%88%E6%B5%B7%E6%8A%A5wap600-384%E4%B9%90%E6%9E%97%E6%B3%89%E2%80%94%E2%80%94%E4%B8%AD%E5%A4%96%E5%9B%AD%E6%9E%97%E6%96%87%E5%8C%96%E5%B1%95-LGlzoPLGZ313.jpg",
                hours = "2.5h",
                spend = "15",
                description = "\t\t\t\t凌家滩遗址，是中华文明古国时代第一阶段标志性遗址之一，距今已有5800年至5300年的历史。这颗深藏于安徽省含山县铜闸镇凌家滩村的璀璨明珠，是长江下游同时期面积最大、保存最完整的聚落遗址，与红山文化、良渚文化并称“史前三大玉文化中心”。严文明先生认为：“在长江中下游，凌家滩是首先走上文明化道路的先锋队。”它以发达的治玉水平、神秘的宗教信仰、开放的交流共生，实证了中华五千多年的文明史。 "
            ),
        )
    }
}
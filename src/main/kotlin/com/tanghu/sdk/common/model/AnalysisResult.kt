package com.tanghu.sdk.common.model

import java.time.LocalDateTime

/**
 * 血糖分析结果
 */
data class AnalysisResult(
    val date: String,
    val avgValue: Double,
    val minValue: Double,
    val maxValue: Double,
    val inRangePercentage: Double,  // 目标范围内的时间占比
    val riskLevel: RiskLevel
)

enum class RiskLevel {
    LOW,      // 低风险
    MEDIUM,   // 中风险
    HIGH      // 高风险
}

/**
 * 周报/月报统计数据
 */
data class Statistics(
    val period: String,  // "2026-W12" 或 "2026-03"
    val totalRecords: Int,
    val avgGlucose: Double,
    val inRangeRate: Double,
    val trend: TrendDirection
)

enum class TrendDirection {
    IMPROVING,  // 改善
    STABLE,      // 稳定
    WORSENING    // 恶化
}

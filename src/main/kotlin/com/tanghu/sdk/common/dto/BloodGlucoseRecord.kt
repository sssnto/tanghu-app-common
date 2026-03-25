package com.tanghu.sdk.common.dto

import java.time.LocalDateTime

/**
 * 血糖记录数据传输对象
 * @property id 记录ID
 * @property userId 用户ID
 * @property value 血糖值 (mmol/L)
 * @property measureTime 测量时间
 * @property measureType 测量类型 (FASTING, BEFORE_MEAL, AFTER_MEAL, BEDTIME)
 * @property note 备注
 */
data class BloodGlucoseRecord(
    val id: Long = 0,
    val userId: Long,
    val value: Double,
    val measureTime: LocalDateTime,
    val measureType: MeasureType,
    val note: String? = null
)

enum class MeasureType {
    FASTING,      // 空腹
    BEFORE_MEAL,  // 餐前
    AFTER_MEAL,   // 餐后
    BEDTIME       // 睡前
}

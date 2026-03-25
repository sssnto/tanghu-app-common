package com.tanghu.sdk.common.dto

/**
 * 用户资料数据传输对象
 * @property id 用户ID
 * @property name 姓名
 * @property birthday 出生日期
 * @property diabetesType 糖尿病类型 (TYPE_1, TYPE_2, GESTATIONAL)
 * @property diagnosisDate 确诊日期
 * @property targetGlucoseMin 目标血糖下限 (mmol/L)
 * @property targetGlucoseMax 目标血糖上限 (mmol/L)
 */
data class UserProfile(
    val id: Long = 0,
    val name: String,
    val birthday: String,
    val diabetesType: DiabetesType,
    val diagnosisDate: String,
    val targetGlucoseMin: Double = 3.9,
    val targetGlucoseMax: Double = 7.8
)

enum class DiabetesType {
    TYPE_1,      // 1型糖尿病
    TYPE_2,      // 2型糖尿病
    GESTATIONAL  // 妊娠糖尿病
}

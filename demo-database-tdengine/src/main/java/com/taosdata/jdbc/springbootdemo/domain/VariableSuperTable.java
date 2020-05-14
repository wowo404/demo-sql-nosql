package com.taosdata.jdbc.springbootdemo.domain;

/**
 * 超级表==监测项
 * 注意：此枚举不代表所有的超级表，只代表了监测项对应的超级表
 */
public enum VariableSuperTable {
    temperature("温度", "℃", 2, 1L),
    pressure("压力", "Pa", 2, 2L),
    liquid_level("液位", "米", 2, 3L),
    air_pm25("Pm2.5", "μg/m³", 2, 4L),
    air_pm10("Pm10", "μg/m³", 2, 5L),
    air_pm100("Pm100", "μg/m³", 2, 6L),
    noise("噪音", "dB", 2, 7L),
    electric_current("电流", "A", 2, 8L),
    voltage("电压", "V", 2, 9L),
    active_power("有功功率", "kW", 2, 10L),
    reactive_power("无功功率", "kW", 2, 11L),
    switcher("启停", "", 4, 12L),
    switcher_ready("备妥", "", 4, 13L),
    ph_value("pH", "", 2, 14L),
    electrical_conductivity("电导率", "uS/cm", 2, 15L),
    oxygen_content("氧含量", "mg/L", 2, 16L),
    turbidity("浊度", "mg/L", 2, 17L),
    flow("流量", "m³/s", 2, 18L),
    flow_rate("流速", "m/s", 2, 19L),
    angle("角度", "°", 2, 20L),
    displacement_effective_value("位移有效值", "mm", 2, 21L),
    displacement_peek_value("位移峰值", "mm", 2, 22L),
    displacement_peek_peek_value("位移峰峰值", "mm", 2, 23L),
    speed_effective_value("速度有效值", "mm/s", 2, 24L),
    speed_peek_value("速度峰值", "mm/s", 2, 25L),
    speed_peek_peek_value("速度峰峰值", "mm/s", 2, 26L),
    acceleration_effective_value("加速度有效值", "mm/s²", 2, 27L),
    acceleration_peek_value("加速度峰值", "mm/s²", 2, 28L),
    acceleration_peek_peek_value("加速度峰峰值", "mm/s²", 2, 29L),
    envelope_effective_value("包络有效值", "mm/s²", 2, 30L),
    envelope_peek_value("包络峰值", "mm/s²", 2, 31L),
    absolute_mean_value("绝对均值", "mm/s²", 2, 32L),
    kurtosis("峭度", "", 2, 33L),
    skewness("歪度", "", 2, 34L),
    bias_normal_distribution_index("偏态指标", "", 2, 35L),
    kurtosis_index("峭度指标", "", 2, 36L),
    waveform_index("波形指标", "", 2, 37L),
    peek_index("峰值指标", "", 2, 38L),
    impulsion_index("脉冲指标", "", 2, 39L),
    tolerance_index("裕度指标", "", 2, 40L);

    public String desc;
    public String unit;
    public Integer dataType;//数据类型 1=整数 2=浮点数 3=字符 4=布尔型
    public Long id;

    VariableSuperTable(String desc, String unit, Integer dataType, Long id) {
        this.desc = desc;
        this.unit = unit;
        this.dataType = dataType;
        this.id = id;
    }

    public static VariableSuperTable getById(Long id) {
        for (VariableSuperTable stableName : VariableSuperTable.values()) {
            if (stableName.id.equals(id)) {
                return stableName;
            }
        }
        throw new EnumConstantNotPresentException(VariableSuperTable.class, String.valueOf(id));
    }
}

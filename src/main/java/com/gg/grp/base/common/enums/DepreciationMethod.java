package com.gg.grp.base.common.enums;

/**
 * 折旧方法枚举
 * @author rmx
 */
public enum DepreciationMethod {

    /**
     * 年限平均法（直线法）
     */
    STRAIGHT_LINE("01", "年限平均法", "直线法，每期折旧额相等"),

    /**
     * 双倍余额递减法
     */
    DOUBLE_DECLINING_BALANCE("02", "双倍余额递减法", "前期折旧多，后期折旧少的加速折旧法"),

    /**
     * 年数总和法
     */
    SUM_OF_YEARS_DIGITS("03", "年数总和法", "以年数为基础的加速折旧法"),

    /**
     * 工作量法
     */
    UNITS_OF_PRODUCTION("04", "工作量法", "根据实际工作量计算折旧");

    /**
     * 方法代码
     */
    private final String code;

    /**
     * 方法名称
     */
    private final String name;

    /**
     * 方法描述
     */
    private final String description;

    DepreciationMethod(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据代码获取折旧方法
     * @param code 折旧方法代码
     * @return 折旧方法枚举，如果未找到则返回年限平均法
     */
    public static DepreciationMethod getByCode(String code) {
        if (code == null) {
            return STRAIGHT_LINE; // 默认使用年限平均法
        }
        
        for (DepreciationMethod method : values()) {
            if (method.getCode().equals(code)) {
                return method;
            }
        }
        
        return STRAIGHT_LINE; // 未找到匹配的方法时，默认使用年限平均法
    }

    /**
     * 根据名称获取折旧方法
     * @param name 折旧方法名称
     * @return 折旧方法枚举，如果未找到则返回null
     */
    public static DepreciationMethod getByName(String name) {
        if (name == null) {
            return null;
        }
        
        for (DepreciationMethod method : values()) {
            if (method.getName().equals(name)) {
                return method;
            }
        }
        
        return null;
    }
} 
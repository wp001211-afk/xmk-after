package com.gg.grp.base.common.tool;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author: WangPeng
 * @createTime: 2025/11/19 15:41
 * @description: 金额大写转换工具类，支持小数点后两位，第三位四舍五入
 * @version: v1.0
 */
public class AmountToChineseUtil {

    // 中文数字
    private static final String[] CN_NUMBERS = {"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖"};

    // 整数部分单位
    private static final String[] CN_INTEGER_UNIT = {"", "拾", "佰", "仟"};

    // 小数部分单位
    private static final String[] CN_DECIMAL_UNIT = {"角", "分"};

    // 整数部分大单位
    private static final String[] CN_BIG_UNIT = {"", "万", "亿", "兆"};

    /**
     * 将数字金额转换为中文大写金额
     * @param amount 金额数值
     * @return 中文大写金额字符串
     */
    public static String convert(BigDecimal amount) {
        if (amount == null) {
            return "零元整";
        }

        // 四舍五入到分（小数点后两位）
        BigDecimal roundedAmount = amount.setScale(2, RoundingMode.HALF_UP);

        // 判断是否为负数
        boolean isNegative = roundedAmount.compareTo(BigDecimal.ZERO) < 0;
        if (isNegative) {
            roundedAmount = roundedAmount.abs();
        }

        // 分离整数和小数部分
        long integerPart = roundedAmount.longValue();
        int decimalPart = roundedAmount.remainder(BigDecimal.ONE)
                .multiply(new BigDecimal(100))
                .intValue();

        // 转换整数部分
        String integerStr = convertIntegerPart(integerPart);

        // 转换小数部分
        String decimalStr = convertDecimalPart(decimalPart);

        // 拼接结果
        StringBuilder result = new StringBuilder();
        if (isNegative) {
            result.append("负");
        }

        // 处理整数部分
        if (integerPart == 0 && decimalPart == 0) {
            // 金额为0的情况
            return "零元整";
        } else if (integerPart == 0) {
            // 整数部分为0，小数部分不为0
            result.append(decimalStr);
        } else {
            // 整数部分不为0
            result.append(integerStr).append("元");
            if (decimalPart > 0) {
                result.append(decimalStr);
            } else {
                result.append("整");
            }
        }

        return result.toString();
    }

    /**
     * 转换整数部分
     */
    private static String convertIntegerPart(long integerPart) {
        if (integerPart == 0) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        String integerStr = String.valueOf(integerPart);
        int length = integerStr.length();

        // 用于标记是否需要添加"零"
        boolean needZero = false;

        for (int i = 0; i < length; i++) {
            int digit = integerStr.charAt(i) - '0';
            int unitIndex = length - i - 1;
            int bigUnitIndex = unitIndex / 4;
            int smallUnitIndex = unitIndex % 4;

            // 处理零
            if (digit == 0) {
                needZero = true;
                // 在万、亿、兆位添加大单位
                if (smallUnitIndex == 0 && bigUnitIndex > 0) {
                    result.append(CN_BIG_UNIT[bigUnitIndex]);
                    needZero = false;
                }
            } else {
                // 如果需要添加零
                if (needZero) {
                    result.append("零");
                    needZero = false;
                }

                // 添加数字
                result.append(CN_NUMBERS[digit]);

                // 添加小单位
                if (smallUnitIndex > 0) {
                    result.append(CN_INTEGER_UNIT[smallUnitIndex]);
                }

                // 添加大单位
                if (smallUnitIndex == 0 && bigUnitIndex > 0) {
                    result.append(CN_BIG_UNIT[bigUnitIndex]);
                }
            }
        }

        return result.toString();
    }

    /**
     * 转换小数部分
     */
    private static String convertDecimalPart(int decimalPart) {
        if (decimalPart == 0) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int jiao = decimalPart / 10; // 角
        int fen = decimalPart % 10;  // 分

        // 直接输出角分，不添加"零"
        if (jiao > 0) {
            result.append(CN_NUMBERS[jiao]).append(CN_DECIMAL_UNIT[0]);
        }

        if (fen > 0) {
            result.append(CN_NUMBERS[fen]).append(CN_DECIMAL_UNIT[1]);
        }

        return result.toString();
    }

    /**
     * 重载方法，支持double类型
     */
    public static String convert(double amount) {
        return convert(BigDecimal.valueOf(amount));
    }

    /**
     * 重载方法，支持String类型
     */
    public static String convert(String amount) {
        try {
            return convert(new BigDecimal(amount));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("无效的金额格式: " + amount);
        }
    }

    /**
     * 测试方法
     */
    public static void main(String[] args) {
        // 测试用例
        double[] testAmounts = {
                2020004.015,  // 贰佰零贰万零肆元零贰分
                123.45,        // 壹佰贰拾叁元肆角伍分
                1000.00,       // 壹仟元整
                1000.01,       // 壹仟元零壹分
                0.10,          // 壹角
                0.01,          // 壹分
                0.00,          // 零元整
                1000000.56,    // 壹佰万元伍角陆分
                1234567.89,    // 壹佰贰拾叁万肆仟伍佰陆拾柒元捌角玖分
                -123.45        // 负壹佰贰拾叁元肆角伍分
        };

        for (double amount : testAmounts) {
            System.out.println(amount + " -> " + convert(amount));
        }

        // 测试字符串输入
        System.out.println("\n字符串输入测试:");
        System.out.println("2020004.015 -> " + convert("2020004.015"));
        System.out.println("0.1 -> " + convert("0.1"));
        System.out.println("0.01 -> " + convert("0.01"));
        System.out.println("0.0 -> " + convert("0.0"));
    }
}

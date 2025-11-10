package com.gg.grp.base.utils;

public class ConvertUtils {
    public static Boolean convertStringToBoolean(String str) {
        return str.equals("1");
    }
    public static String convertBooleanToString(Boolean bool) {
        return bool ? "1" : "0";
    }
}
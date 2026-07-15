package com.steel.material.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 日期工具类
 *
 * @author steel
 */
public final class DateUtils {

    private DateUtils() {}

    public static final String STANDARD_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String DATE_PATTERN = "yyyy-MM-dd";
    public static final String TIME_PATTERN = "HH:mm:ss";

    private static final DateTimeFormatter STANDARD_FORMATTER = DateTimeFormatter.ofPattern(STANDARD_PATTERN);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(DATE_PATTERN);

    /**
     * 格式化为标准日期时间：yyyy-MM-dd HH:mm:ss
     */
    public static String formatStandard(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.format(STANDARD_FORMATTER);
    }

    /**
     * 格式化为日期：yyyy-MM-dd
     */
    public static String formatDate(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.format(DATE_FORMATTER);
    }

    /**
     * 获取当前时间的标准格式字符串
     */
    public static String now() {
        return formatStandard(LocalDateTime.now());
    }
}

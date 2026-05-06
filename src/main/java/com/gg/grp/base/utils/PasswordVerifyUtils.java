package com.gg.grp.base.utils;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.regex.Pattern;

/**
 * 登录密码校验工具。
 * <p>
 * 约定（与业界 {@code matches} 语义一致）：
 * <ul>
 *   <li>{@code true}  → 匹配通过</li>
 *   <li>{@code false} → 不匹配 / 入参为空 / 入参格式非法</li>
 * </ul>
 * 前端必须传入 32 位 MD5（大小写不敏感）。数据库中若仍为明文，会按 MD5 后再比对（历史兼容）。
 */
public final class PasswordVerifyUtils {

    private static final Pattern MD5_HEX = Pattern.compile("^[a-fA-F0-9]{32}$");

    private PasswordVerifyUtils() {
    }

    /**
     * 校验前端传入的 MD5 密码是否与数据库存储的密码匹配。
     *
     * @param requestPassword 前端传入的密码（必须为 32 位 MD5 hex）
     * @param storedPassword  数据库中存储的密码（MD5 hex 或明文，空值视为不匹配）
     * @return {@code true} 表示匹配通过；{@code false} 表示不匹配或入参非法
     */
    public static boolean matches(String requestPassword, String storedPassword) {
        if (StringUtils.isBlank(requestPassword) || StringUtils.isBlank(storedPassword)) {
            return false;
        }

        String req = requestPassword.trim();
        String db = storedPassword.trim();

        if (!MD5_HEX.matcher(req).matches()) {
            return false;
        }

        String dbHash = MD5_HEX.matcher(db).matches() ? db : md5(db);
        return equalsIgnoreCaseConstantTime(req, dbHash);
    }

    private static boolean equalsIgnoreCaseConstantTime(String a, String b) {
        byte[] ab = a.toLowerCase().getBytes(StandardCharsets.US_ASCII);
        byte[] bb = b.toLowerCase().getBytes(StandardCharsets.US_ASCII);
        return MessageDigest.isEqual(ab, bb);
    }

    private static String md5(String value) {
        return DigestUtils.md5DigestAsHex(value.getBytes(StandardCharsets.UTF_8));
    }
}

package com.gg.grp.base.common.config;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.net.*;
import java.util.Enumeration;

@Component
@Slf4j
public class StartupLogger implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(StartupLogger.class);

    @Value("${server.port}")
    private int serverPort;

    @Value("${spring.profiles.active}")
    private String environment;


    private static final String TITLE = "建设学院项目库系统启动成功";
    private static final String BORDER_CHAR = "*";

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String serverIP = findHostIp();
        if (serverIP == null) {
            try {
                serverIP = InetAddress.getLocalHost().getHostAddress();
            } catch (UnknownHostException e) {
                log.warn("无法确定主机IP地址，将回退到localhost", e);
                serverIP = "localhost";
            }
        }
        String baseUrl = "http://" + serverIP + ":" + serverPort + "/grp";

        if ("dev".equals(environment)) {
            // 自动打开浏览器
            openBrowser(baseUrl);
        }

        // 1. 动态计算边框宽度
        // 比较标题和 URL 的显示宽度，取最长值
        int maxDisplayWidth = Math.max(getDisplayWidth(TITLE), getDisplayWidth(baseUrl));

        // 加上两边的星号和空格，确保有足够的内边距
        int totalWidth = maxDisplayWidth + 6; // 例如，"* <text>  *"（左右各预留2个空格加1个边框字符）

        // 2. 构建格式化的多行日志字符串
        StringBuilder sb = new StringBuilder();

        // 顶部边框
        sb.append(repeat(BORDER_CHAR, totalWidth)).append("\n");

        // 中间内容行
        sb.append(formatLine(totalWidth, TITLE)).append("\n");
        sb.append(formatLine(totalWidth, baseUrl)).append("\n");

        // 底部边框
        sb.append(repeat(BORDER_CHAR, totalWidth)).append("\n");

        // 3. 打印最终的日志
        // 在顶部加一个换行符，让日志更显眼
        logger.info("\n" + sb.toString());
    }

    private void openBrowser(String url) {
        // 尝试Desktop方式（优先）
        if (tryDesktopBrowse(url)) {
            return;
        }

        // 尝试系统命令方式（兼容无桌面环境或Desktop不支持的情况）
        try {
            String os = System.getProperty("os.name").toLowerCase();
            Process process;

            if (os.contains("win")) {
                try {
                    process = new ProcessBuilder("cmd", "/c", "start", "chrome", url).start();
                    log.info("已通过Chrome浏览器打开: {}", url);
                } catch (Exception chromeException) {
                    // Chrome打开失败，回退到默认浏览器
                    log.debug("Chrome浏览器打开失败，回退到默认浏览器: {}", chromeException.getMessage());
                    process = new ProcessBuilder("cmd", "/c", "start", url).start();
                    log.info("已通过默认浏览器打开: {}", url);
                }
            } else if (os.contains("mac")) {
                // Mac: 使用open命令
                process = new ProcessBuilder("open", url).start();
            } else if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
                // Linux/Unix: 使用xdg-open命令（大多数桌面环境支持）
                process = new ProcessBuilder("xdg-open", url).start();
            } else {
                log.warn("不支持的操作系统，无法打开浏览器");
                return;
            }
            log.info("已通过系统命令打开浏览器: {}", url);
        } catch (Exception e) {
            log.warn("系统命令打开浏览器失败: {}", e.getMessage());
        }
    }

    /**
     * 尝试用Desktop方式打开浏览器，返回是否成功
     */
    private boolean tryDesktopBrowse(String url) {
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();
                if (desktop.isSupported(Desktop.Action.BROWSE)) {
                    desktop.browse(new URI(url));
                    log.info("已通过Desktop打开浏览器: {}", url);
                    return true;
                } else {
                    log.debug("当前环境不支持Desktop.BROWSE动作");
                }
            } else {
                log.debug("当前环境不支持Desktop功能（可能是无图形界面环境）");
            }
        } catch (Exception e) {
            log.debug("Desktop方式打开浏览器失败: {}", e.getMessage());
        }
        return false;
    }


    private String findHostIp() {
        String candidateAddress = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface ni = networkInterfaces.nextElement();
                // 忽略非活动、虚拟和环回接口
                if (!ni.isUp() || ni.isLoopback() || ni.isVirtual()) {
                    continue;
                }
                Enumeration<InetAddress> inetAddresses = ni.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress address = inetAddresses.nextElement();
                    // 只关心IPv4地址
                    if (address instanceof java.net.Inet4Address) {
                        // 优先选择站点本地地址（如 192.168.x.x）
                        if (address.isSiteLocalAddress()) {
                            return address.getHostAddress();
                        }
                        // 保存第一个非环回地址作为备选
                        if (!address.isLoopbackAddress() && candidateAddress == null) {
                            candidateAddress = address.getHostAddress();
                        }
                    }
                }
            }
        } catch (SocketException e) {
            log.error("获取主机IP地址时发生SocketException", e);
        }
        return candidateAddress;
    }

    // 格式化并居中一行文本
    private String formatLine(int totalWidth, String text) {
        // 计算文本的显示宽度（中文字符占2个位置）
        int displayWidth = getDisplayWidth(text);
        
        // 计算左右padding的总数（减去2是因为左右边框各占1个字符）
        int totalPadding = totalWidth - displayWidth - 2;
        
        // 左padding和右padding
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding; // 确保总宽度正确
        
        // 构建格式化的行
        String leftSpaces = repeat(" ", leftPadding);
        String rightSpaces = repeat(" ", rightPadding);
        
        return BORDER_CHAR + leftSpaces + text + rightSpaces + BORDER_CHAR;
    }

    // 计算字符串的显示宽度（中文字符占2个位置，英文字符占1个位置）
    private int getDisplayWidth(String text) {
        int width = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            // 判断是否为中文字符（简单判断，涵盖常用中文字符范围）
            if ((c >= 0x4E00 && c <= 0x9FFF) || // CJK统一表意文字
                (c >= 0x3400 && c <= 0x4DBF) || // CJK扩展A
                (c >= 0xF900 && c <= 0xFAFF) || // CJK兼容表意文字
                (c >= 0x3000 && c <= 0x303F) || // CJK符号和标点
                (c >= 0xFF00 && c <= 0xFFEF)) {  // 全角ASCII
                width += 2; // 中文字符占2个显示位置
            } else {
                width += 1; // 其他字符占1个显示位置
            }
        }
        return width;
    }

    // 重复字符的辅助方法
    private String repeat(String s, int count) {
        return new String(new char[count]).replace("\0", s);
    }

}

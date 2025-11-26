package com.gg.grp.base.utils;

import com.gg.grp.base.common.enums.BillnoType;
import org.apache.commons.lang3.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 单据工具类
 */
public class BillUtils {
    
    private static final AtomicInteger counter = new AtomicInteger(1);
    
    /**
     * 根据单据号判断单据类型
     * @param billNo 单据号
     * @return 单据类型代码：CGJH, CGSQ, CGZB, CGJG, CGYS, ZCSQML, ZCSQMX
     */
    public static String getBillTypeByBillNo(String billNo) {
        if (StringUtils.isBlank(billNo)) {
            return null;
        }
        
        // 根据单据号前缀判断类型
        if (billNo.startsWith("CGJH")) {
            return "CGJH"; // 采购计划
        } else if (billNo.startsWith("CGSQ")) {
            return "CGSQ"; // 采购申请
        } else if (billNo.startsWith("CGZB")) {
            return "CGZB"; // 采购招标
        } else if (billNo.startsWith("CGJG")) {
            return "CGJG"; // 采购结果
        } else if (billNo.startsWith("CGYS")) {
            return "CGYS"; // 采购验收
        } else if (billNo.startsWith("ZCSQ")) {
            return "ZCSQML"; // 资产申请目录（修改为ZCSQ前缀）
        } else if (billNo.startsWith("ZCSQML")) {
            return "ZCSQML"; // 资产申请目录（兼容旧格式）
        } else if (billNo.startsWith("ZCSQMX")) {
            return "ZCSQMX"; // 资产申请明细
        }
        return null; // 无法判断
    }

    /**
     * 生成单据编号
     * @param billnoType 单据类型
     * @return 单据编号
     */
    public static String generateBillNo(BillnoType billnoType) {
        // 如果是资产申请目录，使用特殊格式：ZCSQ年月日0001
//        if (billnoType == BillnoType.ZCSQ) {
//            return generateZcSqmlBillNo();
//        }
        
        // 如果是资产申请明细，使用特殊格式：ZCSQMX年月日0001
//        if (billnoType == BillnoType.ZCSQMX) {
//            return generateZcSqmxBillNo();
//        }
        
        // 其他类型使用原来的逻辑
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String timestamp = sdf.format(new Date());
        int sequence = counter.getAndIncrement();
        if (sequence > 999) {
            counter.set(1);
            sequence = 1;
        }
        
        return billnoType.getBillType() + timestamp + String.format("%03d", sequence);
    }
    
    /**
     * 生成资产申请目录编号，格式：ZCSQ年月日0001
     * @return 资产申请目录编号
     */
    private static String generateZcSqmlBillNo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        
        // 使用线程安全的计数器生成序号
        int sequence = counter.getAndIncrement();
        if (sequence > 9999) {
            counter.set(1);
            sequence = 1;
        }
        
        return "ZCSQ" + dateStr + String.format("%04d", sequence);
    }
    
    /**
     * 生成资产申请明细编号，格式：ZCSQMX年月日0001
     * @return 资产申请明细编号
     */
    private static String generateZcSqmxBillNo() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        
        // 使用线程安全的计数器生成序号
        int sequence = counter.getAndIncrement();
        if (sequence > 9999) {
            counter.set(1);
            sequence = 1;
        }
        
        return "ZCSQMX" + dateStr + String.format("%04d", sequence);
    }
    
    /**
     * 根据数据库查询生成资产申请目录编号（推荐使用，确保唯一性）
     * @param maxSequenceProvider 获取当天最大序号的函数接口
     * @return 资产申请目录编号
     */
    public static String generateZcSqmlBillNoWithDbCheck(java.util.function.Supplier<Integer> maxSequenceProvider) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        
        // 从数据库获取当天最大序号
        Integer maxSeq = maxSequenceProvider.get();
        int nextSeq = (maxSeq == null ? 0 : maxSeq) + 1;
        
        return "ZCSQ" + dateStr + String.format("%04d", nextSeq);
    }
} 
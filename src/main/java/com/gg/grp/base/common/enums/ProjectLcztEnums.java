package com.gg.grp.base.common.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/13 11:39
 * @description:
 * @version: v1.0
 */
@Getter
public enum ProjectLcztEnums {
    // 主要流程阶段
    DECLARATION(1, "申报", false),
    ARGUMENTATION(2, "论证", false),
    PROCUREMENT_APPLICATION(3, "项目修订", false),
    CONTRACT_SIGNING(4, "项目申购", false),
    CONSTRUCTION(5, "建设", false),
    ACCEPTANCE(6, "验收", false),
    PAYMENT(7, "支付", false),

    // 评审阶段（如果需要的话）
    DECLARATION_REVIEW(11, "申报评审", true),
    ARGUMENTATION_REVIEW(12, "论证评审", true),
    PROCUREMENT_REVIEW(13, "申购评审", true),
    CONTRACT_REVIEW(14, "签订评审", true),
    CONSTRUCTION_REVIEW(15, "建设评审", true),
    ACCEPTANCE_REVIEW(16, "验收评审", true),
    PAYMENT_REVIEW(17, "支付评审", true);

    /**
     * 阶段代码
     */
    private final Integer code;
    /**
     * 阶段描述
     */
    private final String description;
    /**
     * 是否为评审阶段
     */
    private final boolean isReviewStage;

    ProjectLcztEnums(Integer code, String description, boolean isReviewStage) {
        this.code = code;
        this.description = description;
        this.isReviewStage = isReviewStage;
    }

    public static ProjectLcztEnums getCodeByDescription(String description) {
        for (ProjectLcztEnums value : values()) {
            if (value.getDescription().equals(description)) {
                return value;
            }
        }
        return null;
    }
    public static String getDescriptionByCode(Integer code) {
        for (ProjectLcztEnums value : values()) {
            if (value.getCode().equals(code)) {
                return value.getDescription();
            }
        }
        return null;
    }

    // 根据code获取枚举值
    public static ProjectLcztEnums getByCode(int code) {
        for (ProjectLcztEnums value : values()) {
            if (value.getCode() == code) {
                return value;
            }
        }
        return null;
    }

    // 获取主要阶段（非评审阶段）
    public static List<ProjectLcztEnums> getMainStages() {
        return Arrays.stream(values())
                .filter(stage -> !stage.isReviewStage())
                .collect(Collectors.toList());
    }

    // 获取评审阶段
    public static List<ProjectLcztEnums> getReviewStages() {
        return Arrays.stream(values())
                .filter(ProjectLcztEnums::isReviewStage)
                .collect(Collectors.toList());
    }
}

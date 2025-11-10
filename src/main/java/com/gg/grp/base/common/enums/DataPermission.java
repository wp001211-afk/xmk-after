package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum DataPermission {
    ZY("9001","职员"),
    BZ("9002","部长"),
    GLY("9003","管理员");
    private String datacode;
    private String dataname;
}

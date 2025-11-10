package com.gg.grp.base.utils;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.DataPermission;
import com.gg.grp.base.model.pojo.GpmData;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.service.GpmUserdataService;
import com.gg.grp.base.service.ZyxxService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class DataPermissionUtils {
    private static GpmUserdataService userdataService;
    private static ZyxxService zyxxService;

    @Autowired
    private GpmUserdataService userdataService_instance;
    @Autowired
    private ZyxxService zyxxService_instance;

    @PostConstruct
    public void init() {
        userdataService = this.userdataService_instance;
        zyxxService = this.zyxxService_instance;
    }

    /**
     * 获取用户数据权限代码
     * @param zydm 职员代码
     * @return 数据权限代码
     */
    public static String getUserDataPermission(String zydm) {
        try {
            GpmData gpmData = userdataService.getUserDataPermission(zydm);
            if (gpmData != null && StringUtils.isNotBlank(gpmData.getDatacode())) {
                return gpmData.getDatacode();
            }
        } catch (Exception e) {
            // 如果查询失败，返回默认权限
        }
        return DataPermission.ZY.getDatacode(); // 默认返回职员权限
    }

    /**
     * 获取当前登录用户的数据权限代码
     * @return 数据权限代码
     */
    public static String getCurrentUserDataPermission() {
        String currentEmployeeCode = LoginInfo.getCurrEmployeeCode();
        if (StringUtils.isBlank(currentEmployeeCode)) {
            return DataPermission.ZY.getDatacode(); // 默认返回职员权限
        }
        return getUserDataPermission(currentEmployeeCode);
    }

    /**
     * 获取当前登录用户的部门代码
     * @return 部门代码
     */
    public static String getCurrentUserDeptCode() {
        String currentEmployeeCode = LoginInfo.getCurrEmployeeCode();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        if (StringUtils.isBlank(currentEmployeeCode) || StringUtils.isBlank(gsdm) || StringUtils.isBlank(kjnd)) {
            return null;
        }

        try {
            LambdaQueryWrapper<PubZyxx> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(PubZyxx::getEmployeeCode, currentEmployeeCode);
            queryWrapper.eq(PubZyxx::getGsdm, gsdm);
            queryWrapper.eq(PubZyxx::getKjnd, kjnd);

            PubZyxx pubZyxx = zyxxService.getOne(queryWrapper);
            if (pubZyxx != null) {
                return pubZyxx.getBmdm();
            }
        } catch (Exception e) {
            // 查询失败，返回null
        }

        return null;
    }

    /**
     * 检查用户是否有指定的数据权限
     * @param zydm 职员代码
     * @param requiredPermission 需要的权限
     * @return 是否有权限
     */
    public static boolean hasDataPermission(String zydm, DataPermission requiredPermission) {
        String userPermission = getUserDataPermission(zydm);
        return requiredPermission.getDatacode().equals(userPermission);
    }

    /**
     * 检查当前用户是否有指定的数据权限
     * @param requiredPermission 需要的权限
     * @return 是否有权限
     */
    public static boolean currentUserHasDataPermission(DataPermission requiredPermission) {
        String currentEmployeeCode = LoginInfo.getCurrEmployeeCode();
        if (StringUtils.isBlank(currentEmployeeCode)) {
            return false;
        }
        return hasDataPermission(currentEmployeeCode, requiredPermission);
    }
}

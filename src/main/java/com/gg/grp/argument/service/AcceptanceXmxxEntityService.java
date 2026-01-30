// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\service\AcceptanceXmxxEntityService.java
package com.gg.grp.argument.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.argument.dto.AcceptanceXmxxDTO;
import com.gg.grp.argument.model.AcceptanceXmxxEntity;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证项目信息服务类
 * @version: v1.0
 */
public interface AcceptanceXmxxEntityService extends IService<AcceptanceXmxxEntity> {
    /**
     * 保存列表
     *
     * @param acceptanceXmxxDTOList 项目信息列表
     * @param mlid 目录ID
     * @param djbh 单据编号
     * @return 保存后的列表
     */
    List<AcceptanceXmxxDTO> saveList(List<AcceptanceXmxxDTO> acceptanceXmxxDTOList, String mlid, String djbh);

    /**
     * 更新列表
     *
     * @param acceptanceXmxxDTOList 项目信息列表
     * @param mlid 目录ID
     * @param djbh 单据编号
     * @return 更新后的列表
     */
    List<AcceptanceXmxxDTO> updateList(List<AcceptanceXmxxDTO> acceptanceXmxxDTOList, String mlid, String djbh);

    /**
     * 根据单据编号查询列表
     *
     * @param djbh 单据编号
     * @return 查询结果
     */
    List<AcceptanceXmxxDTO> findByDjbh(String djbh);

    /**
     * 删除记录
     *
     * @param djbh 单据编号
     * @return 删除结果
     */
    boolean del(String djbh);
}

// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\service\AcceptanceMlEntityService.java
package com.gg.grp.argument.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.argument.dto.AcceptanceMlDTO;
import com.gg.grp.argument.model.AcceptanceMlEntity;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证管理目录表服务类
 * @version: v1.0
 */
public interface AcceptanceMlEntityService extends IService<AcceptanceMlEntity> {
    /**
     * 保存一条记录
     *
     * @param acceptanceMlDTO 论证信息
     * @param mlid 目录ID
     * @param djbh 单据编号
     * @param lzfs 论证方式
     * @return 保存后的记录
     */
    AcceptanceMlDTO saveOne(AcceptanceMlDTO acceptanceMlDTO, String mlid, String djbh, String lzfs);

    /**
     * 更新一条记录
     *
     * @param acceptanceMlDTO 论证信息
     * @param mlid 目录ID
     * @param djbh 单据编号
     * @return 更新后的记录
     */
    AcceptanceMlDTO updateOne(AcceptanceMlDTO acceptanceMlDTO, String mlid, String djbh);

    /**
     * 根据单据编号查询记录
     *
     * @param djbh 单据编号
     * @return 查询结果
     */
    AcceptanceMlDTO findByDjbh(String djbh);

    /**
     * 删除记录
     *
     * @param djbh 单据编号
     * @return 删除结果
     */
    boolean del(String djbh);

    /**
     * 获取最大目录ID
     *
     * @return 最大目录ID
     */
    String selectMaxMlid();

    /**
     * 获取最大单据编号
     *
     * @return 最大单据编号
     */
    String selectMaxDjbh();
}

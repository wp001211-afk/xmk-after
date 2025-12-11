package com.gg.grp.subscribe.service;

import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.model.SgglMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageInfo;

/**
* @author 123
* @description 针对表【SGGL_ML(申购目录表)】的数据库操作Service
* @createDate 2025-12-09 19:24:59
*/
public interface SgglMlEntityService extends IService<SgglMlEntity> {

    /**
     * 保存申购目录信息
     * @param sgglMlDTO 申购目录信息DTO
     * @return 保存后的申购目录信息DTO
     */
    SgglMlDTO saveOne(SgglMlDTO sgglMlDTO, String djbh);

    /**
     * 根据单据查询申购目录信息
     * @param djbh 单据编号
     * @return 申购目录信息DTO
     */
    SgglMlDTO findByDjbh(String djbh);

    /**
     * 根据单据查询申购目录信息
     * @param xmbh 单据编号
     * @return 申购目录信息DTO
     */
    SgglMlDTO findByXmbh(String xmbh);

    /**
     * 更新申购目录信息
     * @param sgglMlDTO 申购目录信息DTO
     * @param djbh 项目编号
     * @return 更新后的申购目录信息DTO
     */
    SgglMlDTO updateOne(SgglMlDTO sgglMlDTO, String djbh);

    /**
     * 根据单据编号删除申购目录信息
     * @param djbh 单据编号
     */
    void del(String djbh);

    /**
     * 查询获取最新单据编号
//     * @param gsdm 公司代码
//     * @param kjnd 会计年度
     * @return djbh 单据编号
     */
    String selectMaxDjbh();

    PageInfo<SgglMlVO> findSgList(SubscribeQryParam param);
}

package com.gg.grp.expert.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.model.ZjGrxxEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.expert.param.ZjParam;
import com.gg.grp.expert.vo.ZjGrxxVO;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
* @author 123
* @description 针对表【ZJ_GRXX(专家——个人基础信息表)】的数据库操作Service
* @createDate 2025-11-11 10:06:58
*/
public interface ZjGrxxEntityService extends IService<ZjGrxxEntity> {

    boolean save(ZjGrxxDTO zjGrxxDTO);

    boolean delete(String zjId);

    boolean update(ZjGrxxDTO zjGrxxDTO);
    ZjGrxxDTO selectByZjId(String zjId);
    PageInfo<ZjGrxxDTO> selectAll(ZjParam zjParam);


    Page<ZjGrxxDTO> selectAll1(ZjParam zjParam);

    /**
     * 根据专家归属条件随机抽取指定数量的专家（无重复）
     * @param zjParam 查询参数，包含专家归属列表和要抽取的数量
     * @return 抽取的专家列表
     */
    List<ZjGrxxDTO> randomSelectExperts(ZjParam zjParam);
}

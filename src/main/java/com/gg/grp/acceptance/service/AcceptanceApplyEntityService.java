package com.gg.grp.acceptance.service;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.model.AcceptanceApplyEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

/**
* @author 123
* @description 针对表【ACCEPTANCE_APPLY_ML(验收申请单目录表)】的数据库操作Service
* @createDate 2025-12-16 17:23:24
*/
public interface AcceptanceApplyEntityService extends IService<AcceptanceApplyEntity> {

    PageInfo<AcceptanceApplyVO> queryDyysApplyList(SubscribeQryParam dto);
    PageInfo<AcceptanceApplyVO> queryDysApplyList(SubscribeQryParam dto);

    AcceptanceApplyDTO saveOne(AcceptanceApplyDTO acceptanceApplyDTO, String djbh);

    AcceptanceApplyDTO updateOne(AcceptanceApplyDTO acceptanceApplyDTO, String djbh);

    AcceptanceApplyDTO findByDjbh( String djbh);

    String selectMaxDjbh();

    void del(String djbh);
}

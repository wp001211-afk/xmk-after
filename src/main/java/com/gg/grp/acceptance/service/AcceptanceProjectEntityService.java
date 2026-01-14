package com.gg.grp.acceptance.service;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.model.AcceptanceProjectEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.acceptance.vo.AcceptanceProjectVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

/**
* @author 123
* @description 针对表【ACCEPTANCE_PROJECT_ML(项目验收目录表)】的数据库操作Service
* @createDate 2025-12-16 17:23:24
*/
public interface AcceptanceProjectEntityService extends IService<AcceptanceProjectEntity> {

    AcceptanceProjectDTO saveOne(AcceptanceProjectDTO acceptanceProjectDTO, String djbh);

    AcceptanceProjectDTO updateOne(AcceptanceProjectDTO acceptanceProjectDTO, String djbh);

    AcceptanceProjectDTO findByDjbh( String djbh);

    String selectMaxDjbh();

    void del(String djbh);

    PageInfo<AcceptanceProjectVO> queryDxmysList(SubscribeQryParam dto);

    PageInfo<AcceptanceProjectVO> queryYysApplyList(SubscribeQryParam dto);
}

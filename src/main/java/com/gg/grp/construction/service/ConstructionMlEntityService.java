package com.gg.grp.construction.service;

import com.gg.grp.acceptance.vo.AcceptanceAdvanceApplyMlVO;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.construction.model.ConstructionMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.construction.vo.ConstructionMlVO;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
* @author 123
* @description 针对表【CONSTRUCTION_PROJECT_ML(项目建设目录表)】的数据库操作Service
* @createDate 2025-12-16 09:26:36
*/
public interface ConstructionMlEntityService extends IService<ConstructionMlEntity> {

    PageInfo<ConstructionMlVO> queryDjsList(SubscribeQryParam dto);

    ConstructionMlDTO saveOne(ConstructionMlDTO constructionMlDTO, String djbh);

    ConstructionMlDTO updateOne(ConstructionMlDTO constructionMlDTO, String djbh);

    ConstructionMlDTO findByDjbh( String djbh);

    void del(String djbh);

    String selectMaxDjbh();

    ConstructionMlDTO findByXmbh(String xmbh);

    ConstructionMlVO findBaseInfoByXmbh(String xmbh);

    PageInfo<AcceptanceAdvanceApplyMlVO> queryDjsHtList(SubscribeQryParam dto);

    List<String> findCgfabhByXmbh(String xmbh);
}

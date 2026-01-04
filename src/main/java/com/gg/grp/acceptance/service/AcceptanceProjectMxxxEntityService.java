package com.gg.grp.acceptance.service;

import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectMxxxDTO;
import com.gg.grp.acceptance.model.AcceptanceProjectMxxxEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【ACCEPTANCE_PROJECT_MXXX(项目验收明细表)】的数据库操作Service
* @createDate 2025-12-30 11:12:24
*/
public interface AcceptanceProjectMxxxEntityService extends IService<AcceptanceProjectMxxxEntity> {

    List<AcceptanceProjectMxxxDTO> saveList(List<AcceptanceProjectMxxxDTO> acceptanceProjectMxxxDTOS, String djbh);

    List<AcceptanceProjectMxxxDTO> updateList(List<AcceptanceProjectMxxxDTO> acceptanceProjectMxxxDTOS, String djbh);

    List<AcceptanceProjectMxxxDTO> findByDjbh( String djbh);

    void del(String djbh);
}

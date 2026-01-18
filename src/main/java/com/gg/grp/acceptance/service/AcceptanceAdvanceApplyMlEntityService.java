package com.gg.grp.acceptance.service;

import java.util.List;

import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyDTO;
import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

/**
 * @author: WangPeng
 * @createTime: 2026/01/17 16:34
 * @description:
 * @version: v1.0
 */
public interface AcceptanceAdvanceApplyMlEntityService extends IService<AcceptanceAdvanceApplyMlEntity>{


    int updateBatch(List<AcceptanceAdvanceApplyMlEntity> list);

    int updateBatchSelective(List<AcceptanceAdvanceApplyMlEntity> list);

    int batchInsert(List<AcceptanceAdvanceApplyMlEntity> list);

//    PageInfo<AcceptanceApplyVO> queryDysApplyList(SubscribeQryParam dto);

    AcceptanceAdvanceApplyDTO saveOne(AcceptanceAdvanceApplyDTO dto, String djbh);

    AcceptanceAdvanceApplyDTO updateOne(AcceptanceAdvanceApplyDTO dto, String djbh);

    AcceptanceAdvanceApplyDTO findByDjbh( String djbh);

    String selectMaxDjbh();

    void del(String djbh);

}

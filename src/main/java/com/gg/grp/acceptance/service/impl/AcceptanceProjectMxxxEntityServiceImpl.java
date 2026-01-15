package com.gg.grp.acceptance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.acceptance.dto.AcceptanceProjectMxxxDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceProjectMxxxEDMapStruct;
import com.gg.grp.acceptance.model.AcceptanceProjectMxxxEntity;
import com.gg.grp.acceptance.service.AcceptanceProjectMxxxEntityService;
import com.gg.grp.acceptance.mapper.AcceptanceProjectMxxxEntityMapper;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.mapStruct.LzglXmxxEDMapStruct;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【ACCEPTANCE_PROJECT_MXXX(项目验收明细表)】的数据库操作Service实现
* @createDate 2025-12-30 11:12:24
*/
@Service
public class AcceptanceProjectMxxxEntityServiceImpl extends ServiceImpl<AcceptanceProjectMxxxEntityMapper, AcceptanceProjectMxxxEntity>
    implements AcceptanceProjectMxxxEntityService{

    @Autowired
    private AcceptanceProjectMxxxEDMapStruct mxxxEDMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Override
    public List<AcceptanceProjectMxxxDTO> saveList(List<AcceptanceProjectMxxxDTO> acceptanceProjectMxxxDTOS, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<AcceptanceProjectMxxxDTO> dtos = acceptanceProjectMxxxDTOS.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setDjbh(djbh);
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<AcceptanceProjectMxxxEntity> entities = mxxxEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(AcceptanceProjectMxxxEntity entity : entities) {
                saveResult = saveResult && save(entity);
            }
            if(saveResult) {
                return findByDjbh(djbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new GlobalException(e);
        }
    }

    @Override
    public List<AcceptanceProjectMxxxDTO> updateList(List<AcceptanceProjectMxxxDTO> acceptanceProjectMxxxDTOS, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<AcceptanceProjectMxxxDTO>> map = acceptanceProjectMxxxDTOS.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<AcceptanceProjectMxxxDTO> updateMxxxDTOS = map.get(true);
            if (!updateMxxxDTOS.isEmpty()){
                mxxxEDMapStruct.toEntity(updateMxxxDTOS).forEach(item -> {
                    LambdaUpdateWrapper<AcceptanceProjectMxxxEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(AcceptanceProjectMxxxEntity::getId, item.getId())
                            .eq(AcceptanceProjectMxxxEntity::getKjnd, kjnd)
                            .eq(AcceptanceProjectMxxxEntity::getGsdm, gsdm)
                            .eq(AcceptanceProjectMxxxEntity::getDjbh, djbh)
                            .eq(AcceptanceProjectMxxxEntity::getDel, false)
                            .set(AcceptanceProjectMxxxEntity::getUpdatePeopleId, zydm)
                            .set(AcceptanceProjectMxxxEntity::getUpdatePeopleName, zymc);
                    update(item, ew);
                });
            }
            if (!map.get(false).isEmpty()){
                saveList(map.get(false), djbh);
            }
            return findByDjbh( djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    @Override
    public List<AcceptanceProjectMxxxDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<AcceptanceProjectMxxxEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        ew.eq(AcceptanceProjectMxxxEntity::getGsdm, gsdm)
//                .eq(AcceptanceProjectMxxxEntity::getKjnd, kjnd)
                .eq(AcceptanceProjectMxxxEntity::getDjbh, djbh)
                .eq(AcceptanceProjectMxxxEntity::getDel,false);
        return mxxxEDMapStruct.toDTO(list(ew));
    }

    @Override
    public void del(String djbh) {
        try {
            LambdaUpdateWrapper<AcceptanceProjectMxxxEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(AcceptanceProjectMxxxEntity::getGsdm, gsdm)
                    .eq(AcceptanceProjectMxxxEntity::getKjnd, kjnd)
                    .eq(AcceptanceProjectMxxxEntity::getDjbh, djbh)
                    .eq(AcceptanceProjectMxxxEntity::getDel, false)
                    .set(AcceptanceProjectMxxxEntity::getUpdatePeopleId, zydm)
                    .set(AcceptanceProjectMxxxEntity::getUpdatePeopleName, zymc)
                    .set(AcceptanceProjectMxxxEntity::getDelTime, LocalDateTime.now())
                    .set(AcceptanceProjectMxxxEntity::getDel, true)
                    .set(AcceptanceProjectMxxxEntity::getDelPeopleName, zymc)
                    .set(AcceptanceProjectMxxxEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }

}





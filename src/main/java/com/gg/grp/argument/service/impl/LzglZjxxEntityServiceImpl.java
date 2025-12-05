package com.gg.grp.argument.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.mapStruct.LzglZjxxDVMapStruct;
import com.gg.grp.argument.mapStruct.LzglZjxxEDMapStruct;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.argument.model.LzglZjxxEntity;
import com.gg.grp.argument.service.LzglZjxxEntityService;
import com.gg.grp.argument.mapper.LzglZjxxEntityMapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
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
* @description 针对表【LZGL_ZJXX(论证管理——专家信息)】的数据库操作Service实现
* @createDate 2025-11-28 10:25:28
*/
@Service
public class LzglZjxxEntityServiceImpl extends ServiceImpl<LzglZjxxEntityMapper, LzglZjxxEntity>
    implements LzglZjxxEntityService{
    @Autowired
    private LzglZjxxEDMapStruct lzglZjxxEDMapStruct;

    @Override
    public List<LzglZjxxDTO> findByDjbh( String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        LambdaQueryWrapper<LzglZjxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(LzglZjxxEntity::getGsdm, gsdm)
                .eq(LzglZjxxEntity::getKjnd, kjnd)
                .eq(LzglZjxxEntity::getDjbh, djbh)
                .eq(LzglZjxxEntity::isDel, false);
        return lzglZjxxEDMapStruct.toDTO(list(ew));
    }

    @Override
    public List<LzglZjxxDTO> saveList(List<LzglZjxxDTO> lzglZjxxDTOS, String mlid, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<LzglZjxxDTO> dtos = lzglZjxxDTOS.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setMlid(mlid);
                item.setDjbh(djbh);
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<LzglZjxxEntity> entities = lzglZjxxEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(LzglZjxxEntity entity : entities) {
                saveResult = saveResult && save(entity);
            }
            if(saveResult) {
                return findByDjbh( djbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }

    @Override
    public List<LzglZjxxDTO> updateList(List<LzglZjxxDTO> lzglZjxxDTOS, String mlid, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<LzglZjxxDTO>> map = lzglZjxxDTOS.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<LzglZjxxDTO> updatePmsFundsSourceDTOS = map.get(true);
            if (!updatePmsFundsSourceDTOS.isEmpty()){
                lzglZjxxEDMapStruct.toEntity(updatePmsFundsSourceDTOS).forEach(item -> {
                    LambdaUpdateWrapper<LzglZjxxEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(LzglZjxxEntity::getId, item.getId())
                            .eq(LzglZjxxEntity::getKjnd, kjnd)
                            .eq(LzglZjxxEntity::getGsdm, gsdm)
                            .eq(LzglZjxxEntity::getMlid, mlid)
                            .eq(LzglZjxxEntity::getDjbh, djbh)
                            .eq(LzglZjxxEntity::isDel, false)
                            .set(LzglZjxxEntity::getUpdatePeopleId, zydm)
                            .set(LzglZjxxEntity::getUpdatePeopleName, zymc);
                    update(item, ew);
                });
            }
            if (!map.get(false).isEmpty()){
                saveList(map.get(false), mlid, djbh);
            }
            return findByDjbh( djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    @Override
    public void del( String xmbh) {

        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            LambdaUpdateWrapper<LzglZjxxEntity> ew = new LambdaUpdateWrapper<>();
            ew.eq(LzglZjxxEntity::getGsdm, gsdm)
                    .eq(LzglZjxxEntity::getKjnd, kjnd)
                    .eq(LzglZjxxEntity::getDjbh, xmbh)
                    .eq(LzglZjxxEntity::isDel, false)
                    .set(LzglZjxxEntity::getUpdatePeopleId, zydm)
                    .set(LzglZjxxEntity::getUpdatePeopleName, zymc)
                    .set(LzglZjxxEntity::getDelTime, LocalDateTime.now())
                    .set(LzglZjxxEntity::isDel, true)
                    .set(LzglZjxxEntity::getDelPeopleName, zymc)
                    .set(LzglZjxxEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }
}





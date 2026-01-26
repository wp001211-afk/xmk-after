package com.gg.grp.expert.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.mapStruct.ZjGrxxDVMapStruct;
import com.gg.grp.expert.mapStruct.ZjGrxxEDMaoStruct;
import com.gg.grp.expert.model.ZjGrxxEntity;
import com.gg.grp.expert.param.ZjParam;
import com.gg.grp.expert.service.ZjGrxxEntityService;
import com.gg.grp.expert.mapper.ZjGrxxEntityMapper;
import com.gg.grp.expert.vo.ZjGrxxVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

/**
* @author 123
* @description 针对表【ZJ_GRXX(专家——个人基础信息表)】的数据库操作Service实现
* @createDate 2025-11-11 10:06:58
*/
@Service
public class ZjGrxxEntityServiceImpl extends ServiceImpl<ZjGrxxEntityMapper, ZjGrxxEntity>
    implements ZjGrxxEntityService{

    @Autowired
    private ZjGrxxEDMaoStruct zjGrxxEDMaoStruct;
    @Autowired
    private ZjGrxxDVMapStruct zjGrxxDVMapStruct;

    @Override
    public boolean save(ZjGrxxDTO zjGrxxDTO) {
        // 获取当前登录信息
        String currentKjnd = LoginInfo.getCurrAccountantYear();
        String currentGsdm = LoginInfo.getCurrCorpCode();
        String zyxm = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName());
        if (currentKjnd == null || currentGsdm == null) {
            throw new GlobalException("无法获取当前会计年度或公司代码");
        }
        zjGrxxDTO.setGsdm(currentGsdm);
        zjGrxxDTO.setKjnd(currentKjnd);
        zjGrxxDTO.setCreatorPersonal(zyxm);
        ZjGrxxEntity zjGrxxEntity = zjGrxxEDMaoStruct.toEntity(zjGrxxDTO);
        zjGrxxEntity.setZjgs(zjGrxxDTO.getZjgs().toString());
        return save(zjGrxxEntity);
    }
;
    @Override
    public boolean delete(String zjId) {
        String zyxm = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName());
        LambdaUpdateWrapper<ZjGrxxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ZjGrxxEntity::getId, zjId)
                .eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(ZjGrxxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ZjGrxxEntity::getDel, "0")
                .set(ZjGrxxEntity::getUpdatePersonal,zyxm)
                .set(ZjGrxxEntity::getUpdateTime, LocalDateTime.now())
                .set(ZjGrxxEntity::getDelTime, LocalDateTime.now())
                .set(ZjGrxxEntity::getDel,"1");
        return  remove(ew);
    }

    @Override
    public boolean update(ZjGrxxDTO zjGrxxDTO) {
        String zyxm = StringTool.getMergeString(LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName());
        LambdaQueryWrapper<ZjGrxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ZjGrxxEntity::getId, zjGrxxDTO.getId())
                .eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ZjGrxxEntity::getDel, "0");
//                .eq(ZjGrxxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        zjGrxxDTO.setUpdatePersonal(zyxm);
        ZjGrxxEntity zjGrxxEntity = zjGrxxEDMaoStruct.toEntity(zjGrxxDTO);
        return update(zjGrxxEntity,ew);
    }

    @Override
    public ZjGrxxDTO selectByZjId(String zjId) {
        LambdaQueryWrapper<ZjGrxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ZjGrxxEntity::getId, zjId)
                .eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ZjGrxxEntity::getDel, "0");
//                .eq(ZjGrxxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return zjGrxxEDMaoStruct.toDTO(getOne(ew));
    }

    @Override
    @SuppressWarnings("unchecked")
    public PageInfo<ZjGrxxDTO> selectAll(ZjParam zjParam) {
        LambdaQueryWrapper<ZjGrxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ZjGrxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(ZjGrxxEntity::getKjnd, zjParam.getKjnd())
                .eq(ZjGrxxEntity::getDel, "0")
                .like(ZjGrxxEntity::getZjName, zjParam.getZjxm());
        PageHelper.startPage(zjParam.getPageNum(), zjParam.getPageSize());
        List<ZjGrxxEntity> list = list(ew);
        PageInfo pageInfo = new PageInfo(list);

        List<ZjGrxxDTO> zjGrxxDTOList = zjGrxxEDMaoStruct.toDTO(list);
         pageInfo.setList(zjGrxxDTOList);
         return pageInfo;
    }

    @Override
    public Page<ZjGrxxDTO> selectAll1(ZjParam zjParam) {
        return null;
    }
}





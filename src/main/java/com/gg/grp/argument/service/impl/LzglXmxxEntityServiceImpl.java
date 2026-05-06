package com.gg.grp.argument.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.mapStruct.LzglXmxxEDMapStruct;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.argument.mapper.LzglXmxxEntityMapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【LZGL_XMXX(论证管理——项目信息)】的数据库操作Service实现
* @createDate 2025-11-28 10:25:28
*/
@Service
public class LzglXmxxEntityServiceImpl extends ServiceImpl<LzglXmxxEntityMapper, LzglXmxxEntity>
    implements LzglXmxxEntityService{

    private LzglXmxxEDMapStruct lzglXmxxEDMapStruct;
    private AttachmentService attachmentService;
    @Lazy
    private PmsXmxxEntityService  pmsXmxxEntityService;

    public LzglXmxxEntityServiceImpl(LzglXmxxEDMapStruct lzglXmxxEDMapStruct,
                                     AttachmentService  attachmentService,
                                     PmsXmxxEntityService pmsXmxxEntityService ) {
        this.lzglXmxxEDMapStruct = lzglXmxxEDMapStruct;
        this.attachmentService = attachmentService;
        this.pmsXmxxEntityService = pmsXmxxEntityService;
    }


    @Override
    public List<LzglXmxxDTO> saveList(List<LzglXmxxDTO> lzglXmxxDTOS, String mlid, String djbh,Integer djlx) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<LzglXmxxDTO> dtos = lzglXmxxDTOS.stream().peek(item -> {
                PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(item.getXmbh());
                if (djlx == 201){
                    if (item.getJslz().contains("技术论证")){
                        xmxxDTO.setSfjslz(true);
                    }
                    if (item.getJslz().contains("可行性论证")){
                        xmxxDTO.setSfkxxlz(true);
                    }
                }else if (djlx == 203){
                    LzglXmxxDTO lzglXmxxDTO = findByXmbh(item.getXmbh());
                    if (lzglXmxxDTO != null){
                        item.setLzfs(lzglXmxxDTO.getLzfs());
                    }
                    xmxxDTO.setIsPrincipalOfficeMeeting(true);
                }else if (djlx == 204){
                    LzglXmxxDTO lzglXmxxDTO = findByXmbh(item.getXmbh());
                    if (lzglXmxxDTO != null){
                        item.setLzfs(lzglXmxxDTO.getLzfs());
                    }
                    xmxxDTO.setIsPartyCommitOfficeMeeting(true);
                }
                pmsXmxxEntityService.updateOne(xmxxDTO,item.getXmbh());
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setMlid(mlid);
                item.setDjbh(djbh);
                item.setXh(xh.getAndIncrement());
                item.setDjlx(djlx);
            }).collect(Collectors.toList());
            List<LzglXmxxEntity> entities = lzglXmxxEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(LzglXmxxEntity entity : entities) {
                saveResult = saveResult && save(entity);
            }
            if(saveResult) {
                return findByDjbh(djbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }

    @Override
    public List<LzglXmxxDTO> updateList(List<LzglXmxxDTO> lzglXmxxDTOS, String mlid, String djbh,Integer djlx) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<LzglXmxxDTO>> map = lzglXmxxDTOS.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<LzglXmxxDTO> updatePmsFundsSourceDTOS = map.get(true);
            if (!updatePmsFundsSourceDTOS.isEmpty()){
                lzglXmxxEDMapStruct.toEntity(updatePmsFundsSourceDTOS).forEach(item -> {
                    LambdaUpdateWrapper<LzglXmxxEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(LzglXmxxEntity::getId, item.getId())
                            .eq(LzglXmxxEntity::getGsdm, gsdm)
                            .eq(LzglXmxxEntity::getMlid, mlid)
                            .eq(LzglXmxxEntity::getDjbh, djbh)
                            .eq(LzglXmxxEntity::isDel, false)
                            .set(LzglXmxxEntity::getUpdatePeopleId, zydm)
                            .set(LzglXmxxEntity::getUpdatePeopleName, zymc);
                    update(item, ew);
                    if (djlx == 201){
                        if ("1".equals(item.getIsJxlz())){
                            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(item.getXmbh());
                            if (item.getJslz().contains("技术论证")){
                                xmxxDTO.setSfjslz(false);
                            }
                            if (item.getJslz().contains("可行性论证")){
                                xmxxDTO.setSfkxxlz(false);
                            }
                            pmsXmxxEntityService.updateOne(xmxxDTO,item.getXmbh());
                        }
                    }
                });
            }
            if (!map.get(false).isEmpty()){
                saveList(map.get(false), mlid, djbh,djlx);
            }
            return findByDjbh( djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    @Override
    public List<LzglXmxxDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<LzglXmxxEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        ew.eq(LzglXmxxEntity::getGsdm, gsdm)
                .eq(LzglXmxxEntity::getDjbh, djbh)
                .eq(LzglXmxxEntity::getIsJxlz,"0")
                .eq(LzglXmxxEntity::isDel,false);
        List<LzglXmxxDTO> dto = lzglXmxxEDMapStruct.toDTO(list(ew));
        dto.forEach(item -> {
            if(item.getDjlx().equals(BillnoType.LZD.getCode())){
                PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(item.getXmbh());
                item.setZxlxdm(xmxxDTO.getZxlxdm());
                item.setZxlxmc(xmxxDTO.getZxlxmc());
                item.setXmjj(xmxxDTO.getXmjj());
                item.setJscybmmc(xmxxDTO.getJscybmmc());
            }
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报","专家意见");
            item.setFiles(attachmentVOS);
            List<AttachmentVO> ybghFiles = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报", "院办公会");
            item.setXbghFiles(ybghFiles);
            List<AttachmentVO> dwhFiles = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报", "党委会");
            item.setDwhFiles(dwhFiles);
        });
        return dto;
    }

    @Override
    public void del( String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();

            LambdaQueryWrapper<LzglXmxxEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(LzglXmxxEntity::getGsdm, gsdm)
                    .eq(LzglXmxxEntity::getDjbh, djbh)
                    .eq(LzglXmxxEntity::isDel, false);
            List<LzglXmxxEntity> list = list(wrapper);
            list.forEach(item ->{
                Integer djlx = item.getDjlx();
                PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(item.getXmbh());
                if (djlx == 201){
                    if (item.getJslz().contains("技术论证")){
                        xmxxDTO.setSfjslz(false);
                    }
                    if (item.getJslz().contains("可行性论证")){
                        xmxxDTO.setSfkxxlz(false);
                    }
                }else if (djlx == 203){
                    xmxxDTO.setIsPrincipalOfficeMeeting(false);
                }else if (djlx == 204){
                    xmxxDTO.setIsPartyCommitOfficeMeeting(false);
                }
                pmsXmxxEntityService.updateOne(xmxxDTO,item.getXmbh());
            });
            LambdaUpdateWrapper<LzglXmxxEntity> ew = new LambdaUpdateWrapper<>();
            ew.eq(LzglXmxxEntity::getGsdm, gsdm)
                    .eq(LzglXmxxEntity::getDjbh, djbh)
                    .eq(LzglXmxxEntity::isDel, false)
                    .set(LzglXmxxEntity::getUpdatePeopleId, zydm)
                    .set(LzglXmxxEntity::getUpdatePeopleName, zymc)
                    .set(LzglXmxxEntity::getDelTime, LocalDateTime.now())
                    .set(LzglXmxxEntity::isDel, true)
                    .set(LzglXmxxEntity::getDelPeopleName, zymc)
                    .set(LzglXmxxEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }

    /**
     * 根据项目编号查询立项信息
     * <p>
     * 查询条件：当前公司代码、单据类型为LZD（论证单）、未删除的记录，
     * 按单据编号降序排列，返回第一条记录。
     * </p>
     *
     * @param xmbh 项目编号
     * @return 立项信息DTO，如果未找到记录则可能抛出异常
     */
    @Override
    public LzglXmxxDTO findByXmbh(String xmbh) {
        LambdaQueryWrapper<LzglXmxxEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        ew.eq(LzglXmxxEntity::getGsdm, gsdm)
//                .eq(LzglXmxxEntity::getKjnd, kjnd)
                .eq(LzglXmxxEntity::getXmbh, xmbh)
                .eq(LzglXmxxEntity::getDjlx, BillnoType.LZD.getCode())
                .eq(LzglXmxxEntity::isDel,false)
                .orderByDesc(LzglXmxxEntity::getDjbh);
       return lzglXmxxEDMapStruct.toDTO(list(ew).get(0));
    }

    @Override
    public LzglXmxxDTO findByXmbh(String xmbh, Integer djlx) {
        LambdaQueryWrapper<LzglXmxxEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        ew.eq(LzglXmxxEntity::getGsdm, gsdm)
                .eq(LzglXmxxEntity::getXmbh, xmbh)
                .eq(LzglXmxxEntity::getDjlx, djlx)
                .eq(LzglXmxxEntity::isDel,false)
                .orderByDesc(LzglXmxxEntity::getDjbh);
        return lzglXmxxEDMapStruct.toDTO(list(ew).get(0));
    }


    @Override
    public LzglXmxxDTO findByXmbh(String djbh, String xmbh) {
        LambdaQueryWrapper<LzglXmxxEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        ew.eq(LzglXmxxEntity::getGsdm, gsdm)
                .eq(LzglXmxxEntity::getXmbh, xmbh)
                .eq(LzglXmxxEntity::getDjbh, djbh)
                .eq(LzglXmxxEntity::getDjlx, BillnoType.LZD.getCode())
                .eq(LzglXmxxEntity::isDel,false)
                .orderByDesc(LzglXmxxEntity::getDjbh);
        LzglXmxxDTO dto = lzglXmxxEDMapStruct.toDTO(list(ew).get(0));
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(xmbh);
        if (xmxxDTO != null){
            dto.setZxlxdm(xmxxDTO.getZxlxdm());
            dto.setZxlxmc(xmxxDTO.getZxlxmc());
            dto.setXmjj(xmxxDTO.getXmjj());
            dto.setJscybmmc(xmxxDTO.getJscybmmc());
        }

        return dto;
    }
}





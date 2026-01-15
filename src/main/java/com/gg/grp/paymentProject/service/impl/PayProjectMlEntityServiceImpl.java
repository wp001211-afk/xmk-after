package com.gg.grp.paymentProject.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.paymentProject.dto.PayProjectMlDTO;
import com.gg.grp.paymentProject.mapStruct.PayProjectMlEDMapStruct;
import com.gg.grp.paymentProject.model.PayProjectMlEntity;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.paymentProject.service.PayProjectMlEntityService;
import com.gg.grp.paymentProject.mapper.PayProjectMlEntityMapper;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
* @author 123
* @description 针对表【PAY_PROJECT_ML(项目支付申请单)】的数据库操作Service实现
* @createDate 2025-12-18 11:16:38
*/
@Service("payProjectMlEntityServiceImpl")
public class PayProjectMlEntityServiceImpl extends ServiceImpl<PayProjectMlEntityMapper, PayProjectMlEntity>
    implements PayProjectMlEntityService{

    @Autowired
    private PayProjectMlEDMapStruct payProjectMlEDMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Override
    public PageInfo<PayProjectMlVO> queryNeedPayList(PayParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<PayProjectMlVO> list = baseMapper.queryNeedPayList(param,LoginInfo.getCurrCorpCode(),LoginInfo.getCurrAccountantYear());
        list.forEach(item -> {
            if ("1".equals(item.getIsBeian())){
                item.setIsBeian("是");
            }
            if ("0".equals(item.getIsBeian())){
                item.setIsBeian("否");
            }
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.CPB.getModCode(), item.getHtbh(), "签订项目","合同附件");
            JSONArray jsonArray = new JSONArray();
            attachmentVOS.forEach(attachmentVO -> {
                JSONObject json1 = new JSONObject();
                json1.put("label",attachmentVO.getName());
                json1.put("value",attachmentVO.getDownloadUrl());
                jsonArray.add(json1);
            });
            item.setFileDownloadList(jsonArray);
            item.setHtjeJedx(AmountToChineseUtil.convert(item.getHtje()));
            item.setCgMoneyJedx(AmountToChineseUtil.convert(item.getCgMoney()));
            item.setHtyfkjeJedx(AmountToChineseUtil.convert(item.getHtyfkje()));
            item.setXfkzjeJedx(AmountToChineseUtil.convert(item.getXfkzje()));
            item.setBczfjeJedx(AmountToChineseUtil.convert(item.getBczfje()));
            item.setYfkzjeJedx(AmountToChineseUtil.convert(item.getYfkzje()));
        });
        return new PageInfo<>(list);
    }

    @Override
    public PayProjectMlDTO saveOne(PayProjectMlDTO payProjectMlDTO, String djbh) {
        try {
            // 设置创建相关信息
            payProjectMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            payProjectMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            payProjectMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            payProjectMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            payProjectMlDTO.setCreateTime(LocalDateTime.now());
            payProjectMlDTO.setDjbh(djbh);
            payProjectMlDTO.setTbnd(LoginInfo.getCurrAccountantYear());
            payProjectMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            payProjectMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            payProjectMlDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            payProjectMlDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            payProjectMlDTO.setHtjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtje()));
            payProjectMlDTO.setCgMoneyJedx(AmountToChineseUtil.convert(payProjectMlDTO.getCgMoney()));
            payProjectMlDTO.setHtyfkjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtyfkje()));
            payProjectMlDTO.setXfkzjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getXfkzje()));
            payProjectMlDTO.setBczfjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getBczfje()));
            payProjectMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            payProjectMlDTO.setFlowCode(DocumentStatus.PPB.getFlowCode());
            payProjectMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            payProjectMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            PayProjectMlEntity  entity = payProjectMlEDMapStruct.toEntity(payProjectMlDTO);
            entity.setId(null);
            boolean saved = save(entity);
//            UpdateAttachmentRelUtils.updateRel(BillnoType.AAB, djbh);
            if (saved) {
                return findByDjbh( djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public PayProjectMlDTO updateOne(PayProjectMlDTO payProjectMlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        payProjectMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        payProjectMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        payProjectMlDTO.setUpdateTime(LocalDateTime.now());
        payProjectMlDTO.setHtjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtje()));
        payProjectMlDTO.setCgMoneyJedx(AmountToChineseUtil.convert(payProjectMlDTO.getCgMoney()));
        payProjectMlDTO.setHtyfkjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtyfkje()));
        payProjectMlDTO.setXfkzjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getXfkzje()));
        payProjectMlDTO.setBczfjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getBczfje()));
        PayProjectMlEntity entity = payProjectMlEDMapStruct.toEntity(payProjectMlDTO);

        LambdaUpdateWrapper<PayProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PayProjectMlEntity::getDjbh, djbh)
                .eq(PayProjectMlEntity::getGsdm, gsdm)
                .eq(PayProjectMlEntity::getDel, false)
                .eq(PayProjectMlEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
//        UpdateAttachmentRelUtils.updateRel(BillnoType.AAB, djbh);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public PayProjectMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<PayProjectMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PayProjectMlEntity::getDjbh, djbh)
                .eq(PayProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PayProjectMlEntity::getDel, false)
                .eq(PayProjectMlEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return payProjectMlEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("PPB");
        LambdaQueryWrapper<PayProjectMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(PayProjectMlEntity::getGsdm, gsdm)
                .eq(PayProjectMlEntity::getKjnd, kjnd)
                .likeRight(PayProjectMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(PayProjectMlEntity::getDjbh);

        List<PayProjectMlEntity> list = list(ew);
        if(!list.isEmpty()){
            PayProjectMlEntity entity = list.get(0);
            maxBillCode = Integer.parseInt(entity.getDjbh().substring(entity.getDjbh().length()-3, entity.getDjbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 3){
                break;
            }else{
                billCode = "0"+billCode;
            }
        }
        return bef.append(billCode).toString();
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<PayProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PayProjectMlEntity::getDjbh, djbh)
                .eq(PayProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PayProjectMlEntity::getDel, false)
                .eq(PayProjectMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PayProjectMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PayProjectMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(PayProjectMlEntity::getUpdateTime, LocalDateTime.now())
                .set(PayProjectMlEntity::getDel, true)
                .set(PayProjectMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PayProjectMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PayProjectMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }
}





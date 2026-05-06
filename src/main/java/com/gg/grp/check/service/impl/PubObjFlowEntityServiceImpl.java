package com.gg.grp.check.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.check.mapper.PubObjFlowEntityMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.service.PubObjFlowEntityService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * 对象流程Service实现类
 * @author rmx
 */
@Service
public class PubObjFlowEntityServiceImpl extends ServiceImpl<PubObjFlowEntityMapper, PubObjFlowEntity> implements PubObjFlowEntityService {
    @Autowired
    private PubObjFlowEntityMapper baseMapper;

    /**
     * 校验当前审核节点是否包含登录人 查看是否有权限审核
     */
    @Override
    public boolean whetherHaveAuthorityToReview(String code, String employeeCode,String flowCode,String auditFlag) throws RuntimeException{
    LambdaQueryWrapper<PubObjFlowEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjh, code)
                .eq(PubObjFlowEntity::getIsaudit, "0")
                .eq(PubObjFlowEntity::getAuditFlag, auditFlag)
                .orderByAsc(PubObjFlowEntity::getAuditFlag);
        PubObjFlowEntity flowModel = getOne(wrapper);

        if (flowModel != null) {
            if (flowModel.getShr1().contains(employeeCode) || flowModel.getNodeName().contains("知会")) {
                return true;
            }
        }
        return false;
    }
    @Override
    public List<PubObjFlowEntity> selectByBillno(String billno) {
        LambdaQueryWrapper<PubObjFlowEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getDjh, billno);
        return list(wrapper);
    }

    @Override
    public PubObjFlowEntity selectNowNodeByDjh(String modCode, String djlx, String djh) {
        return baseMapper.selectNowNodeByDjh(modCode, djlx, djh);
    }

    @Override
    public PubObjFlowEntity selectNowNodeByCon(String flowCode, String djlx, String djh, Integer node) {
        LambdaQueryWrapper<PubObjFlowEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjlx, djlx)
                .eq(PubObjFlowEntity::getDjh, djh)
                .eq(PubObjFlowEntity::getAuditFlag, node);
        return getOne(wrapper);
    }
    @Override
    public PubObjFlowEntity selectNextNodeByCon(String flowCode, String djlx, String djh, Integer node) {
        LambdaQueryWrapper<PubObjFlowEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjlx, djlx)
                .eq(PubObjFlowEntity::getDjh, djh)
                .eq(PubObjFlowEntity::getAuditAftFlag, node);
        return getOne(wrapper);
    }

    @Override
    public PubObjFlowEntity selectByNodeName(String flowCode, String djlx, String djh, String nodeName) {
        LambdaQueryWrapper<PubObjFlowEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjlx, djlx)
                .eq(PubObjFlowEntity::getDjh, djh)
                .eq(PubObjFlowEntity::getNodeName, nodeName);
        return getOne(wrapper);
    }

    @Override
    public void updateByCon(PubObjFlowEntity model, String flowCode, String djlx, String djh, Integer node) {
        LambdaQueryWrapper<PubObjFlowEntity> updateWrapper = new LambdaQueryWrapper<>();
        updateWrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjlx, djlx)
                .eq(PubObjFlowEntity::getDjh, djh)
                .eq(PubObjFlowEntity::getAuditFlag, node);
        update(model, updateWrapper);
    }
    @Override
    public void updateNextNodeByCon(PubObjFlowEntity model, String flowCode, String djlx, String djh, Integer node) {
        LambdaQueryWrapper<PubObjFlowEntity> updateWrapper = new LambdaQueryWrapper<>();
        updateWrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjlx, djlx)
                .eq(PubObjFlowEntity::getDjh, djh)
                .eq(PubObjFlowEntity::getAuditAftFlag, node);
        update(model, updateWrapper);
    }

    @Override
    public void updateByNodeName(PubObjFlowEntity model, String flowCode, String djlx, String djh, String nodeName) {
        LambdaQueryWrapper<PubObjFlowEntity> updateWrapper = new LambdaQueryWrapper<>();
        updateWrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjlx, djlx)
                .eq(PubObjFlowEntity::getDjh, djh)
                .eq(PubObjFlowEntity::getNodeName, nodeName);
        update(model, updateWrapper);
    }

    @Override
    public void countersignCorrect(PubObjFlowEntity flowNode) {

        if (null != flowNode.getCountersignFlag() && flowNode.getCountersignFlag()) {
            if (StringUtils.isNotEmpty(flowNode.getSpecificCheckPerson())){
                flowNode.setSpecificCheckPerson(flowNode.getSpecificCheckPerson()
                        + "," + LoginInfo.getCurrEmployeeName());
            }else {
                flowNode.setSpecificCheckPerson(LoginInfo.getCurrEmployeeName());
            }
            List<String> checkedPerson = Arrays.asList(flowNode.getSpecificCheckPerson()
                    .replaceAll("[\"|\\]|\\[]","")
                    .split(","));
            if (Arrays.stream(flowNode.getShrmc()
                            .replaceAll("[\"|\\]|\\[]","")
                            .split(","))
                    .allMatch(checkedPerson::contains)){
                flowNode.setIsaudit("1");
            } else {
                flowNode.setIsaudit("0");
            }
        }else {
            flowNode.setIsaudit("1");
            flowNode.setSpecificCheckPerson(LoginInfo.getCurrEmployeeName());
        }
    }
    @Override
    public int deleteByBillno(String billno) {
        return baseMapper.deleteByBillno(billno);
    }
    
    @Override
    public int insert(PubObjFlowEntity pubObjFlow) {
        return baseMapper.insert(pubObjFlow);
    }


    @Override
    public Integer deleteByCon(String modCode, Integer billType, String mlid) {
        LambdaQueryWrapper<PubObjFlowEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getModcode, modCode)
                .eq(PubObjFlowEntity::getDjlx, billType)
                .eq(PubObjFlowEntity::getDjh, mlid);
        return remove(ew) ? 1 : 0;
    }
    @Override
    public List<PubObjFlowEntity> selectByCon(String billType, String mlid) {
        LambdaQueryWrapper<PubObjFlowEntity> pofEw1 = new LambdaQueryWrapper<>();
        pofEw1.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getDjlx, billType)
                .eq(PubObjFlowEntity::getDjh, mlid)
                .orderByAsc(PubObjFlowEntity::getAuditFlag);
        return list(pofEw1);
    }
    @Override
    public void updateIsAuditAndSpecificCheckPerson(String flowCode, String djlx, String djh, Integer node,
                                                    String isAudit, String auditName) {
        LambdaUpdateWrapper<PubObjFlowEntity> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getFlowcode, flowCode)
                .eq(PubObjFlowEntity::getDjlx, djlx)
                .eq(PubObjFlowEntity::getDjh, djh)
                .eq(PubObjFlowEntity::getAuditFlag, node)
                .set(PubObjFlowEntity::getIsaudit, isAudit)
                .set(PubObjFlowEntity::getSpecificCheckPerson, auditName);
        update(null, updateWrapper);
    }

    @Override
    public List<PubObjFlowEntity> selectBatchByDjh(Set<String> moduleBhS) {
        return baseMapper.selectBatchByDjh(moduleBhS);
    }
} 
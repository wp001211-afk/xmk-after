// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\service\impl\AcceptanceMlEntityServiceImpl.java
package com.gg.grp.argument.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.AcceptanceXmxxDTO;
import com.gg.grp.argument.dto.AcceptanceZjxxDTO;
import com.gg.grp.argument.mapStruct.AcceptanceMlDVMapStruct;
import com.gg.grp.argument.mapStruct.AcceptanceMlEDMapStruct;
import com.gg.grp.argument.mapStruct.AcceptanceXmxxDVMapStruct;
import com.gg.grp.argument.mapStruct.AcceptanceZjxxDVMapStruct;
import com.gg.grp.argument.mapper.AcceptanceMlEntityMapper;
import com.gg.grp.argument.dto.AcceptanceMlDTO;
import com.gg.grp.argument.model.AcceptanceMlEntity;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.argument.param.AcceptanceBillParam;
import com.gg.grp.argument.service.AcceptanceMlEntityService;
import com.gg.grp.argument.service.AcceptanceXmxxEntityService;
import com.gg.grp.argument.service.AcceptanceZjxxEntityService;
import com.gg.grp.argument.vo.AcceptanceMlVO;
import com.gg.grp.argument.vo.AcceptanceXmxxVO;
import com.gg.grp.argument.vo.AcceptanceZjxxVO;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.event.model.BillOneToManyEvent;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.service.ProjectChangeEntityService;
import com.gg.grp.project.service.ProjectFileChangeEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证管理目录表服务实现类
 * @version: v1.0
 */
@Service()
@Transactional
public class AcceptanceMlEntityServiceImpl extends ServiceImpl<AcceptanceMlEntityMapper, AcceptanceMlEntity>
        implements AcceptanceMlEntityService, ProjectUpdateAudit, ProjectLifeService {

    @Autowired
    private AcceptanceMlEDMapStruct acceptanceMlEDMapStruct;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private PubObjFlowEntityService pubObjFlowEntityService;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private ProjectFileChangeEntityService projectFileChangeEntityService;
    @Autowired
    private ProjectChangeEntityService projectChangeEntityService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private AcceptanceXmxxEntityService acceptanceXmxxEntityService;
    @Autowired
    private AcceptanceZjxxEntityService acceptanceZjxxEntityService;
    @Autowired
    private AcceptanceMlDVMapStruct acceptanceMlDVMapStruct;
    @Autowired
    private AcceptanceXmxxDVMapStruct acceptanceXmxxDVMapStruct;
    @Autowired
    private AcceptanceZjxxDVMapStruct acceptanceZjxxDVMapStruct;

    @Override
    public AcceptanceMlDTO saveOne(AcceptanceMlDTO acceptanceMlDTO, String mlid, String djbh, String lzfs) {
        AcceptanceMlEntity entity = acceptanceMlEDMapStruct.toEntity(acceptanceMlDTO);
        entity.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
        entity.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
        entity.setCreateTime(LocalDateTime.now());
        entity.setMlid(mlid);
        entity.setDjbh(djbh);
        entity.setTbnd(LoginInfo.getCurrAccountantYear());
        entity.setTbrdm(LoginInfo.getCurrEmployeeCode());
        entity.setTbrmc(LoginInfo.getCurrEmployeeName());
        entity.setTbbmdm(LoginInfo.getCurrDeptCode());
        entity.setTbbmmc(LoginInfo.getCurrDeptName());
        entity.setFlowCode(DocumentStatus.YSLZD.getFlowCode());
        entity.setShzt(BillCheckStatusEnum.SAVE.getStatus());
        entity.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
        entity.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
//        entity.setYslzfs(lzfs);
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        entity.setKjnd(LoginInfo.getCurrAccountantYear());
        this.save(entity);
        return acceptanceMlEDMapStruct.toDTO(entity);
    }

    @Override
    public AcceptanceMlDTO updateOne(AcceptanceMlDTO acceptanceMlDTO, String mlid, String djbh) {
        AcceptanceMlEntity entity = acceptanceMlEDMapStruct.toEntity(acceptanceMlDTO);
        entity.setMlid(mlid);
        entity.setDjbh(djbh);
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        entity.setKjnd(LoginInfo.getCurrAccountantYear());
        this.updateById(entity);
        return acceptanceMlEDMapStruct.toDTO(entity);
    }

    @Override
    public AcceptanceMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AcceptanceMlEntity::getDjbh, djbh);
        AcceptanceMlEntity entity = this.getOne(wrapper);
        return acceptanceMlEDMapStruct.toDTO(entity);
    }

    @Override
    public boolean del(String djbh) {
        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AcceptanceMlEntity::getDjbh, djbh);
        return this.remove(wrapper);
    }

    public String selectMaxMlid(String gsdm, String kjnd) {
        return this.baseMapper.selectMaxMlid(gsdm, kjnd);
    }

    public String selectMaxDjbh(String gsdm, String kjnd) {
        return this.baseMapper.selectMaxDjbh(gsdm, kjnd);
    }

    public String selectMaxMlid() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,6);
        StringBuilder bef = new StringBuilder(busiDate);
        LambdaQueryWrapper<AcceptanceMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(AcceptanceMlEntity::getGsdm, gsdm)
                .eq(AcceptanceMlEntity::getKjnd, kjnd)
                .likeRight(AcceptanceMlEntity::getMlid, bef)
                .orderByDesc(AcceptanceMlEntity::getMlid);

        List<AcceptanceMlEntity> list = list(ew);
        if(!list.isEmpty()){
            AcceptanceMlEntity acceptanceMlEntity = list.get(0);
            maxBillCode = Integer.parseInt(acceptanceMlEntity.getDjbh().substring(acceptanceMlEntity.getDjbh().length()-4, acceptanceMlEntity.getDjbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 4){
                break;
            }else{
                billCode = "0"+billCode;
            }
        }
        return bef.append(billCode).toString();
    }

    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("YSLZD");
        LambdaQueryWrapper<AcceptanceMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(AcceptanceMlEntity::getGsdm, gsdm)
                .eq(AcceptanceMlEntity::getKjnd, kjnd)
                .likeRight(AcceptanceMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(AcceptanceMlEntity::getDjbh);

        List<AcceptanceMlEntity> list = list(ew);
        if(!list.isEmpty()){
            AcceptanceMlEntity acceptanceMlEntity = list.get(0);
            maxBillCode = Integer.parseInt(acceptanceMlEntity.getDjbh().substring(acceptanceMlEntity.getDjbh().length()-3, acceptanceMlEntity.getDjbh().length()));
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
    @Transactional(rollbackFor = Exception.class)
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        AcceptanceMlDTO entity = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("验收论证单据不存在！"));

        entity.setShzt(shzt);
        entity.setCurrentShjd(currSHJD);
        entity.setNextShjd(nextSHJD);
        entity.setFlowCode(flowCode);
        entity.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        entity.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        if (StringUtils.isNotBlank(param.getCzmc())) {
            // 这里根据验收论证的具体逻辑来处理
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurrEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    break;
                case "审核":
                    if (shzt == 4) {
                        // 处理审核通过的逻辑 修改项目信息的流程状态
                        List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.findByDjbh(param.getBillNo());
                        for (AcceptanceXmxxDTO acceptanceXmxxDTO : acceptanceXmxxDTOS) {
                            pmsXmxxEntityService.updateLcztByXmbhList(acceptanceXmxxDTO.getXmbh(),15);
                        }
                    }
                    entity.setShrid(LoginInfo.getCurrEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        AcceptanceMlEntity acceptanceMl = acceptanceMlEDMapStruct.toEntity(entity);
        updateById(acceptanceMl);
    }

    @Override
    public Object getByIdOrBh(Long id, String bh) {
        if (id != null){
            return getById(id);
        }
        if (bh != null){
            return findByDjbh(bh);
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("YSSL_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        // 这里返回验收论证的详细信息
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();

        AcceptanceMlDTO acceptanceMlDTO = findByDjbh(moduleNO);
        AcceptanceMlVO acceptanceMlVO = acceptanceMlDVMapStruct.toVO(acceptanceMlDTO);

        List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.findByDjbh(moduleNO);
        List<AcceptanceXmxxVO> acceptanceXmxxVOList = acceptanceXmxxDVMapStruct.toVO(acceptanceXmxxDTOS);

        List<AcceptanceZjxxDTO> acceptanceZjxxDTOS = acceptanceZjxxEntityService.findByDjbh(moduleNO);
        List<AcceptanceZjxxVO> acceptanceZjxxVOList = acceptanceZjxxDVMapStruct.toVO(acceptanceZjxxDTOS);

        AcceptanceBillParam acceptanceBillParam = new AcceptanceBillParam();
        acceptanceBillParam.setAcceptanceMlVO(acceptanceMlVO);
        acceptanceBillParam.setAcceptanceXmxxListVO(acceptanceXmxxVOList);
        acceptanceBillParam.setAcceptanceZjxxListVO(acceptanceZjxxVOList);

        return acceptanceBillParam;
    }
}

package com.gg.grp.procurement.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.procurement.mapper.BidWinInfoMapper;
import com.gg.grp.procurement.model.dto.BidWinInfoDTO;
import com.gg.grp.procurement.model.pojo.BidWinInfo;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.procurement.service.IBidWinInfoService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 中标信息录入表Service业务层处理
 * @author 123
 */
@Service
public class BidWinInfoServiceImpl extends ServiceImpl<BidWinInfoMapper, BidWinInfo>
        implements IBidWinInfoService, ProjectUpdateAudit, ProjectLifeService {

    private static final String DATE_PATTERN = "yyyy-MM-dd";

    @Override
    public IPage<BidWinInfoVO> selectBidWinInfoPage(BidWinInfoDTO dto) {
        Page<BidWinInfo> page = dto.getPage();
        String keyword = dto.getKeyword();

        LambdaQueryWrapper<BidWinInfo> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper ->
                    wrapper.like(BidWinInfo::getXmmc, keyword)
                            .or()
                            .like(BidWinInfo::getXmbh, keyword)
                            .or()
                            .like(BidWinInfo::getBsbh, keyword)
                            .or()
                            .like(BidWinInfo::getDjbh, keyword)
                            .or()
                            .like(BidWinInfo::getZbdw, keyword)
                            .or()
                            .like(BidWinInfo::getCgfabh, keyword)
                            .or()
                            .like(BidWinInfo::getCgfamc, keyword));
        }

        queryWrapper.eq(StringUtils.hasText(dto.getGsdm()), BidWinInfo::getGsdm, dto.getGsdm())
                .like(StringUtils.hasText(dto.getKjnd()), BidWinInfo::getKjnd, dto.getKjnd())
                .eq(StringUtils.hasText(dto.getSsrid()), BidWinInfo::getSsrid, dto.getSsrid())
                .like(StringUtils.hasText(dto.getSsrmc()), BidWinInfo::getSsrmc, dto.getSsrmc())
                .like(StringUtils.hasText(dto.getFlowCode()), BidWinInfo::getFlowCode, dto.getFlowCode())
                .eq(dto.getCurrentShjd() != null, BidWinInfo::getCurrentShjd, dto.getCurrentShjd())
                .eq(dto.getNextShjd() != null, BidWinInfo::getNextShjd, dto.getNextShjd())
                .eq(StringUtils.hasText(dto.getShrid()), BidWinInfo::getShrid, dto.getShrid())
                .like(StringUtils.hasText(dto.getShrmc()), BidWinInfo::getShrmc, dto.getShrmc())
                .eq(dto.getShzt() != null, BidWinInfo::getShzt, dto.getShzt())
                .like(StringUtils.hasText(dto.getDjbh()), BidWinInfo::getDjbh, dto.getDjbh())
                .like(StringUtils.hasText(dto.getXmbh()), BidWinInfo::getXmbh, dto.getXmbh())
                .like(StringUtils.hasText(dto.getXmmc()), BidWinInfo::getXmmc, dto.getXmmc())
                .like(StringUtils.hasText(dto.getBsbh()), BidWinInfo::getBsbh, dto.getBsbh())
                .like(StringUtils.hasText(dto.getCgfabh()), BidWinInfo::getCgfabh, dto.getCgfabh())
                .like(StringUtils.hasText(dto.getCgfamc()), BidWinInfo::getCgfamc, dto.getCgfamc())
                .like(StringUtils.hasText(dto.getZbdw()), BidWinInfo::getZbdw, dto.getZbdw())
                .orderByDesc(BidWinInfo::getCreateTime);

        Date kbrq = parseDate(dto.getKbrq());
        if (kbrq != null) {
            queryWrapper.eq(BidWinInfo::getKbrq, kbrq);
        }

        IPage<BidWinInfo> entityPage = this.page(page, queryWrapper);

        Page<BidWinInfoVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<BidWinInfoVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        return voPage;
    }

    @Override
    public BidWinInfoVO selectBidWinInfoById(Long id) {
        BidWinInfo entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public BidWinInfoVO selectBidWinInfoByDjbh(String djbh) {
        BidWinInfo entity = this.getOne(new LambdaQueryWrapper<BidWinInfo>().eq(BidWinInfo::getDjbh, djbh));
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public boolean insertBidWinInfo(BidWinInfo entity) {
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        entity.setKjnd(LoginInfo.getCurrAccountantYear());
        entity.setCreateBy(LoginInfo.getCurEmployeeCode());
        return this.save(entity);
    }

    @Override
    public boolean updateBidWinInfo(BidWinInfo entity) {
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(entity);
    }

    @Override
    public boolean deleteBidWinInfoByIds(Long[] ids) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .in(ids.length > 0, BidWinInfo::getWinId, Arrays.asList(ids));
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidWinInfoById(Long id) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .eq(BidWinInfo::getWinId, id);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidWinInfoByDjbh(String djbh) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .eq(BidWinInfo::getDjbh, djbh);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidWinInfoByDjbhs(String[] djbhs) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .in(djbhs.length > 0, BidWinInfo::getDjbh, Arrays.asList(djbhs));
        return this.update(null, updateWrapper);
    }

    @Override
    public String generateBillCode() {
        final String prefix = "KBD";
        String dateStr = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String likePrefix = prefix + dateStr;

        Page<BidWinInfo> page = new Page<>(1, 1);
        LambdaQueryWrapper<BidWinInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(BidWinInfo::getDjbh, likePrefix)
                .orderByDesc(BidWinInfo::getDjbh);
        IPage<BidWinInfo> resultPage = this.page(page, wrapper);

        int max = 0;
        if (resultPage.getRecords() != null && !resultPage.getRecords().isEmpty()
                && StringUtils.hasText(resultPage.getRecords().get(0).getDjbh())) {
            String latest = resultPage.getRecords().get(0).getDjbh();
            if (latest.length() >= 4) {
                String tail = latest.substring(latest.length() - 4);
                try {
                    max = Integer.parseInt(tail);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        int next = max + 1;
        String suffix = String.format("%04d", next);
        return likePrefix + suffix;
    }

    private BidWinInfoVO convertToVO(BidWinInfo entity) {
        BidWinInfoVO vo = new BidWinInfoVO();
        BeanUtils.copyProperties(entity, vo);
        if (entity.getKbrq() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            vo.setKbrq(sdf.format(entity.getKbrq()));
        }
        if (entity.getSsrq() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            vo.setSsrq(sdf.format(entity.getSsrq()));
        }
        if (entity.getShrq() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            vo.setShrq(sdf.format(entity.getShrq()));
        }
        return vo;
    }

    private Date parseDate(String dateStr) {
        if (!StringUtils.hasText(dateStr)) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
    }

    @Override
    public void updateState(AuditParam param, String flowcode, Integer shzt, Integer ashjd, Integer axshjd) {
        BidWinInfo entity = this.getOne(new LambdaQueryWrapper<BidWinInfo>()
                .eq(BidWinInfo::getDjbh, param.getBillNo()));
        if (entity == null) {
            throw new RuntimeException("中标信息单据不存在");
        }
        entity.setShzt(shzt);
        entity.setCurrentShjd(ashjd);
        entity.setNextShjd(axshjd);
        entity.setFlowCode(flowcode);
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());

        if (StringUtils.hasText(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    break;
                case "审核":
                    entity.setShrid(LoginInfo.getCurEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        this.updateById(entity);
    }

    @Override
    public Object getByIdOrBh(Long id, String bh) {
        if (id != null) {
            return this.getById(id);
        }
        if (StringUtils.hasText(bh)) {
            return this.getOne(new LambdaQueryWrapper<BidWinInfo>().eq(BidWinInfo::getDjbh, bh));
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return baseMapper.validAuditNode(mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return baseMapper.findAuditorInfo(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        BidWinInfo entity = this.getOne(new LambdaQueryWrapper<BidWinInfo>()
                .eq(BidWinInfo::getDjbh, moduleNO));
        return entity != null ? convertToVO(entity) : null;
    }
}



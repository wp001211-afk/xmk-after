package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.enums.ZdType;
import com.gg.grp.base.mapper.GpmZdmxbMapper;
import com.gg.grp.base.model.pojo.GpmZdmxb;
import com.gg.grp.base.model.vo.GpmZdmxbVO;
import com.gg.grp.base.service.GpmZdmxbService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class GpmZdmxbServiceImpl extends ServiceImpl<GpmZdmxbMapper, GpmZdmxb> implements GpmZdmxbService {

    /**
     * 约定3位为一个目录
     */
    @Override
    public List<GpmZdmxbVO> getZcflByZdmxb() {
        // 全部查出来
        LambdaQueryWrapper<GpmZdmxb> gpmZdmxbLambdaQueryWrapper = new LambdaQueryWrapper<>();
        gpmZdmxbLambdaQueryWrapper.eq(GpmZdmxb::getZddm, ZdType.ZCXXFL.getZddm());
        List<GpmZdmxb> gpmZdmxbs = list(gpmZdmxbLambdaQueryWrapper);
        List<GpmZdmxbVO> gpmZdmxbVOS = gpmZdmxbs.stream()
                .map(item -> {
                    GpmZdmxbVO gpmZdmxbVO = new GpmZdmxbVO();
                    BeanUtils.copyProperties(item, gpmZdmxbVO);
                    return gpmZdmxbVO;
                })
                .collect(Collectors.toList());

        Map<String, GpmZdmxbVO> gpmZdmxbVOSMap = new HashMap<>();

        for (GpmZdmxbVO item : gpmZdmxbVOS) {
            gpmZdmxbVOSMap.put(item.getZdmxdm(), item);
        }

        List<GpmZdmxbVO> firstGpmZdmxbVO = new ArrayList<>();
        for (GpmZdmxbVO item : gpmZdmxbVOS) {
            if (item.getZdmxdm().length() == 6 && ZdType.ZCXXFL.getZddm().equals(item.getZdmxdm().substring(0, 3))) {
                firstGpmZdmxbVO.add(item);
            } else {
                GpmZdmxbVO parentGpmZdmxbVO = gpmZdmxbVOSMap.get(item.getZdmxdm().substring(0, item.getZdmxdm().length() - 3));
                if (parentGpmZdmxbVO != null) {
                    parentGpmZdmxbVO.getChildren().add(item);
                }
            }
        }

        return firstGpmZdmxbVO;
    }

    @Override
    public List<GpmZdmxbVO> getKpflByZdmxb() {
        LambdaQueryWrapper<GpmZdmxb> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GpmZdmxb::getZddm, ZdType.KPFL.getZddm());
        List<GpmZdmxb> gpmZdmxbs = list(wrapper);

        List<GpmZdmxbVO> gpmZdmxbVOS = gpmZdmxbs.stream()
                .map(item -> {
                    GpmZdmxbVO gpmZdmxbVO = new GpmZdmxbVO();
                    BeanUtils.copyProperties(item, gpmZdmxbVO);
                    return gpmZdmxbVO;
                })
                .collect(Collectors.toList());
        return gpmZdmxbVOS;
    }

    @Override
    public List<GpmZdmxbVO> getZcdlByZdmxb() {
        // 全部查出来
        LambdaQueryWrapper<GpmZdmxb> gpmZdmxbLambdaQueryWrapper = new LambdaQueryWrapper<>();
        gpmZdmxbLambdaQueryWrapper.eq(GpmZdmxb::getZddm, ZdType.ZCXXFL.getZddm());
        List<GpmZdmxb> gpmZdmxbs = list(gpmZdmxbLambdaQueryWrapper);
        List<GpmZdmxbVO> gpmZdmxbVOS = gpmZdmxbs.stream()
                .map(item -> {
                    GpmZdmxbVO gpmZdmxbVO = new GpmZdmxbVO();
                    BeanUtils.copyProperties(item, gpmZdmxbVO);
                    return gpmZdmxbVO;
                })
                .collect(Collectors.toList());

        gpmZdmxbVOS = gpmZdmxbVOS.stream()
                .filter(item -> item.getZdmxdm().length() == 6)
                .collect(Collectors.toList());
        return gpmZdmxbVOS;
    }
} 
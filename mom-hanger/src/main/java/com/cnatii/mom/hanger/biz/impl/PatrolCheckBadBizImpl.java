package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckBadAddDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.PatrolCheckBadBiz;
import com.cnatii.mom.hanger.dao.PatrolCheckBadDao;
import com.cnatii.mom.hanger.entity.PatrolCheckBad;
import com.cnatii.mom.hanger.mapper.PatrolCheckBadMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@Service
public class PatrolCheckBadBizImpl extends ServiceImpl<PatrolCheckBadDao, PatrolCheckBad> implements PatrolCheckBadBiz {

    private final PatrolCheckBadDao dao;

    @Autowired(required = false)
    public PatrolCheckBadBizImpl(PatrolCheckBadDao dao) {
        this.dao = dao;
    }


    /**
     * 批量新增信息
     *
     * @param addPatrolCheckBadDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PatrolCheckBadAddDto> addPatrolCheckBadDtoList) {
        if (CollUtil.isEmpty(addPatrolCheckBadDtoList)) {
            return true;
        }
        List<PatrolCheckBad> infoList = PatrolCheckBadMapper.INSTANCE.addDtoList2Entity(addPatrolCheckBadDtoList);
        if (addPatrolCheckBadDtoList.get(0).getIsAutoFill() != null && addPatrolCheckBadDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPatrolCheckBadDtoList.get(0).getIsAutoFillSpecial() != null && addPatrolCheckBadDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PatrolCheckBad info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDefectId(StringUtils.defaultString(info.getDefectId()));
            info.setDefectName(StringUtils.defaultString(info.getDefectName()));
            info.setDefectCode(StringUtils.defaultString(info.getDefectCode()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
        }
        return this.saveBatch(infoList);
    }
}

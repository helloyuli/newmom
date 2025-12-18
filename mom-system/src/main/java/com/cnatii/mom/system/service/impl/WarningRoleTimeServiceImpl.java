package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.system.dto.query.WarningRoleTimeQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.system.biz.WarningRoleTimeBiz;
import com.cnatii.mom.system.entity.WarningRoleTime;
import com.cnatii.mom.system.mapper.WarningRoleTimeMapper;
import com.cnatii.mom.system.service.WarningRoleTimeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 消息预警规则时间表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Service
public class WarningRoleTimeServiceImpl implements WarningRoleTimeService {

    @Resource
    private WarningRoleTimeBiz biz;

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link WarningRoleTimeViewDto }>
     */
    @Override
    public List<WarningRoleTimeViewDto> queryList(WarningRoleTimeQueryDto queryDto) {
        List<WarningRoleTime> warningRoleTimes = biz.queryList(queryDto);
        if (CollUtil.isEmpty(warningRoleTimes)) {
            return null;
        }
        List<WarningRoleTimeViewDto> viewDtoList = WarningRoleTimeMapper.INSTANCE.entityList2ViewDtoList(warningRoleTimes);
        initListResult(viewDtoList);
        return viewDtoList;
    }


    /**
     * 初始化列表查询
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<WarningRoleTimeViewDto> viewDtoList){
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (WarningRoleTimeViewDto viewDto : viewDtoList) {
                List<String> timeArea = new ArrayList<>();
                timeArea.add(String.valueOf(viewDto.getStartTime().getHour()));
                timeArea.add(String.valueOf(viewDto.getEndTime().getHour()));
                viewDto.setTimeArea(timeArea);
            }
            //添加行号
            for (int i = 0; i < viewDtoList.size(); i++) {
                viewDtoList.get(i).setRowNo(i + 1);
            }
        }
    }

}

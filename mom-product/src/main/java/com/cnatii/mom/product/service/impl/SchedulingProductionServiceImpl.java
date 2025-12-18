package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.add.SchedulingProductionAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingProductionModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingProductionQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingProductionViewDto;
import com.cnatii.mom.product.biz.SchedulingProductionBiz;
import com.cnatii.mom.product.entity.SchedulingProduction;
import com.cnatii.mom.product.mapper.SchedulingProductionMapper;
import com.cnatii.mom.product.service.SchedulingProductionService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 预排产数量 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class SchedulingProductionServiceImpl implements SchedulingProductionService {

    @Resource
    private SchedulingProductionBiz biz;


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:31:05
     */
    @Override
    public Boolean add(SchedulingProductionAddDto addDto) {
        return biz.add(addDto);
    }

    /**
     * 批处理更新
     *
     * @param modifyDtos 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:55:32
     */
    @Override
    public Boolean batchUpdate(List<SchedulingProductionModifyDto> modifyDtos) {

        if (CollUtil.isEmpty(modifyDtos)) {
            return true;
        }
        // 校验参数
        validate(modifyDtos);


        // 查询所有已存在的预排产数量信息
        List<SchedulingProduction> schedulingProductions = biz.queryList(SchedulingProductionQueryDto.builder().build());

        // 页面提交的id
        List<String> productIds = modifyDtos.stream().map(SchedulingProductionModifyDto::getId).collect(Collectors.toList());

        // 过滤出新增的预排产数量信息
        if (CollUtil.isNotEmpty(schedulingProductions)) {
            // 筛选出要删除的数据
            List<SchedulingProduction> schedulingProductionsDelete = schedulingProductions
                    .stream()
                    .filter(schedulingProduction -> !productIds.contains(schedulingProduction.getId())).collect(Collectors.toList());
            // 批量删除
            if (CollUtil.isNotEmpty(schedulingProductionsDelete)) {
                biz.batchDelete(schedulingProductionsDelete.stream().map(SchedulingProduction::getId).collect(Collectors.toList()));
            }
        }

        // 过滤出要修改的数据
        List<SchedulingProductionModifyDto> schedulingProductionsModifyUpdate = modifyDtos
                .stream().filter(modifyDto -> StrUtil.isNotBlank(modifyDto.getId())).collect(Collectors.toList());

        // 过滤出新增的数据
        List<SchedulingProductionModifyDto> schedulingProductionsModifyAdd = modifyDtos
                .stream().filter(modifyDto -> StrUtil.isBlank(modifyDto.getId())).collect(Collectors.toList());

        if (CollUtil.isEmpty(schedulingProductionsModifyUpdate) && CollUtil.isEmpty(schedulingProductionsModifyAdd)) {
            return false;
        } else {
            if (CollUtil.isNotEmpty(schedulingProductionsModifyUpdate)) {
                biz.updateBatchById(SchedulingProductionMapper.INSTANCE.modifyDtoList2EntityList(schedulingProductionsModifyUpdate));
            }

            if (CollUtil.isNotEmpty(schedulingProductionsModifyAdd)) {
                biz.batchAdd(SchedulingProductionMapper.INSTANCE.modifyDtoList2DtoList(schedulingProductionsModifyAdd));
            }

            return Boolean.TRUE;
        }
    }

    /**
     * 查询列表
     *
     * @param querySchedulingProductionDto 查询调度生产dto
     * @return {@link List }<{@link SchedulingProduction }>
     * @author lifuhao
     * @date 2024/05/31 15:01:58
     */
    @Override
    public List<SchedulingProductionViewDto> queryList(SchedulingProductionQueryDto querySchedulingProductionDto) {
        List<SchedulingProduction> schedulingProductions = biz.queryList(SchedulingProductionQueryDto.builder().build());

        // 前端限制是否可编辑参数
        Map<String, Boolean> orderQuantityGtCellConfigMap = new HashMap<>();
        orderQuantityGtCellConfigMap.put("disabled", Boolean.TRUE);

        List<SchedulingProductionViewDto> schedulingProductionViewDtoList = new ArrayList<>();
        if (CollUtil.isEmpty(schedulingProductions)) {
            SchedulingProductionViewDto schedulingProductionViewDto = new SchedulingProductionViewDto();
            schedulingProductionViewDto.setProductionQuantityGt(0);
            schedulingProductionViewDto.setPreIncreaseQuantity(0);
            schedulingProductionViewDto.setProductionQuantityGt_cellConfig(orderQuantityGtCellConfigMap);
            schedulingProductionViewDto.setBtnsStatus(0);
            schedulingProductionViewDtoList.add(schedulingProductionViewDto);
            return schedulingProductionViewDtoList;
        }

        List<SchedulingProductionViewDto> schedulingProductionViewDtos = SchedulingProductionMapper.INSTANCE.entityList2ViewDtoList(schedulingProductions);
        for (SchedulingProductionViewDto schedulingProductionViewDto : schedulingProductionViewDtos) {
            if (schedulingProductionViewDto.getProductionQuantityGt() == 0) {
                schedulingProductionViewDto.setProductionQuantityGt_cellConfig(orderQuantityGtCellConfigMap);
                schedulingProductionViewDto.setBtnsStatus(0);
            } else {
                schedulingProductionViewDto.setBtnsStatus(1);
            }
        }
        List<SchedulingProductionViewDto> schedulingProductionViewDtosSort = schedulingProductionViewDtos.stream().sorted(Comparator.comparing(SchedulingProductionViewDto::getProductionQuantityGt)).collect(Collectors.toList());


        return schedulingProductionViewDtosSort;

    }

    /**
     * 验证
     *
     * @param modifyDtos 修改dto
     * @author lifuhao
     * @date 2024/05/25 14:58:44
     */
    private static void validate(List<SchedulingProductionModifyDto> modifyDtos) {
        Set<Integer> quantitySet = new HashSet<>();
        for (SchedulingProductionModifyDto modifyDto : modifyDtos) {
            if (modifyDto.getProductionQuantityGt() < 0) {
                throw new ServiceException("订单数必须大于0");
            }
            if (modifyDto.getPreIncreaseQuantity() < 0) {
                throw new ServiceException("预增数量必须大于0");
            }
            if (!quantitySet.add(modifyDto.getProductionQuantityGt())) {
                throw new ServiceException("订单数不能重复");
            }
        }
    }
}

package com.cnatii.mom.pdm.service.impl;


import com.cnatii.mom.common.pdm.dto.add.AgencySalaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencySalaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencySalaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencySalaryViewDto;
import com.cnatii.mom.pdm.biz.AgencySalaryBiz;
import com.cnatii.mom.pdm.entity.AgencySalary;
import com.cnatii.mom.pdm.mapper.AgencySalaryMapper;
import com.cnatii.mom.pdm.service.AgencySalaryService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 研发机构薪资表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Service
public class AgencySalaryServiceImpl implements AgencySalaryService {
    @Resource
    private AgencySalaryBiz biz;

    /**
     * 修改
     *
     * @param modifyDto 修改
     * @return {@link Boolean }
     */
    @Override
    public Boolean update(AgencySalaryModifyDto modifyDto) {
        // 查询当前机构code是否有数据
        AgencySalary agencySalary = biz.queryByModel(AgencySalaryQueryDto.builder().agencyCode(modifyDto.getAgencyCode()).build());

        // 固定额度类型对应的薪资不能为空
        if (modifyDto.getSalaryType() == 1 && modifyDto.getFixedSalary() == null) {
            throw new RuntimeException("固定额度不能为空");
        }

        if (agencySalary == null) {
            // 新增逻辑
            AgencySalaryAddDto addDto = new AgencySalaryAddDto();
            addDto.setAgencyCode(modifyDto.getAgencyCode());
            addDto.setSalaryType(modifyDto.getSalaryType());
            addDto.setFixedSalary(modifyDto.getFixedSalary());
            return biz.add(addDto);
        } else {
            // 修改逻辑
            modifyDto.setId(agencySalary.getId());
            return biz.update(modifyDto);
        }
    }

    /**
     *  查询
     *
     * @param queryDto 查询
     * @return {@link AgencySalaryViewDto }
     */
    @Override
    public AgencySalaryViewDto querySalary(AgencySalaryQueryDto queryDto) {
        AgencySalary agencySalary = biz.queryByModel(queryDto);
        if (agencySalary == null) {
           return AgencySalaryViewDto.builder().fixedSalary(BigDecimal.ZERO).agencyCode(queryDto.getAgencyCode()).build();
        }
        AgencySalaryViewDto viewDto = AgencySalaryMapper.INSTANCE.entity2ViewDto(agencySalary);

        if (viewDto.getFixedSalary() != null) {
            viewDto.setFixedSalary(viewDto.getFixedSalary().stripTrailingZeros());
        }
        viewDto.setSalaryTypeName(viewDto.getSalaryType() == 2 ? "计件薪资" : "固定薪资");

        return viewDto;
    }
}

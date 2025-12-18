package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.AgencySalaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencySalaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencySalaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencySalaryViewDto;
import com.cnatii.mom.pdm.vo.query.AgencySalaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 研发机构薪资表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
public interface AgencySalaryService {

    /**
     *  更新研发机构薪资表
     *
     * @param modifyDto 修改DTO
     * @return {@link Boolean }
     */
    Boolean update(AgencySalaryModifyDto modifyDto);

    /**
     *  根据条件查询研发机构薪资表详情
     *
     * @param queryDto 查询DTO
     * @return {@link AgencySalaryViewDto }
     */
    AgencySalaryViewDto querySalary(AgencySalaryQueryDto queryDto);
}

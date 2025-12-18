package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.AgencySalary;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.AgencySalaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencySalaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencySalaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencySalaryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 研发机构薪资表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
public interface AgencySalaryBiz extends IService<AgencySalary> {

    /**
     * 新增研发机构薪资表信息
     *
     * @param addAgencySalaryDto 新增研发机构薪资表信息
     * @return 新增研发机构薪资表信息
     */
    Boolean add(AgencySalaryAddDto addAgencySalaryDto);


    /**
     * 批量新增研发机构薪资表信息
     *
     * @param addAgencySalaryDtoList 批量新增研发机构薪资表信息
     * @return 批量新增研发机构薪资表信息
     */
    Boolean batchAdd(List<AgencySalaryAddDto> addAgencySalaryDtoList);


    /**
     * 更新研发机构薪资表信息
     *
     * @param modifyAgencySalaryDto 更新研发机构薪资表信息
     * @return 更新研发机构薪资表信息
     */
    Boolean update(AgencySalaryModifyDto modifyAgencySalaryDto);


    /**
     * 删除研发机构薪资表信息
     *
     * @param id 研发机构薪资表Id
     * @return 删除研发机构薪资表信息
     */
    Boolean delete(String id);


    /**
     * 根据研发机构薪资表ID查询研发机构薪资表信息
     *
     * @param id 研发机构薪资表ID
     * @return 根据研发机构薪资表ID查询研发机构薪资表信息
     */
    AgencySalary queryById(String id);


    /**
     * 根据条件查询研发机构薪资表 信息
     *
     * @param queryAgencySalaryDto 查询研发机构薪资表dto
     * @return 研发机构薪资表 信息
     */
    AgencySalary queryByModel(AgencySalaryQueryDto queryAgencySalaryDto);


    /**
     * 查询研发机构薪资表列表（不分页）
     *
     * @param queryAgencySalaryDto 查询研发机构薪资表dto
     * @return 研发机构薪资表列表
     */
    List<AgencySalary> queryList(AgencySalaryQueryDto queryAgencySalaryDto);


    /**
     * 分页查询研发机构薪资表列表
     *
     * @param queryAgencySalaryDto 查询研发机构薪资表dto
     * @return 研发机构薪资表列表
     */
    PageInfo<AgencySalaryViewDto> queryAgencySalaryPage(AgencySalaryQueryDto queryAgencySalaryDto);

}

package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.AgencyMonthWages;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyMonthWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyMonthWagesViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 研发机构月工资表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
public interface AgencyMonthWagesBiz extends IService<AgencyMonthWages> {

    /**
     * 新增研发机构月工资表信息
     *
     * @param addAgencyMonthWagesDto 新增研发机构月工资表信息
     * @return 新增研发机构月工资表信息
     */
    Boolean add(AgencyMonthWagesAddDto addAgencyMonthWagesDto);


    /**
     * 批量新增研发机构月工资表信息
     *
     * @param addAgencyMonthWagesDtoList 批量新增研发机构月工资表信息
     * @return 批量新增研发机构月工资表信息
     */
    Boolean batchAdd(List<AgencyMonthWagesAddDto> addAgencyMonthWagesDtoList);


    /**
     * 更新研发机构月工资表信息
     *
     * @param modifyAgencyMonthWagesDto 更新研发机构月工资表信息
     * @return 更新研发机构月工资表信息
     */
    Boolean update(AgencyMonthWagesModifyDto modifyAgencyMonthWagesDto);


    /**
     * 删除研发机构月工资表信息
     *
     * @param id 研发机构月工资表Id
     * @return 删除研发机构月工资表信息
     */
    Boolean delete(String id);


    /**
     * 根据研发机构月工资表ID查询研发机构月工资表信息
     *
     * @param id 研发机构月工资表ID
     * @return 根据研发机构月工资表ID查询研发机构月工资表信息
     */
    AgencyMonthWages queryById(String id);


    /**
     * 根据条件查询研发机构月工资表 信息
     *
     * @param queryAgencyMonthWagesDto 查询研发机构月工资表dto
     * @return 研发机构月工资表 信息
     */
    AgencyMonthWages queryByModel(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto);


    /**
     * 查询研发机构月工资表列表（不分页）
     *
     * @param queryAgencyMonthWagesDto 查询研发机构月工资表dto
     * @return 研发机构月工资表列表
     */
    List<AgencyMonthWages> queryList(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto);


    /**
     * 分页查询研发机构月工资表列表
     *
     * @param queryAgencyMonthWagesDto 查询研发机构月工资表dto
     * @return 研发机构月工资表列表
     */
    PageInfo<AgencyMonthWagesViewDto> queryAgencyMonthWagesPage(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto);

}

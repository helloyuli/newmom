package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.SalaryDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.SalaryDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.SalaryDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.SalaryDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.SalaryDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 财务工资表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
public interface SalaryDetailBiz extends IService<SalaryDetail> {

    /**
     * 新增财务工资表信息
     *
     * @param addSalaryDetailDto 新增财务工资表信息
     * @return 新增财务工资表信息
     */
    Boolean add(SalaryDetailAddDto addSalaryDetailDto);


    /**
     * 批量新增财务工资表信息
     *
     * @param addSalaryDetailDtoList 批量新增财务工资表信息
     * @return 批量新增财务工资表信息
     */
    Boolean batchAdd(List<SalaryDetailAddDto> addSalaryDetailDtoList);


    /**
     * 更新财务工资表信息
     *
     * @param modifySalaryDetailDto 更新财务工资表信息
     * @return 更新财务工资表信息
     */
    Boolean update(SalaryDetailModifyDto modifySalaryDetailDto);


    /**
     * 删除财务工资表信息
     *
     * @param id 财务工资表Id
     * @return 删除财务工资表信息
     */
    Boolean delete(String id);


    /**
     * 根据财务工资表ID查询财务工资表信息
     *
     * @param id 财务工资表ID
     * @return 根据财务工资表ID查询财务工资表信息
     */
    SalaryDetail queryById(String id);


    /**
     * 根据条件查询财务工资表 信息
     *
     * @param querySalaryDetailDto 查询财务工资表dto
     * @return 财务工资表 信息
     */
    SalaryDetail queryByModel(SalaryDetailQueryDto querySalaryDetailDto);


    /**
     * 查询财务工资表列表（不分页）
     *
     * @param querySalaryDetailDto 查询财务工资表dto
     * @return 财务工资表列表
     */
    List<SalaryDetail> queryList(SalaryDetailQueryDto querySalaryDetailDto);


    /**
     * 分页查询财务工资表列表
     *
     * @param querySalaryDetailDto 查询财务工资表dto
     * @return 财务工资表列表
     */
    PageInfo<SalaryDetailViewDto> querySalaryDetailPage(SalaryDetailQueryDto querySalaryDetailDto);

}

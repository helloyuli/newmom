package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.modify.AgencyMonthWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyMonthWagesViewDto;
import com.cnatii.mom.pdm.vo.input.AgencyMonthWagesSyncVo;
import com.cnatii.mom.pdm.vo.query.AgencyMonthWagesQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 研发机构月工资表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
public interface AgencyMonthWagesService {

    /**
     * 导入研发机构月工资表
     *
     * @param file  文件
     * @param month 月份
     * @return {@link Boolean }
     */
    Boolean importExcel(MultipartFile file, String month);

    /**
     * 导出研发机构月工资表
     *
     * @param queryDto 查询
     * @param response 响应
     */
    void exportExcel(AgencyMonthWagesQueryDto queryDto, HttpServletResponse response);

    /**
     * 分页查询研发机构月工资表列表
     *
     * @param queryAgencyMonthWagesDto
     * @return
     */
    PageInfo<AgencyMonthWagesViewDto> queryAgencyMonthWagesPage(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto);


    /**
     * 分页查询研发机构月工资表列表
     *
     * @param queryAgencyMonthWagesDto
     * @param mergeNode
     * @return
     */
    PageInfo<AgencyMonthWagesViewDto> queryAgencyMonthWagesAndTotalPage(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto, ObjectNode mergeNode);

    /**
     * 更新研发机构月工资表
     *
     * @param modifyDto
     * @return
     */
    Boolean update(AgencyMonthWagesModifyDto modifyDto);

    /**
     * 删除研发机构月工资表(批量)
     *
     * @param queryAgencyMonthWagesVo
     * @return
     */
    Boolean deleteBatch(AgencyMonthWagesQueryVo queryAgencyMonthWagesVo);

    /**
     * 研发机构月工资审核提交(支持批量和单个)
     *
     * @param queryDto
     * @return
     */
    Boolean review(AgencyMonthWagesQueryDto queryDto);

    /**
     * 研发机构月工资反审核提交(支持批量和单个)
     *
     * @param queryDto
     * @return
     */
    Boolean antiReview(AgencyMonthWagesQueryDto queryDto);

    /**
     * 研发机构月工资 同步到财务系统
     *
     * @param syncVo
     * @return
     */
    Boolean syncToFinanceSystem(AgencyMonthWagesSyncVo syncVo);
}

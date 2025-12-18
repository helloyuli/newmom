package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import com.cnatii.mom.product.entity.ReportRecordCrop;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 配套线外报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
public interface ReportRecordCropBiz extends IService<ReportRecordCrop> {

    /**
     * 新增配套线外报工记录表信息
     *
     * @param addReportRecordCropDto 新增配套线外报工记录表信息
     * @return 新增配套线外报工记录表信息
     */
    Boolean add(ReportRecordCropAddDto addReportRecordCropDto);


    /**
     * 批量新增配套线外报工记录表信息
     *
     * @param addReportRecordCropDtoList 批量新增配套线外报工记录表信息
     * @return 批量新增配套线外报工记录表信息
     */
    Boolean batchAdd(List<ReportRecordCropAddDto> addReportRecordCropDtoList);


    /**
     * 更新配套线外报工记录表信息
     *
     * @param modifyReportRecordCropDto 更新配套线外报工记录表信息
     * @return 更新配套线外报工记录表信息
     */
    Boolean update(ReportRecordCropModifyDto modifyReportRecordCropDto);


    /**
     * 删除配套线外报工记录表信息
     *
     * @param id 配套线外报工记录表Id
     * @return 删除配套线外报工记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据配套线外报工记录表ID查询配套线外报工记录表信息
     *
     * @param id 配套线外报工记录表ID
     * @return 根据配套线外报工记录表ID查询配套线外报工记录表信息
     */
    ReportRecordCrop queryById(String id);


    /**
     * 根据条件查询配套线外报工记录表 信息
     *
     * @param queryReportRecordCropDto 查询配套线外报工记录表dto
     * @return 配套线外报工记录表 信息
     */
    ReportRecordCrop queryByModel(ReportRecordCropQueryDto queryReportRecordCropDto);


    /**
     * 查询配套线外报工记录表列表（不分页）
     *
     * @param queryReportRecordCropDto 查询配套线外报工记录表dto
     * @return 配套线外报工记录表列表
     */
    List<ReportRecordCrop> queryList(ReportRecordCropQueryDto queryReportRecordCropDto);


    /**
     * 分页查询配套线外报工记录表列表
     *
     * @param queryReportRecordCropDto 查询配套线外报工记录表dto
     * @return 配套线外报工记录表列表
     */
    PageInfo<ReportRecordCropViewDto> queryReportRecordCropPage(ReportRecordCropQueryDto queryReportRecordCropDto);

    PageInfo<ReportRecordCropViewDto> queryPageGroupOne(ReportRecordCropQueryDto queryDto);


    PageInfo<ReportRecordCropViewDto> queryPageGroupTwo(ReportRecordCropQueryDto cropQueryDto);

    List<ReportRecordCrop> queryCountByProcessAndNextId(ReportRecordCropQueryDto queryDto);


    List<ReportRecordCrop> groupByData(String date);

    List<ReportRecordCrop> queryGroup(ReportRecordCropQueryDto recordQueryDto);


    /**
     * 按模型id和下一个id查询总和计数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    List<ReportRecordCropViewDto> querySumCountByModelIdAndNextId(ReportRecordCropQueryDto queryDto);


    /**
     * 按天查询指定工段的报工记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCrop }>
     */
    List<ReportRecordCrop> querySumCountByDay(ReportRecordCropQueryDto queryDto);


    /**
     * 通过组别，款号，
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCrop }>
     */
    List<ReportRecordCrop> querySumCountByDayAndModelCode(ReportRecordCropQueryDto queryDto);

    /**
     *  查询报工记录
     *
     * @param cropQueryDto 查询dto
     * @return {@link PageInfo }<{@link ReportYieldGetVo }>
     */
    PageInfo<ReportYieldGetVo> queryYieldOutPutPage(ReportRecordCropQueryDto cropQueryDto);

//    int queryTotalReportCountByProcessLibIdAndPrintIdList(String processId, List<String> printIdList, Byte code);
}

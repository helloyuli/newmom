package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.ProductFileNode;
import com.cnatii.mom.common.product.dto.query.PrePlanConfPrintQueryDto;
import com.cnatii.mom.common.product.dto.query.PrePlanReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;
import com.cnatii.mom.product.biz.PreJobBiz;
import com.cnatii.mom.product.biz.PrePlanConfPrintBiz;
import com.cnatii.mom.product.biz.PrePlanReportRecordBiz;
import com.cnatii.mom.product.biz.WorkFileBiz;
import com.cnatii.mom.product.entity.PreJob;
import com.cnatii.mom.product.entity.PrePlanConfPrint;
import com.cnatii.mom.product.entity.PrePlanReportRecord;
import com.cnatii.mom.product.entity.WorkFile;
import com.cnatii.mom.product.mapper.PrePlanConfPrintMapper;
import com.cnatii.mom.product.service.PrePlanConfPrintService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 产前任务-菲票表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Service
public class PrePlanConfPrintServiceImpl implements PrePlanConfPrintService {

    @Resource
    private PrePlanConfPrintBiz biz;

    @Resource
    private PreJobBiz preJobBiz;

    @Resource
    private PrePlanReportRecordBiz prePlanReportRecordBiz;

    @Resource
    private WorkFileBiz workFileBiz;

    /**
     * 更新打印次数
     *
     * @param printIdList 打印id列表
     */
    @Override
    public void updatePrintNum(List<String> printIdList) {
        List<PrePlanConfPrint> prePlanConfPrints = biz.queryList(PrePlanConfPrintQueryDto.builder().idList(printIdList).build());
        if (CollUtil.isNotEmpty(prePlanConfPrints)) {
            for (PrePlanConfPrint prePlanConfPrint : prePlanConfPrints) {
                prePlanConfPrint.setPrintNum(prePlanConfPrint.getPrintNum() + 1);
            }
            biz.updateBatchById(prePlanConfPrints);
        }
    }

    /**
     * 根据ID查询记录
     *
     * @param id 身份证件
     * @return {@link PrePlanConfPrintViewDto }
     */
    @Override
    public PrePlanConfPrintViewDto queryById(String id) {

        PrePlanConfPrint prePlanConfPrint = biz.queryById(id);
        PrePlanConfPrintViewDto prePlanConfPrintViewDto = PrePlanConfPrintMapper.INSTANCE.entity2ViewDto(prePlanConfPrint);
        if (prePlanConfPrint != null) {
            initVoResult(prePlanConfPrintViewDto);
        }

        return prePlanConfPrintViewDto;
    }


    /**
     * 初始化vo结果
     *
     * @param viewDto 预计划配置打印视图dto
     */
    private void initVoResult(PrePlanConfPrintViewDto viewDto){
        if (viewDto != null) {
            //获取任务表信息
            PreJob preJob = preJobBiz.queryById(viewDto.getJobId());
            //获取已报工的记录
            List<PrePlanReportRecord> reportRecordList = prePlanReportRecordBiz.queryList(PrePlanReportRecordQueryDto.builder()
                    .planConfPrintId(viewDto.getId()).build());

            if (preJob != null) {
                viewDto.setJobNo(preJob.getJobNo());
                viewDto.setModelCode(preJob.getModelCode());
                viewDto.setStyleClassifyName(preJob.getStyleClassifyName());
                viewDto.setBrandName(preJob.getBrandName());
                viewDto.setQuarterDictionaryDetailName(preJob.getQuarterDictionaryDetailName());
                viewDto.setPlanFinishDate(preJob.getPlanFinishDate());
                //获取款式图片
                List<WorkFile> workFileList = workFileBiz.queryList(WorkFileQueryDto.builder()
                        .eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode())
                        .linkId(viewDto.getModelId()).build());
                if (CollUtil.isNotEmpty(workFileList)) {
                    viewDto.setImageUrlList(workFileList.stream().map(WorkFile::getUrl).toList());
                }

            }
            viewDto.setFinishCount(0);
            if (CollUtil.isNotEmpty(reportRecordList)) {
                viewDto.setFinishCount(reportRecordList.stream().mapToInt(PrePlanReportRecord::getReorptCount).sum());
            }
        }
    }
}

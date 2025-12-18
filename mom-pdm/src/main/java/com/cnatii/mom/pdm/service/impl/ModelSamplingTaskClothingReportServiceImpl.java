package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskClothingReportAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskClothingReportQueryDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskClothingReportBiz;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskClothingReport;
import com.cnatii.mom.pdm.service.ModelSamplingTaskClothingReportService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 打样管理样衣质检报工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
@AllArgsConstructor
public class ModelSamplingTaskClothingReportServiceImpl implements ModelSamplingTaskClothingReportService {

    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final AccountUserClient accountUserClient;
    private final ModelSamplingTaskClothingReportBiz modelSamplingTaskClothingReportBiz;
    private final ModelDetailSizeBiz modelDetailSizeBiz;


    /**
     * 样衣品质报工提交
     *
     * @param addDto 新增打样管理样衣质检报工表
     * @return 新增打样管理样衣质检报工表
     */
    @Override
    public Boolean reportSubmit(ModelSamplingTaskClothingReportAddDto addDto) {

        //任务id不能为空
        if (StrUtil.isBlank(addDto.getSampleingTaskId())){
            throw new ServiceException("任务主键未传");
        }
        //查询历史报工
        int historyReportSum = 0;
        ModelSamplingTaskClothingReportQueryDto queryDto = ModelSamplingTaskClothingReportQueryDto.builder().sampleingTaskId(addDto.getSampleingTaskId()).build();
        List<ModelSamplingTaskClothingReport> list = modelSamplingTaskClothingReportBiz.queryList(queryDto);
        if (CollUtil.isNotEmpty(list)){
            historyReportSum = list.stream().mapToInt(ModelSamplingTaskClothingReport::getReportNum).sum();
        }
        //查询样衣总数
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(addDto.getSampleingTaskId()).build());
        if (CollUtil.isEmpty(modelDetailSizes)){
            throw new ServiceException("没有细码样衣数据,请检查");
        }
        int modelDetailSizeSum = modelDetailSizes.stream().filter(f -> f.getQuantity() != null).mapToInt(ModelDetailSize::getQuantity).sum();
        //校验当前报工+历史报工是否 <= 样衣总数
        if (addDto.getReportNum() + historyReportSum > modelDetailSizeSum){
            throw new ServiceException("报工数量超出样衣总数");
        }

        //查询任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(addDto.getSampleingTaskId());
        //报工提交
        addDto.setReportPersonId(StrUtil.join(",",addDto.getReportPersonIdList()));
        //查询员工
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(addDto.getReportPersonIdList()).build());
        addDto.setReportPersonName(userViewDtos.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
        addDto.setModelId(modelSamplingTask.getModelId());
        addDto.setModelCode(modelSamplingTask.getModelCode());

        //新增报工数据
        return modelSamplingTaskClothingReportBiz.add(addDto);
    }

    /**
     * 查询样衣品质报工统计
     *
     * @param queryDto 查询样衣品质报工统计
     * @return 样衣品质报工统计
     */
    @Override
    public JSONObject queryReportSum(ModelSamplingTaskClothingReportQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getSampleingTaskId())){
            throw new ServiceException("任务主键不能为空");
        }

        JSONObject returnJSON = new JSONObject();

        //报工数量
        int reportSumTotal = 0;
        List<ModelSamplingTaskClothingReport> modelSamplingTaskClothingReports = modelSamplingTaskClothingReportBiz.queryList(ModelSamplingTaskClothingReportQueryDto.builder().sampleingTaskId(queryDto.getSampleingTaskId()).build());
        if (CollUtil.isNotEmpty(modelSamplingTaskClothingReports)){
            reportSumTotal = modelSamplingTaskClothingReports.stream().mapToInt(ModelSamplingTaskClothingReport::getReportNum).sum();
            returnJSON.put("reportSumTotal",reportSumTotal);
        }

        //查询细码数据
        int modelDetailSizeSum = 0;
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(queryDto.getSampleingTaskId()).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            modelDetailSizeSum = modelDetailSizes.stream().filter(f -> f.getQuantity() != null).mapToInt(ModelDetailSize::getQuantity).sum();
            returnJSON.put("modelDetailSizeSum",modelDetailSizeSum);
        }

        returnJSON.put("combination",reportSumTotal+"/"+modelDetailSizeSum);

        return returnJSON;
    }
}

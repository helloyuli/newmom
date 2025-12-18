package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.ResultCode;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.client.PdmModelSizeGroupClient;
import com.cnatii.mom.common.product.dto.query.InspectionDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.InspectionQueryDto;
import com.cnatii.mom.product.biz.InspectionBiz;
import com.cnatii.mom.product.biz.InspectionDetailsBiz;
import com.cnatii.mom.product.entity.Inspection;
import com.cnatii.mom.product.entity.InspectionDetails;
import com.cnatii.mom.product.service.InspectionDetailsService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 巡检管理明细表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Service
@RequiredArgsConstructor
public class InspectionDetailsServiceImpl implements InspectionDetailsService {

    @Resource
    private final PdmModelSizeGroupClient pdmModelSizeGroupClient;
    private final InspectionBiz inspectionBiz;
    private final InspectionDetailsBiz biz;

    @Override
    public List<InspectionDetails> queryList(InspectionDetailsQueryDto queryInspectionDetailsDto) {
        // 款式和尺码必选
        if (StrUtil.isBlank(queryInspectionDetailsDto.getModelId()) || StrUtil.isBlank(queryInspectionDetailsDto.getSizeName())) {
            return new ArrayList<>();
        }

        // 编辑的查询
        if (StrUtil.isNotBlank(queryInspectionDetailsDto.getModelId())
                && StrUtil.isNotBlank(queryInspectionDetailsDto.getSizeName())
                && StrUtil.isNotBlank(queryInspectionDetailsDto.getProductInspectionId())) {
            List<Inspection> inspections = inspectionBiz.queryList(InspectionQueryDto.builder()
                    .modelId(queryInspectionDetailsDto.getModelId())
                    .sizeName(queryInspectionDetailsDto.getSizeName())
                    .id(queryInspectionDetailsDto.getProductInspectionId()).build());
            if (CollUtil.isEmpty(inspections)) {
                ObjectNode columns = JsonUtils.createJson();
                columns.put("modelId", queryInspectionDetailsDto.getModelId());
                columns.put("modelSize", queryInspectionDetailsDto.getSizeName());
                RestResult<Object> restResult = pdmModelSizeGroupClient.queryDetailByModelIdAndSize(columns.toString());
                if (!Objects.isNull(restResult) && Objects.equals(restResult.getCode(), ResultCode.SUCCESS.getValue())) {
                   return JsonUtils.parseArray(JsonUtils.toJsonString(restResult.getBody()), InspectionDetails.class);
                }
            } else {
                List<String> inspectionIds = inspections.stream().map(Inspection::getId).distinct().toList();
                queryInspectionDetailsDto.setProductInspectionIdList(inspectionIds);
            }
        }

        // 新增的查询
        if (StrUtil.isNotBlank(queryInspectionDetailsDto.getModelId())
                && StrUtil.isNotBlank(queryInspectionDetailsDto.getSizeName())
                && StrUtil.isBlank(queryInspectionDetailsDto.getProductInspectionId())) {
            ObjectNode columns = JsonUtils.createJson();
            columns.put("modelId", queryInspectionDetailsDto.getModelId());
            columns.put("modelSize", queryInspectionDetailsDto.getSizeName());
            RestResult<Object> restResult = pdmModelSizeGroupClient.queryDetailByModelIdAndSize(columns.toString());
            if (!Objects.isNull(restResult) && Objects.equals(restResult.getCode(), ResultCode.SUCCESS.getValue())) {
               return JsonUtils.parseArray(JsonUtils.toJsonString(restResult.getBody()), InspectionDetails.class);
            }
        }

        return biz.queryList(queryInspectionDetailsDto);
    }
}

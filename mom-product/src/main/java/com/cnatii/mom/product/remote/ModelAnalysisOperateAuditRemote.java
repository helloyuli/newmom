package com.cnatii.mom.product.remote;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisBiz;
import com.cnatii.mom.product.biz.ModelAnalysisOperateAuditBiz;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.mapper.ModelAnalysisOperateAuditMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 款式工序分析远程调用接口
 *
 * @author WangY
 * @date 2024/07/10
 */
@RestController
@RequestMapping("/remote/product_model_analysis_operate_audit")
@Slf4j
public class ModelAnalysisOperateAuditRemote {

    private final ModelAnalysisOperateAuditBiz modelAnalysisOperateAuditBiz;

    @Autowired
    public ModelAnalysisOperateAuditRemote(ModelAnalysisOperateAuditBiz modelAnalysisOperateAuditBiz) {
        this.modelAnalysisOperateAuditBiz = modelAnalysisOperateAuditBiz;
    }

    /**
     * 查询列表
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<ModelAnalysisOperateAuditViewDto> queryList(@RequestBody ModelAnalysisOperateAuditQueryDto queryDto){
        List<ModelAnalysisOperateAudit> operateAudits = modelAnalysisOperateAuditBiz.queryList(queryDto);
        return ModelAnalysisOperateAuditMapper.INSTANCE.entityList2ViewDtoList(operateAudits);
    }

    /**
     * 批量更新审核状态
     * @param auditModifyDtos
     */
    @PostMapping("/updateBatchAuditStatus")
    void updateBatchAuditStatus(@RequestBody List<ModelAnalysisOperateAuditModifyDto> auditModifyDtos){
        List<ModelAnalysisOperateAudit> operateAudits = BeanUtil.copyToList(auditModifyDtos, ModelAnalysisOperateAudit.class);
        modelAnalysisOperateAuditBiz.updateBatchById(operateAudits);
    }

}

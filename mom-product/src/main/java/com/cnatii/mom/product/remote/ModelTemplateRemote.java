package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.product.LendType;
import com.cnatii.mom.common.enums.product.TemplateStatusEnum;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.product.biz.ModelTemplateBiz;
import com.cnatii.mom.product.biz.ModelTemplateLendBiz;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.entity.ModelTemplateLend;
import com.cnatii.mom.product.mapper.ModelTemplateMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 模板远程调用类
 *
 * @author WangY
 * @date 2024/09/25
 */
@RestController
@RequestMapping("/remote/product_model_template")
public class ModelTemplateRemote {

    @Resource
    private ModelTemplateBiz templateBiz;

    @Resource
    private ModelTemplateLendBiz modelTemplateLendBiz;

    /**
     * 查询制版完成且尚未借出的列表记录
     *
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @PostMapping("/queryNotLendList")
    public List<ModelTemplateViewDto> queryNotLendList() {
        //待领用的记录
        List<ModelTemplate> modelTemplates = templateBiz.queryList(ModelTemplateQueryDto.builder().dataStatus(TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode()).build());
        if (CollUtil.isEmpty(modelTemplates)) {
            return null;
        }
        //筛选出领用的记录
        List<ModelTemplateLend> existLendList = modelTemplateLendBiz.queryList(ModelTemplateLendQueryDto.builder().lendType(LendType.LEND.getCode())
                .templateIdList(modelTemplates.stream().map(ModelTemplate::getId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(existLendList)) {
            List<String> existLendTemplateIdList = existLendList.stream().map(ModelTemplateLend::getTemplateId).distinct().toList();
            modelTemplates = modelTemplates.stream().filter(modelTemplate -> !existLendTemplateIdList.contains(modelTemplate.getId())).toList();
        }
        return ModelTemplateMapper.INSTANCE.entityList2ViewDtoList(modelTemplates);
    }
}

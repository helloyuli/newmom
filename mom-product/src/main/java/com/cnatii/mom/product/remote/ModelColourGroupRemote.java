package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupCopyDto;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.ModelColourGroupMapper;
import com.cnatii.mom.product.service.ModelColourGroupService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author hcy
 */
@RestController
@RequestMapping("/remote/productModelColourGroup")
public class ModelColourGroupRemote {

    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelColourGroupService modelColourGroupService;
    private final ModelBiz modelBiz;

    public ModelColourGroupRemote(ModelColourGroupBiz modelColourGroupBiz, ModelColourGroupService modelColourGroupService, ModelBiz modelBiz) {
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelColourGroupService = modelColourGroupService;
        this.modelBiz = modelBiz;
    }

    @PostMapping(value = "/queryList")
    public List<ModelColourGroupViewDto> queryList(@RequestBody ModelColourGroupQueryDto queryDto) {
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelColourGroups)) {
            return null;
        }

        List<ModelColourGroupViewDto> viewDtoArrayList = new ArrayList<>(modelColourGroups.size());
        for (ModelColourGroup modelColourGroup : modelColourGroups) {

            ModelColourGroupViewDto modelColourGroupViewDto = ModelColourGroupMapper.INSTANCE.entity2ViewDto(modelColourGroup);
            viewDtoArrayList.add(modelColourGroupViewDto);
        }

        return viewDtoArrayList;
    }


    /**
     * 按照条件查询款式色域
     *
     * @param queryDto 查询dto
     * @return 款式色域集合
     */
    @PostMapping("/queryModel")
    ModelColourGroupViewDto queryModel(@RequestBody ModelColourGroupQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getEqModelCode())) {
            Model model = modelBiz.queryByModel(ModelQueryDto.builder().eqModelCode(queryDto.getEqModelCode()).build());
            if (model == null) {
                throw new ServiceException("当前款号未查找到款式信息");
            }
            queryDto.setEqModelId(model.getId());
        }
        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(queryDto);
        return ModelColourGroupMapper.INSTANCE.entity2ViewDto(modelColourGroup);
    }


    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<ModelColourGroupModifyDto> queryDtoList) {
        List<ModelColourGroup> modelColourGroupList = ModelColourGroupMapper.INSTANCE.modifyDtoList2EntityList(queryDtoList);
        return modelColourGroupBiz.updateBatchById(modelColourGroupList);
    }

    /**
     * 按条件查询货号的主身布种
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryArticleNoIndexPartCode")
    Map<String, String> queryArticleNoIndexPartCode(@RequestBody ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }

    @PostMapping("/copyModelColourGroup")
    boolean copyModelColourGroup(@RequestBody ModelColourGroupCopyDto bomCopyDto) {
        modelColourGroupService.copyModelColourGroup(bomCopyDto);
        return true;
    }
}

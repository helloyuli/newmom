package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.common.enums.crop.MeteStatusEnum;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.ClassMeteBiz;
import com.cnatii.mom.crop.biz.CropInstructFormBiz;
import com.cnatii.mom.crop.entity.ClassMete;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.service.ClassMeteService;
import com.cnatii.mom.crop.vo.input.ClassMeteBatchPostVo;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪班组分配 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class ClassMeteServiceImpl implements ClassMeteService {

    private final ClassMeteBiz classMeteBiz;
    private final ProductModelClient productModelClient;
    private final AccountDeptClient accountDeptClient;
    private final CropInstructFormBiz cropInstructFormBiz;


    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean batchMete(ClassMeteBatchPostVo vo) {
        List<AccountDeptViewDto> list = accountDeptClient.getAll(AccountDeptQueryDto.builder().id(vo.getDeptId()).build());
        if (CollectionUtil.isEmpty(list)) {
            throw new ServiceException("不存在的部门");
        }
        Boolean bool = classMeteBiz.batchClassMete(vo.getIdList(), vo.getDeptId(), list.iterator().next().getName());
        if (bool) {
            // 修改裁剪任务表的是否分配字段
            List<ClassMete> classMeteList = classMeteBiz.queryList(ClassMeteQueryDto.builder().idList(vo.getIdList()).build());
            classMeteList.forEach(item -> {
                List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().productCropPlanId(item.getCropPlanId()).articleNo(item.getArticleNo()).build());
                if (CollUtil.isNotEmpty(instructFormList)) {
                    List<CropInstructForm> updateList = instructFormList.stream().map(i -> CropInstructForm.builder().id(i.getId()).isClassMete(Boolean.TRUE).build()).collect(Collectors.toList());
                    cropInstructFormBiz.updateBatchById(updateList);
                }
            });
        }
        return bool;
    }

    @Override
    public PageInfo<ClassMeteViewDto> queryClassMetePage(ClassMeteQueryDto queryDto) {
        List<ModelViewDto> modelList = null;
        // 筛选 款式id
        if (CommonStringUtils.isNotEmpty(queryDto.getStyleClassifyId()) || CommonStringUtils.isNotEmpty(queryDto.getStageDictionaryDetailCode())) {
            modelList = productModelClient.queryList(ModelQueryDto.builder().eqStyleClassifyId(queryDto.getStyleClassifyId()).eqStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode()).build());
            if (CollectionUtil.isEmpty(modelList)) {
                return null;
            }
            List<String> modelIdList = modelList.stream().map(ModelViewDto::getId).toList();
            queryDto.setModelIdList(modelIdList);
        }
        // 组装款式的信息
        PageInfo<ClassMeteViewDto> info = classMeteBiz.queryClassMetePage(queryDto);
        if (CollUtil.isEmpty(info.getList())) {
            return null;
        }
        List<ClassMeteViewDto> list = info.getList();
        list.forEach(i -> i.setStatusName(MeteStatusEnum.getNameByCode(i.getStatus())));
        if (CollectionUtil.isNotEmpty(list) && CollectionUtil.isEmpty(modelList)) {
            List<String> modelIdList = list.stream().map(ClassMeteViewDto::getModelId).toList();
            modelList = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(modelIdList).build());
        }
        if (CollectionUtil.isNotEmpty(modelList)) {
            Map<String, ModelViewDto> modelViewDtoMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
            list.forEach(i -> {
                ModelViewDto dto = modelViewDtoMap.get(i.getModelId());
                if (!Objects.isNull(dto)) {
                    i.setStyleClassifyName(dto.getStyleClassifyName());
                    i.setQuarterDictionaryDetailName(dto.getQuarterDictionaryDetailName());
                    i.setStageDictionaryDetailName(dto.getStageDictionaryDetailName());
                }
            });
        }
        info.setList(list);
        return info;
    }

}

package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.product.DispatchStatusEnum;
import com.cnatii.mom.common.product.dto.add.ModelDispatchAddDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelDispatchBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.entity.ModelDispatch;
import com.cnatii.mom.product.service.ModelDispatchService;
import com.cnatii.mom.product.service.ModelService;
import com.cnatii.mom.product.vo.input.ModelDispatchBatchPostVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetNewVo;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式信息-派工 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class ModelDispatchServiceImpl implements ModelDispatchService {

    private final ModelDispatchBiz dispatchBiz;
    private final ModelAnalysisProcessBiz analysisProcessBiz;
    private final DataProcessLibClient dataProcessLibClient;
    private final ModelService modelService;
    private final ModelBiz modelBiz;


    @Override
     public List<ModelProcessLibGetNewVo> queryListDispatch(String modelId) {
        List<ModelAnalysisProcess> processLibList = analysisProcessBiz.dispatchList(modelId, null);
        if (CollectionUtil.isEmpty(processLibList)) {
            return null;
        }
        //取出工序的详细数据
        List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder()
                .processCodeList(processLibList.stream().map(ModelAnalysisProcess::getProcessCode).toList()).build());
        if (CollUtil.isEmpty(processLibViewDtoList)){
            return null;
        }
        //取出已经派工的数据
        List<ModelDispatch> dispatchList = dispatchBiz.queryList(ModelDispatchQueryDto.builder().eqModelId(modelId).build());
        Map<String, ModelDispatch> dispatchMap = dispatchList.stream()
                .collect(Collectors.toMap(ModelDispatch::getProcessLibId, Function.identity()));
        return processLibViewDtoList.stream().map(i -> {
            ModelProcessLibGetNewVo viewNewDto = new ModelProcessLibGetNewVo();
            BeanUtils.copyProperties(i, viewNewDto);
            viewNewDto.setId(null);
            viewNewDto.setProcessLibId(i.getId());
            viewNewDto.setModelId(modelId);
            String userIds = dispatchMap.getOrDefault(i.getId(), new ModelDispatch()).getUserIds();
            String userNames = dispatchMap.getOrDefault(i.getId(), new ModelDispatch()).getUserNames();
            List<Map<String, Object>> userList = new ArrayList<>();
            if (CommonStringUtils.isNotEmpty(userIds)) {
                List<String> idList = Arrays.asList(userIds.split(","));
                viewNewDto.setUserIdList(idList);
                idList.forEach(j -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", j);
                    userList.add(map);
                });
            }
            if (CommonStringUtils.isNotEmpty(userNames)) {
                List<String> nameList = Arrays.asList(userNames.split(","));
                viewNewDto.setUserNameList(nameList);
                for (int j = 0; j < nameList.size(); j++) {
                    Map<String, Object> map = userList.get(j);
                    String name = nameList.get(j);
                    map.put("name", name);
                }
            }
            viewNewDto.setUserList(userList);
            return viewNewDto;
        }).toList();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean add(ModelDispatchBatchPostVo vo) {
        Model model = modelBiz.queryById(vo.getModelId());
        if (Objects.isNull(model)) {
            throw new ServiceException("不存在的款号");
        }
        //先删除已有数据在新增
        dispatchBiz.batchDeleteByModelId(vo.getModelId());
        List<ModelDispatchAddDto> list = vo.getDispatchUserVo().stream().map(i -> {
            ModelDispatchAddDto dto = new ModelDispatchAddDto();
            dto.setModelId(vo.getModelId());
            dto.setModelCode(model.getModelCode());
            dto.setProcessLibId(i.getProcessLibId());
            List<String> userIdList = i.getUserList().stream().map(AccountUserModifyDto::getId).toList();
            List<String> nameList = i.getUserList().stream().map(AccountUserModifyDto::getName).toList();
            dto.setUserIds(String.join(",", userIdList));
            dto.setUserNames(String.join(",", nameList));
            return dto;
        }).toList();
        return dispatchBiz.batchAdd(list);
    }

    @Override
    public PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto) {
        List<String> processLibIdList = null;
        //通过工段筛选
        if (CommonStringUtils.isNotEmpty(queryModelDto.getWorkshopId())) {
            List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder()
                    .eqWorkshop(queryModelDto.getWorkshopId()).build());
            if (CollectionUtil.isEmpty(processLibViewDtoList)) {
                return new PageInfo<>();
            }
            processLibIdList = processLibViewDtoList.stream().map(DataProcessLibViewDto::getId).toList();
        }

        //查询所有有工序的数据(只有有了工序数据，才会展示在线外派工列表里)
        List<ModelAnalysisProcess> processLibAllList = analysisProcessBiz.dispatchList(null, processLibIdList);
        if (CollectionUtil.isEmpty(processLibAllList)) {
            return null;
        }
        List<String> modelIdAllList = processLibAllList.stream().map(ModelAnalysisProcess::getModelId).toList();
        //查询有派工的工序数据
        List<ModelDispatch> processLibList = dispatchBiz.dispatchList(modelIdAllList, true);
        List<String> modelIdList = processLibList.stream().map(ModelDispatch::getModelId).toList();

        PageInfo<ModelViewDto> info = null;
        //如果是已派工
        if (DispatchStatusEnum.METED.getCode().equals(queryModelDto.getDispatchStatus())) {
            info = modelService.queryModelPage(queryModelDto.setIdList(modelIdList));
        } else if (DispatchStatusEnum.NO_METE.getCode().equals(queryModelDto.getDispatchStatus())) { //如果是未派工
            List<String> queryIdList = modelIdAllList.stream().filter(i -> !modelIdList.contains(i)).toList();
            info = modelService.queryModelPage(queryModelDto.setIdList(queryIdList));
        } else {
            info = modelService.queryModelPage(queryModelDto.setIdList(modelIdAllList));
        }
        if (Objects.isNull(info)) {
            return null;
        }
        info.getList().forEach(i -> {
            i.setDispatchStatus(DispatchStatusEnum.NO_METE.getCode());
            i.setDispatchStatusName(DispatchStatusEnum.NO_METE.getName());
            if (modelIdList.contains(i.getId())) {
                i.setDispatchStatus(DispatchStatusEnum.METED.getCode());
                i.setDispatchStatusName(DispatchStatusEnum.METED.getName());
            }
        });
        return info;
    }

}

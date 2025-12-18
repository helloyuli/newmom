package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.product.DispatchStatusEnum;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.client.RankProcessFlowClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.product.dto.add.ModelDispatchAddDto;
import com.cnatii.mom.common.product.dto.add.ModelDispatchHangerAddDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchHangerQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.biz.ModelDispatchBiz;
import com.cnatii.mom.product.biz.ModelDispatchHangerBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelDispatchHanger;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.service.ModelDispatchHangerService;
import com.cnatii.mom.product.vo.input.ModelDispatchBatchPostVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式信息-车缝派工 服务实现类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class ModelDispatchHangerServiceImpl implements ModelDispatchHangerService {

    private final ModelBiz modelBiz;
    private final ModelDispatchHangerBiz biz;
    private final ModelColourGroupBiz colourGroupBiz;

    @Resource
    private RankProcessFlowClient rankProcessFlowClient;
    @Resource
    private RankClient rankClient;
    @Resource
    private HangerLineClient lineClient;


    @Override
    public PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto) {
        List<Model> modelList = modelBiz.queryList(queryModelDto);
        if (CollectionUtil.isEmpty(modelList)) {
            return null;
        }
        List<String> modelIdList = modelList.stream().map(Model::getId).toList();
        List<ModelDispatchHanger> hangerList = biz.groupByArticleNo();
        List<String> articleNoList = hangerList.stream().map(ModelDispatchHanger::getArticleNo).distinct().toList();
        ModelColourGroupQueryDto queryDto = ModelColourGroupQueryDto.builder().modelIdList(modelIdList).mhColourArticleNo(queryModelDto.getArticleNo()).build();
        //如果是已派工
        if (DispatchStatusEnum.METED.getCode().equals(queryModelDto.getDispatchStatus())) {
            queryDto.setColourArticleNoList(articleNoList);
        } else if (DispatchStatusEnum.NO_METE.getCode().equals(queryModelDto.getDispatchStatus())) {
            //如果是未派工
            queryDto.setNeColourArticleNoList(articleNoList);
        }
        PageInfo<ModelColourGroupViewDto> info = colourGroupBiz.queryModelColourGroupPage(queryDto);
        if (Objects.isNull(info)|| CollectionUtil.isEmpty(info.getList())) {
            return null;
        }
        // 拿到款式信息
        List<Model> list = modelBiz.queryList(ModelQueryDto.builder().idList(info.getList().stream().map(ModelColourGroupViewDto::getModelId).toList()).build());
        Map<String, Model> modelMap = list.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        List<ModelViewDto> resultList = new ArrayList<>();
        info.getList().forEach(i -> {
            Model l = modelMap.getOrDefault(i.getModelId(), new Model());
            ModelViewDto dto = ModelMapper.INSTANCE.entity2ViewDto(l);
            dto.setArticleNo(i.getColourArticleNo());
            dto.setModelId(i.getModelId());
            dto.setDispatchStatus(DispatchStatusEnum.NO_METE.getCode());
            dto.setDispatchStatusName(DispatchStatusEnum.NO_METE.getName());
            if (articleNoList.contains(i.getColourArticleNo())) {
                dto.setDispatchStatus(DispatchStatusEnum.METED.getCode());
                dto.setDispatchStatusName(DispatchStatusEnum.METED.getName());
            }
            resultList.add(dto);
        });
        PageInfo<ModelViewDto> result = new PageInfo<>();
        BeanUtils.copyProperties(info, result);
        result.setList(resultList);
        return result;

    }

    @Override
    public List<ModelDispatchHangerViewDto> queryDetail(ModelDispatchHangerQueryDto queryDto) {
        if (CommonStringUtils.isEmpty(queryDto.getArticleNo()) || CommonStringUtils.isEmpty(queryDto.getLineId())) {
            throw new ServiceException("货号 or 产线id 不能为空");
        }
        List<RankViewDto> rankList = rankClient.queryList(RankQueryDto.builder().eqLineId(queryDto.getLineId()).eqArticleNo(queryDto.getArticleNo()).build());
        if (CollectionUtil.isEmpty(rankList)) {
            log.info("未查询到人机排位信息: lineId: {}, articleNo: {}", queryDto.getLineId(), queryDto.getArticleNo());
            throw new ServiceException("未查询到人机排位信息");
        }
        RankViewDto rank = rankList.iterator().next();
        RankProcessFlowQueryDto flowQueryDto = RankProcessFlowQueryDto.builder()
                .eqRankId(rank.getId())
                .lineType(LineType.OUT_LINE.getCode().byteValue())
                .build();
        flowQueryDto.setSortColumn("+sortNum");
        //1 先查出这个包 拥有的所有工序
        List<RankProcessFlowViewDto> processFlowList = rankProcessFlowClient.queryList(flowQueryDto);
        if (CollectionUtil.isEmpty(processFlowList)) {
             log.info("该包次的人机排位未配置线外工序: rankId: {}, articleNo: {}", rank.getId(), rank.getArticleNo());
            throw new ServiceException("未查询到包次对应的人机排位线外工序");
        }
        List<HangerLineViewDto> lineList = lineClient.queryList(HangerLineQueryDto.builder().id(rank.getLineId()).build());
        if (CollectionUtil.isEmpty(lineList)) {
            throw new ServiceException("产线id 不存在");
        }
        HangerLineViewDto lineViewDto = lineList.iterator().next();

        List<ModelDispatchHanger> list = biz.queryList(queryDto);
        Map<String, ModelDispatchHanger> dispatchHangerMap = null;
        if (CollectionUtil.isEmpty(list)) {
            dispatchHangerMap = new HashMap<>();
        } else {
            dispatchHangerMap = list.stream().collect(Collectors.toMap(ModelDispatchHanger::getProcessId, Function.identity()));
        }
        List<ModelDispatchHangerViewDto> result = new ArrayList<>();
        Map<String, ModelDispatchHanger> finalDispatchHangerMap = dispatchHangerMap;
        processFlowList.forEach(i -> {
            ModelDispatchHangerViewDto o = this.buildModelDispatchHangerViewDto(i);
            ModelDispatchHanger r = finalDispatchHangerMap.get(i.getProcessId());
            if (Objects.nonNull(r)) {
                this.buildModelDispatchHangerViewDto(o, r);
            }
            o.setDeptId(lineViewDto.getDeptId());
            result.add(o);
        });
        return result;
    }

    @Override
    public Boolean add(ModelDispatchBatchPostVo vo) {
        if (CommonStringUtils.isEmpty(vo.getArticleNo()) || CommonStringUtils.isEmpty(vo.getLineId())) {
            throw new ServiceException("货号 or 产线id 不能为空");
        }
        List<HangerLineViewDto> lineList = lineClient.queryList(HangerLineQueryDto.builder().id(vo.getLineId()).build());
        if (CollectionUtil.isEmpty(lineList)) {
            throw new ServiceException("产线id 不存在");
        }
        HangerLineViewDto lineViewDto = lineList.iterator().next();

        Model model = modelBiz.queryById(vo.getModelId());
        if (Objects.isNull(model)) {
            throw new ServiceException("不存在的款号");
        }
        //先删除已有数据在新增
        biz.batchDeleteBy(vo.getArticleNo(), vo.getLineId());
        List<ModelDispatchHangerAddDto> list = vo.getDispatchUserVo().stream().map(i -> {
            ModelDispatchHangerAddDto dto = new ModelDispatchHangerAddDto();
            dto.setModelId(model.getId());
            dto.setModelCode(model.getModelCode());
            dto.setArticleNo(vo.getArticleNo());
            dto.setLineId(vo.getLineId());
            dto.setLineName(lineViewDto.getLineName());
            dto.setProcessId(i.getProcessId());
            dto.setProcessCode(i.getProcessCode());
            dto.setProcessName(i.getProcessName());
            if (CollUtil.isNotEmpty(i.getUserList())) {
                List<String> userIdList = i.getUserList().stream().map(AccountUserModifyDto::getId).toList();
                List<String> nameList = i.getUserList().stream().map(AccountUserModifyDto::getName).toList();
                dto.setUserIds(String.join(",", userIdList));
                dto.setUserNames(String.join(",", nameList));
            }
            return dto;
        }).toList();
        return biz.batchAdd(list);
    }

    /**
     * 查询已派工的记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    @Override
    public List<ModelDispatchHangerViewDto> queryArticleList(ModelDispatchHangerQueryDto queryDto) {
        return biz.queryArticleList(queryDto);
    }

    /**
     * 拷贝调度信息
     *
     * @param addDto 添加dto
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    @Override
    public List<ModelDispatchHangerViewDto> copyDispatchHanger(ModelDispatchHangerAddDto addDto) {
        if (StrUtil.isBlank(addDto.getLineId())) {
            throw new CheckedException("请传递对应产线");
        }
        if (StrUtil.isBlank(addDto.getCopyArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
        if (CollUtil.isEmpty(addDto.getCurrentList())) {
            throw new CheckedException("当前派工记录不能为空");
        }
        List<ModelDispatchHanger> copyDispatchHanger = biz.queryList(ModelDispatchHangerQueryDto.builder().eqArticleNo(addDto.getCopyArticleNo()).lineId(addDto.getLineId()).build());
        if (CollUtil.isEmpty(copyDispatchHanger)) {
            throw new CheckedException("未查到复制货号的对应派工记录");
        }
        List<String> errorMsg = new ArrayList<>();
        //kv检查
        copyDispatchHanger.stream().collect(Collectors.groupingBy(ModelDispatchHanger::getProcessCode)).forEach((processCode, tmpList)->{
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                errorMsg.add(processCode);
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("复制货号"+addDto.getCopyArticleNo()+"以下工序代码存在重复："+String.join(",", errorMsg)+"，请检查");
        }
        //做拷贝的键值对
        Map<String, ModelDispatchHanger> copyDispatchMap = copyDispatchHanger.stream().collect(Collectors.toMap(ModelDispatchHanger::getProcessCode, Function.identity()));
        //写入派工人及名称
        for (ModelDispatchHangerViewDto current : addDto.getCurrentList()) {
            if (CollUtil.isNotEmpty(copyDispatchMap) && copyDispatchMap.containsKey(current.getProcessCode())) {
                ModelDispatchHanger copy = copyDispatchMap.get(current.getProcessCode());
                current.setUserIds(copy.getUserIds());
                current.setUserNames(copy.getUserNames());
                current.setUserIdList(Arrays.asList(copy.getUserIds().split(",")));
                current.setUserNameList(Arrays.asList(copy.getUserNames().split(",")));
                List<Map<String, Object>> tmpUserList = new ArrayList<>();
                if (CollUtil.isNotEmpty(current.getUserIdList())) {
                    for (int i = 0; i < current.getUserIdList().size(); i++) {
                        Map<String, Object> tmpUserMap = new HashMap<>();
                        tmpUserMap.put("id", current.getUserIdList().get(i));
                        tmpUserMap.put("name", current.getUserNameList().get(i));
                        tmpUserList.add(tmpUserMap);
                    }
                }
                current.setUserList(tmpUserList);
            }else {
                current.setUserIds(null);
                current.setUserNames(null);
                current.setUserIdList(null);
                current.setUserNameList(null);
                current.setUserList(null);
            }
        }

        return addDto.getCurrentList();
    }

    private ModelDispatchHangerViewDto buildModelDispatchHangerViewDto(RankProcessFlowViewDto  i) {
        ModelDispatchHangerViewDto o = new ModelDispatchHangerViewDto();
        o.setModelId(i.getModelId());
        o.setModelCode(i.getModelCode());
        o.setArticleNo(i.getArticleNo());
        o.setProcessId(i.getProcessId());
        o.setProcessCode(i.getProcessCode());
        o.setProcessName(i.getProcessName());
        return o;
    }

    private void buildModelDispatchHangerViewDto(ModelDispatchHangerViewDto o, ModelDispatchHanger  r) {
        o.setUserIds(r.getUserIds());
        o.setUserNames(r.getUserNames());
        o.setLineId(r.getLineId());
        o.setLineName(r.getLineName());
        List<Map<String, Object>> userList = new ArrayList<>();
        if (CommonStringUtils.isNotEmpty(r.getUserIds())) {
            List<String> idList = Arrays.asList(r.getUserIds().split(","));
            o.setUserIdList(idList);
            idList.forEach(j -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", j);
                userList.add(map);
            });
        }
        if (CommonStringUtils.isNotEmpty(r.getUserNames())) {
            List<String> nameList = Arrays.asList(r.getUserNames().split(","));
            o.setUserNameList(nameList);
            for (int j = 0; j < nameList.size(); j++) {
                Map<String, Object> map = userList.get(j);
                String name = nameList.get(j);
                map.put("name", name);
            }
        }
        o.setUserList(userList);
    }

}

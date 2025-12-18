package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.product.dto.add.LossAddDto;
import com.cnatii.mom.common.product.dto.add.LossesRuleAddDto;
import com.cnatii.mom.common.product.dto.modify.LossModifyDto;
import com.cnatii.mom.common.product.dto.modify.LossesRuleModifyDto;
import com.cnatii.mom.common.product.dto.query.LossQueryDto;
import com.cnatii.mom.common.product.dto.query.LossesRuleQueryDto;
import com.cnatii.mom.common.product.dto.view.LossViewDto;
import com.cnatii.mom.common.product.dto.view.LossesRuleViewDto;
import com.cnatii.mom.product.biz.LossBiz;
import com.cnatii.mom.product.biz.LossesRuleBiz;
import com.cnatii.mom.product.entity.Loss;
import com.cnatii.mom.product.entity.LossesRule;
import com.cnatii.mom.product.mapper.LossMapper;
import com.cnatii.mom.product.mapper.LossesRuleMapper;
import com.cnatii.mom.product.service.LossesRuleService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 面料采购损耗 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Service
public class LossesRuleServiceImpl implements LossesRuleService {

    private final LossesRuleBiz biz;

    private final LossBiz lossBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataBrandClient dataBrandClient;

    @Autowired
    public LossesRuleServiceImpl(LossesRuleBiz biz, LossBiz lossBiz) {
        this.biz = biz;
        this.lossBiz = lossBiz;
    }


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean add(LossesRuleAddDto addDto) {
        Set<String> brands = getBrands(addDto);
        Map<String, DataBrandViewDto> brandMap = new HashMap<>();
        List<DataBrandViewDto> brandList = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isNotEmpty(brandList)) {
            brandMap = brandList.stream().collect(Collectors.toMap(DataBrandViewDto::getId, Function.identity()));
        }
        // 针梭织数据字典
        Map<String, String> inReceiptTypeMap = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto
                        .builder()
                        .dictionaryCode(SelectDataSource.FABRIC_TYPE.getCode())
                        .build())
                .stream()
                .collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));


        List<LossesRule> lossesRules = biz.queryList(LossesRuleQueryDto.builder().eqRuleName(addDto.getRuleName()).delFlag(false).build());
        if (CollUtil.isNotEmpty(lossesRules)) {
            throw new ServiceException("规则名称已存在");
        }
        // 面料类型重复了 这个时候判断当前添加的品牌是否已经存在
        for (String brandName : addDto.getBrandIdList()) {
            if (brands.contains(brandName) && brandMap.containsKey(brandName)) {
                throw new ServiceException("品牌" + brandMap.get(brandName).getBrandName() + "已在" + inReceiptTypeMap.get(addDto.getFabricType()) + "存在,请勿重复添加");
            }
        }

        Set<String> brandNameSet = new HashSet<>();
        for (String brandName : addDto.getBrandIdList()) {
            if (!brandNameSet.add(brandName)) {
                throw new ServiceException("品牌不能重复");
            }
        }
        addDto.setBrandId(String.join(",", addDto.getBrandIdList()));

        // 损耗规则 新增后返回id
        String lossessRuleId = biz.addReturnId(addDto);

        if (StrUtil.isBlank(lossessRuleId)) {
            throw new ServiceException("新增失败");
        }

        Set<Integer> orderQuantityGtSet = new HashSet<>();
        List<LossAddDto> lossPostVoList = getLossAddDtoList(addDto, orderQuantityGtSet, lossessRuleId);

        return lossBiz.batchAdd(lossPostVoList);
    }

    private static List<LossAddDto> getLossAddDtoList(LossesRuleAddDto addDto, Set<Integer> orderQuantityGtSet, String lossessRuleId) {
        List<LossAddDto> lossPostVoList = addDto.getLossPostVoList();
        lossPostVoList.forEach(loss -> {
            if (loss.getOrderQuantityGt() == null) {
                throw new ServiceException("订单数量不能为空");
            }
            if (!orderQuantityGtSet.add(loss.getOrderQuantityGt())) {
                throw new ServiceException("订单数量" + loss.getOrderQuantityGt() + "不能重复");
            }
            if (loss.getLossValue() == null) {
                throw new ServiceException("损耗值不能为空");
            }
            loss.setLossesRuleId(lossessRuleId);
        });
        return lossPostVoList;
    }

    private Set<String> getBrands(LossesRuleAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getBrandIdList())) {
            throw new ServiceException("品牌不能为空");
        }
        List<LossesRule> lossesRuleList = biz.queryList(LossesRuleQueryDto.builder().eqFabricType(addDto.getFabricType()).delFlag(false).build());
        Set<String> brands = new HashSet<>();
        if (CollUtil.isNotEmpty(lossesRuleList)) {
            List<String> brandIdList = lossesRuleList.stream().map(LossesRule::getBrandId).filter(Objects::nonNull).toList();
            for (String brandId : brandIdList) {
                String[] split = brandId.split(",");
                brands.addAll(Arrays.asList(split));
            }
        }
        return brands;
    }

    /**
     * 采购损耗规则修改逻辑处理
     *
     * @param modifyDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(LossesRuleModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getBrandIdList())) {
            throw new ServiceException("品牌不能为空");
        }

        // 是否启用状态字段 数据值转换
        if (modifyDto.getActionStatus() != null) {
            modifyDto.setStatus(modifyDto.getActionStatus());
        }

        // 重复数据校验
        checkcode(modifyDto);
        modifyDto.setBrandId(String.join(",", modifyDto.getBrandIdList()));

        // 原有的损耗值明细
        List<Loss> losses = lossBiz.queryList(LossQueryDto.builder().eqLossesRuleId(modifyDto.getId()).delFlag(false).build());

        // 修改之后的损耗值明细
        List<LossModifyDto> lossPutVoList = modifyDto.getLossViewDtos();
        List<String> lossPutIds = lossPutVoList.stream().map(LossModifyDto::getId).toList();

        // 筛选出要删除的id
        List<Loss> deleteloss = losses.stream()
                .filter(e -> !lossPutIds.contains(e.getId()))
                .collect(Collectors.toList());

        if (CollUtil.isNotEmpty(deleteloss)) {
            lossBiz.batchDelete(deleteloss);
        }

        Boolean update = biz.update(modifyDto);
        if (!update) {
            throw new ServiceException("损耗规则更新失败");
        }

        Set<Integer> orderQuantityGtSet = new HashSet<>();
        modifyDto.getLossViewDtos().forEach(loss -> {
            if (loss.getOrderQuantityGt() == null) {
                throw new ServiceException("订单数量不能为空");
            }
            if (!orderQuantityGtSet.add(loss.getOrderQuantityGt())) {
                throw new ServiceException("订单数量" + loss.getOrderQuantityGt() + "不能重复");
            }
            // 编辑新增的损耗明细要关联 规则id
            if (loss.getId() == null) {
                loss.setLossesRuleId(modifyDto.getId());
            }
            if (loss.getLossValue() == null) {
                throw new ServiceException("损耗值不能为空");
            }
        });

        Boolean updatBoolean = lossBiz.batchUpdate(modifyDto.getLossViewDtos());
        if (!updatBoolean) {
            throw new ServiceException("损耗明细更新失败");
        }

        return Boolean.TRUE;
    }

    /**
     * 校验码
     *
     * @param modifyDto 修改dto
     * @author lifuhao
     * @date 2024/05/20 20:58:35
     */
    private void checkcode(LossesRuleModifyDto modifyDto) {
        List<LossesRule> lossesRuleList = biz.queryList(LossesRuleQueryDto.builder().eqFabricType(modifyDto.getFabricType()).delFlag(false).neId(modifyDto.getId()).build());
        Set<String> brands = new HashSet<>();
        if (CollUtil.isNotEmpty(lossesRuleList)) {
            List<String> brandIdList = lossesRuleList.stream().filter(s -> s.getBrandId() != null).map(LossesRule::getBrandId).collect(Collectors.toList());
            for (String brandId : brandIdList) {
                String[] split = brandId.split(",");
                for (int i = 0; i < split.length; i++) {
                    brands.add(split[i]);
                }
            }
        }

        Map<String, DataBrandViewDto> brandMap = new HashMap<>();
        List<DataBrandViewDto> brandList = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isNotEmpty(brandList)) {
            brandMap = brandList.stream().collect(Collectors.toMap(DataBrandViewDto::getId, Function.identity()));
        }
        // 针梭织数据字典
        Map<String, String> inReceiptTypeMap = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto
                        .builder()
                        .dictionaryCode(SelectDataSource.FABRIC_TYPE.getCode())
                        .build())
                .stream()
                .collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));


        List<LossesRule> lossesRules = biz.queryList(LossesRuleQueryDto.builder().eqRuleName(modifyDto.getRuleName()).neId(modifyDto.getId()).delFlag(false).build());
        if (CollUtil.isNotEmpty(lossesRules)) {
            throw new ServiceException("规则名称已存在");
        }
//        List<LossesRule> fabricType  = biz.queryList(LossesRuleQueryDto.builder().eqFabricType(modifyDto.getFabricType()).neId(modifyDto.getId()).delFlag(false).build());
//        if (CollUtil.isNotEmpty(fabricType)) {
//            throw new ServiceException("面料类型已存在");
//        }
        Set<String> brandNameSet = new HashSet<>();
        for (String brandName : modifyDto.getBrandIdList()) {
            if (!brandNameSet.add(brandName)) {
                throw new ServiceException("品牌不能重复");
            }
            if (!brands.add(brandName) && brandMap.containsKey(brandName)) {
                throw new ServiceException("品牌" + brandMap.get(brandName).getBrandName() + "已在" + inReceiptTypeMap.get(modifyDto.getFabricType()) + "存在,请勿重复添加");
            }

        }
    }

    /**
     * 采购损耗规则查询逻辑处理
     *
     * @param queryLossesRuleDto
     * @return
     */
    @Override
    public PageInfo<LossesRuleViewDto> queryLossesRulePage(LossesRuleQueryDto queryLossesRuleDto) {

        PageInfo<LossesRuleViewDto> lossesRuleViewDtoPageInfo = biz.queryLossesRulePage(queryLossesRuleDto.setDelFlag(false));

        if (Objects.isNull(lossesRuleViewDtoPageInfo)) {
            return null;
        }

        // 针梭织数据字典
        Map<String, String> inReceiptTypeMap = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto
                        .builder()
                        .dictionaryCode(SelectDataSource.FABRIC_TYPE.getCode())
                        .build())
                .stream()
                .collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));

        // 损耗明细
        List<String> lossesRuleIds = lossesRuleViewDtoPageInfo.getList()
                .stream().map(LossesRuleViewDto::getId).collect(Collectors.toList());

        // 损耗明细封装成map
        Map<String, List<Loss>> lossesMap = lossBiz
                .queryList(LossQueryDto.builder().lossesRuleIdList(lossesRuleIds).delFlag(false).build())
                .stream().collect(Collectors.groupingBy(Loss::getLossesRuleId));

        //品牌键值对
        Map<String, DataBrandViewDto> brandMap = new HashMap<>();
        List<DataBrandViewDto> brandList = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isNotEmpty(brandList)) {
            brandMap = brandList.stream().collect(Collectors.toMap(DataBrandViewDto::getId, Function.identity()));
        }

        //前端 是否可编辑限制
        Map<String, Boolean> orderQuantityGtCellConfigMap = new HashMap<>();
        orderQuantityGtCellConfigMap.put("disabled", Boolean.TRUE);
        Map<String, DataBrandViewDto> finalBrandMap = brandMap;
        lossesRuleViewDtoPageInfo.getList().forEach(lossesRuleViewDto -> {
            // 品牌名称拆分 保存到list给前端
            if (StrUtil.isNotBlank(lossesRuleViewDto.getBrandId())) {
                lossesRuleViewDto.setBrandIdList(Arrays.asList(lossesRuleViewDto.getBrandId().split(",")));
            }
            List<String> brandNameList = new ArrayList<>();
            if (CollUtil.isNotEmpty(lossesRuleViewDto.getBrandIdList())) {
                for (String s : lossesRuleViewDto.getBrandIdList()) {
                    if (finalBrandMap.containsKey(s)) {
                        brandNameList.add(finalBrandMap.get(s).getBrandName());
                    }
                }
            }
            if (CollUtil.isNotEmpty(brandNameList)) {
                lossesRuleViewDto.setBrandName(String.join(",", brandNameList));
            }

            // 面料类型中文名称赋值
            if (inReceiptTypeMap.containsKey(lossesRuleViewDto.getFabricType())) {
                lossesRuleViewDto.setFabricTypeName(inReceiptTypeMap.get(lossesRuleViewDto.getFabricType()));
            }

            // 损耗明细数据处理
            if (lossesMap.containsKey(lossesRuleViewDto.getId())) {
                List<Loss> losses = lossesMap.get(lossesRuleViewDto.getId());

                // 根据损耗明细订单数进行正序排序
                List<Loss> sortedLosses = losses.stream()
                        .sorted(Comparator.comparing(Loss::getOrderQuantityGt))
                        .collect(Collectors.toList());

                //组装返回前端
                StringBuffer lossRule = new StringBuffer();
                if (CollUtil.isNotEmpty(sortedLosses)) {
                    loadLossRule(sortedLosses, lossRule);
                }
                lossesRuleViewDto.setLossRule(lossRule.toString());


                PageInfo<Loss> srcPageInfo = new PageInfo<>(losses);
                PageInfo<LossViewDto> lossViewDtoPageInfo = LossMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);

                // 前端是否可编辑限制 订单数为0的禁止编辑
                if (lossViewDtoPageInfo != null) {
                    for (LossViewDto lossViewDto : lossViewDtoPageInfo.getList()) {
                        if (lossViewDto.getOrderQuantityGt().equals(0)) {
                            lossViewDto.setOrderQuantityGt_cellConfig(orderQuantityGtCellConfigMap);
                            lossViewDto.setBtnsStatus(0);
                        } else {
                            lossViewDto.setBtnsStatus(1);
                        }
                    }
                    lossesRuleViewDto.setLossViewDtos(lossViewDtoPageInfo.getList().stream().sorted(Comparator.comparing(LossViewDto::getOrderQuantityGt)).collect(Collectors.toList()));
                }


            }
        });

        return lossesRuleViewDtoPageInfo;
    }

    /**
     * 采购损耗规则列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LossesRuleViewDto}>
     */
    @Override
    public List<LossesRuleViewDto> queryList(LossesRuleQueryDto queryDto) {

        List<LossesRule> lossesRules = biz.queryList(queryDto);
        if (CollUtil.isEmpty(lossesRules)) {
            return null;
        }
        List<LossesRuleViewDto> list = LossesRuleMapper.INSTANCE.entityList2ViewDtoList(lossesRules);
        initListResult(list);
        return list;
    }

    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initListResult(List<LossesRuleViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {
            List<String> idList = list.stream().map(LossesRuleViewDto::getId).toList();
            Map<String, List<Loss>> lossMap = null;
            List<Loss> losses = lossBiz.queryList(LossQueryDto.builder().lossesRuleIdList(idList).build());
            if (CollUtil.isNotEmpty(losses)) {
                lossMap = losses.stream().collect(Collectors.groupingBy(Loss::getLossesRuleId));
            }

            for (LossesRuleViewDto lossesRuleViewDto : list) {
                if (CollUtil.isNotEmpty(lossMap)) {
                    List<Loss> lossList = lossMap.get(lossesRuleViewDto.getId());
                    if (CollUtil.isNotEmpty(lossList)) {
                        lossesRuleViewDto.setLossViewDtos(LossMapper.INSTANCE.entityList2ViewDtoList(lossList));
                    }
                }
            }
        }
    }


    /**
     * 排序并提取耗损规则
     *
     * @param sortedLosses
     * @param lossRule
     */
    private static void loadLossRule(List<Loss> sortedLosses, StringBuffer lossRule) {
        for (int i = 0; i < sortedLosses.size(); i++) {
            if (i + 1 == sortedLosses.size()) {
                lossRule.append(sortedLosses.get(i).getOrderQuantityGt()).append("<订单数").append(",");
                lossRule.append("损耗为").append(sortedLosses.get(i).getLossValue().stripTrailingZeros().toPlainString()).append(";");
            } else {
                lossRule.append(sortedLosses.get(i).getOrderQuantityGt()).append("<订单数<=").append(sortedLosses.get(i + 1).getOrderQuantityGt()).append(",");
                lossRule.append("损耗为").append(sortedLosses.get(i).getLossValue().stripTrailingZeros().toPlainString()).append(";");
            }
        }
    }
}

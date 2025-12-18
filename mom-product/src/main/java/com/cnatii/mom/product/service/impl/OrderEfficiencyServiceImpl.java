package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.product.dto.add.OrderEfficiencyAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderEfficiencyModifyDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderEfficiencyQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderEfficiencyViewDto;
import com.cnatii.mom.product.biz.OrderEfficiencyBiz;
import com.cnatii.mom.product.entity.OrderEfficiency;
import com.cnatii.mom.product.mapper.OrderEfficiencyMapper;
import com.cnatii.mom.product.mapper.TeamPositioningMapper;
import com.cnatii.mom.product.service.OrderEfficiencyService;
import com.cnatii.mom.product.vo.input.OrderEfficiencyPutVo;
import jakarta.annotation.Resource;
import joptsimple.internal.Strings;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 订单时效信息 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class OrderEfficiencyServiceImpl implements OrderEfficiencyService {

    private  final OrderEfficiencyBiz biz;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    public OrderEfficiencyServiceImpl(OrderEfficiencyBiz biz) {
        this.biz = biz;
    }

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 17:24:09
     */
    @Override
    public Boolean add(OrderEfficiencyAddDto addDto) {
        return biz.add(addDto);
    }

    /**
     * 批量修改
     *
     * @param putVos 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/24 19:05:45
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchUpdate(List<OrderEfficiencyPutVo> putVos) {

        if (CollUtil.isEmpty(putVos)){
            return Boolean.FALSE;
        }
        List<DataStyleClassifyViewDto> dataStyleClassifyViewDtos = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().build());
        Map<String, String> styleClassIfyNameMap = dataStyleClassifyViewDtos.stream().collect(Collectors.toMap(m -> m.getId(), m -> m.getName()));

        Set<String> styleClassifyIds = new HashSet<>();
        Map<String, List<OrderEfficiencyPutVo>> styleClassifyTypeGroup = putVos.stream().collect(Collectors.groupingBy(OrderEfficiencyPutVo::getStyleClassifyType));
        styleClassifyTypeGroup.forEach((k, v) -> {
            for (String s : v.get(0).getDataStyleClassifyIdList()) {
                if (!styleClassifyIds.add(s)){
                    if (styleClassIfyNameMap.containsKey(s)){
                        throw new ServiceException("款式品类："+styleClassIfyNameMap.get(s)+" 不能重复");
                    }else {
                        throw new ServiceException("款式品类不能重复 请检查");
                    }
                }
            }
        });



        for (OrderEfficiencyPutVo putVo : putVos) {
            initData(putVo);
        }

        List<OrderEfficiency> modifyDtos = OrderEfficiencyMapper.INSTANCE.putVoList2DtoList(putVos);
        if (CollUtil.isEmpty(modifyDtos)) {
            return Boolean.FALSE;
        }
        // 验证参数
        verification(modifyDtos);


        // 查询已存在的订单时效信息
        List<OrderEfficiency> orderEfficiencies = biz.queryList(OrderEfficiencyQueryDto.builder().eqTeamPositioningId(modifyDtos.get(0).getTeamPositioningId()).build());

        // 之前不存在全部做新增
        if (CollUtil.isEmpty(orderEfficiencies)){
            List<OrderEfficiencyAddDto> addOrderEfficiencyDtoList = getAddDtoList(modifyDtos);
            return biz.batchAdd(addOrderEfficiencyDtoList);
        }

        // 找出需要删除的订单时效信息
        List<String> effectIds = modifyDtos.stream().map(OrderEfficiency::getId).collect(Collectors.toList());
        List<OrderEfficiency> orderEfficiencyDeleteList = orderEfficiencies
                .stream()
                .filter(o -> !effectIds.contains(o.getId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(orderEfficiencyDeleteList)) {
            biz.batchDelete(orderEfficiencyDeleteList.stream().map(OrderEfficiency::getId).collect(Collectors.toList()));
        }

        // 找出需要修改的订单时效信息
        List<OrderEfficiency> orderEfficiencyModifyDtosUpdateList = modifyDtos.stream().filter(o -> StrUtil.isNotBlank(o.getId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(orderEfficiencyModifyDtosUpdateList)) {
            // 修改
            biz.updateBatchById(orderEfficiencyModifyDtosUpdateList);
        }


        // 找出需要新增的订单时效信息
        List<OrderEfficiency> orderEfficiencyList = modifyDtos.stream().filter(o -> StrUtil.isBlank(o.getId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(orderEfficiencyList)){
            List<OrderEfficiencyAddDto> orderEfficiencyModifyDtosAddList = OrderEfficiencyMapper.INSTANCE.entityList2DtoList(orderEfficiencyList);
            for (OrderEfficiencyAddDto orderEfficiencyAddDto : orderEfficiencyModifyDtosAddList) {
                orderEfficiencyAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
            }
            biz.batchAdd(orderEfficiencyModifyDtosAddList);
        }


        return Boolean.TRUE;
    }

    private static List<OrderEfficiencyAddDto> getAddDtoList(List<OrderEfficiency> modifyDtos) {
        List<OrderEfficiencyAddDto> addOrderEfficiencyDtoList = new ArrayList<>();
        for (OrderEfficiency modifyDto : modifyDtos) {
            OrderEfficiencyAddDto addDto = new OrderEfficiencyAddDto();
            addDto.setTenantId(TenantEnum.CHANGTING.getCode());
            addDto.setTeamPositioningId(modifyDto.getTeamPositioningId());
            addDto.setOrderQuantity(modifyDto.getOrderQuantity());
            addDto.setTenHoursEfficiency(modifyDto.getTenHoursEfficiency());
            addDto.setDataStyleClassifyId(modifyDto.getDataStyleClassifyId());
            addDto.setFrontEndParameters(modifyDto.getFrontEndParameters());
            addDto.setLineId(modifyDto.getLineId());
            addOrderEfficiencyDtoList.add(addDto);
        }
        return addOrderEfficiencyDtoList;
    }

    private static void initData(OrderEfficiencyPutVo putVo) {
        if (CollUtil.isNotEmpty(putVo.getDataStyleClassifyIdList())){
            // 通用数据分类，转换为ALL
            if(putVo.getDataStyleClassifyIdList().get(0).equals("通用")){
                putVo.setDataStyleClassifyId("ALL");
            }else {
                String dataStyleClassifyIdStr = CommonStringUtils.join(putVo.getDataStyleClassifyIdList(), ",");
                putVo.setDataStyleClassifyId(dataStyleClassifyIdStr);
            }
        }

        List<String> frontEndParameters = new ArrayList<>();
        if (StrUtil.isNotBlank(putVo.getBtnStatus())){
            frontEndParameters.add(putVo.getBtnStatus());
        }
        if (StrUtil.isNotBlank(putVo.getKey())){
            frontEndParameters.add(putVo.getKey());
        }
        if (StrUtil.isNotBlank(putVo.getStyleClassifyType())){
            frontEndParameters.add(putVo.getStyleClassifyType());
        }
        if (putVo.getRowSelection_cellConfig()!=null){
            Map<String, Object> rowSelectionCellConfig = putVo.getRowSelection_cellConfig();
            if (rowSelectionCellConfig.containsKey("rowSpan")){
                frontEndParameters.add(rowSelectionCellConfig.get("rowSpan").toString());
            }
        }
        putVo.setFrontEndParameters(Strings.join(frontEndParameters,","));
    }

    /**
     * 查询列表
     *
     * @param queryOrderEfficiencyDto 查询订单效率dto
     * @return {@link List }<{@link OrderEfficiency }>
     * @author lifuhao
     * @date 2024/05/31 19:44:51
     */
    @Override
    public List<OrderEfficiencyViewDto> queryList(OrderEfficiencyQueryDto queryOrderEfficiencyDto) {
        List<OrderEfficiency> orderEfficiencies = biz.queryList(queryOrderEfficiencyDto);
        List<OrderEfficiencyViewDto> orderEfficiencyViewDtos = OrderEfficiencyMapper.INSTANCE.entityList2ViewDtoList(orderEfficiencies);
        if (CollUtil.isNotEmpty(orderEfficiencyViewDtos)){
            for (OrderEfficiencyViewDto orderEfficiencyViewDto : orderEfficiencyViewDtos) {

                if ("ALL".equals(orderEfficiencyViewDto.getDataStyleClassifyId())){
                    orderEfficiencyViewDto.setDataStyleClassifyIdList(Arrays.asList("通用"));
                }else {
                    orderEfficiencyViewDto.setDataStyleClassifyIdList(Arrays.asList(orderEfficiencyViewDto.getDataStyleClassifyId().split(",")));
                }

                if (orderEfficiencyViewDto.getOrderQuantity() == 0){
                    orderEfficiencyViewDto.setOrderQuantityEdit(Boolean.TRUE);
                }


                // 解析前端配置参数回显
                if (StrUtil.isNotEmpty(orderEfficiencyViewDto.getFrontEndParameters())){
                    String[] orderEfficiencyFrontEndParameters = orderEfficiencyViewDto.getFrontEndParameters().split(",");
                    String btnStatus = orderEfficiencyFrontEndParameters[0];
                    String key = orderEfficiencyFrontEndParameters[1];
                    String styleClassifyType = orderEfficiencyFrontEndParameters[2];
                    String rowSelection_cellConfig = orderEfficiencyFrontEndParameters[3];

                    orderEfficiencyViewDto.setBtnStatus(btnStatus);
                    orderEfficiencyViewDto.setKey(key);
                    orderEfficiencyViewDto.setStyleClassifyType(styleClassifyType);
                    if (rowSelection_cellConfig != null){
                        Map<String, Object> rowSelectionCellConfigMap = new HashMap<>();
                        rowSelectionCellConfigMap.put("rowSpan", Integer.parseInt(rowSelection_cellConfig));
                        orderEfficiencyViewDto.setRowSelection_cellConfig(rowSelectionCellConfigMap);
                    }

                    // 通用品类
                    if (!"ALL".equals(orderEfficiencyViewDto.getDataStyleClassifyId())){
                        orderEfficiencyViewDto.setValueType("select");
                        orderEfficiencyViewDto.setStyleType("2");
                    }else {
                        orderEfficiencyViewDto.setStyleType("1");
                    }
                }


            }
            // 排序
           return orderEfficiencyViewDtos.stream().sorted(Comparator.comparing(o -> Integer.parseInt(o.getKey()))).collect(Collectors.toList());
        }

        return orderEfficiencyViewDtos;
    }

    /**
     * 验证
     *
     * @param modifyDtos dto
     * @author lifuhao
     * @date 2024/05/24 19:17:20
     */
    private static void verification(List<OrderEfficiency> modifyDtos) {
        Set<String> quantities = new HashSet<>();

        for (OrderEfficiency modifyDto : modifyDtos) {
            if (modifyDto.getOrderQuantity() == null) {
                throw new ServiceException("订单数量不能为空");
            }
            if (modifyDto.getTenHoursEfficiency() == null) {
                throw new ServiceException("计划效率不能为空");
            }
            if (!quantities.add(modifyDto.getDataStyleClassifyId()+modifyDto.getOrderQuantity())) {
                throw new ServiceException("款式品类相同的订单数量不能重复");
            }
            if (modifyDto.getOrderQuantity().compareTo(0) < 0) {
                throw new ServiceException("订单数量不能小于0");
            }
        }
    }
}

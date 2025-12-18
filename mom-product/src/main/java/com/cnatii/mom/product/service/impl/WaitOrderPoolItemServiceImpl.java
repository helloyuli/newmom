package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.ProduceWaitOrderStatus;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolItemModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolItemQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolItemViewDto;
import com.cnatii.mom.product.biz.WaitOrderPoolBiz;
import com.cnatii.mom.product.biz.WaitOrderPoolItemBiz;
import com.cnatii.mom.product.entity.WaitOrderPool;
import com.cnatii.mom.product.entity.WaitOrderPoolItem;
import com.cnatii.mom.product.mapper.WaitOrderPoolItemMapper;
import com.cnatii.mom.product.service.WaitOrderPoolItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * <p>
 * 待排产订单池订单明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class WaitOrderPoolItemServiceImpl implements WaitOrderPoolItemService {

    private final WaitOrderPoolBiz waitOrderPoolBiz;
    private final WaitOrderPoolItemBiz waitOrderPoolItemBiz;

    //更新数据(新增或修改)
    @Override
    public Boolean updateItem(WaitOrderPoolItemModifyDto modifyDto) {

        WaitOrderPoolItem waitOrderPoolItem = waitOrderPoolItemBiz.queryById(modifyDto.getId());
        if (!waitOrderPoolItem.getProduceStatus().equals(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode())){
            throw new ServiceException("非待排订单不可更新数据");
        }
        Boolean updateFlg = waitOrderPoolItemBiz.update(modifyDto);

        if (updateFlg){
            WaitOrderPoolItemQueryDto queryDto = WaitOrderPoolItemQueryDto.builder().waitOrderPoolId(waitOrderPoolItem.getWaitOrderPoolId()).build();
            queryDto.setSortColumn("+orderDeliveryTime");
            List<WaitOrderPoolItem> orderPoolItems = waitOrderPoolItemBiz.queryList(queryDto);

            LocalDate firstOrderDeliveryTime = orderPoolItems.get(0).getOrderDeliveryTime();
            LocalDate lastOrderDeliveryTime = orderPoolItems.get(orderPoolItems.size() -1).getOrderDeliveryTime();

            WaitOrderPool waitOrderPool = WaitOrderPool.builder().id(waitOrderPoolItem.getWaitOrderPoolId()).firstOrderDeliveryTime(firstOrderDeliveryTime).lastOrderDeliveryTime(lastOrderDeliveryTime).build();
            waitOrderPoolBiz.updateById(waitOrderPool);
        }

        return updateFlg;
    }


    /**
     * 查询拆分合并订单的交期列表
     * @param itemQueryDto
     * @return
     */
    @Override
    public List<WaitOrderPoolItemViewDto> querySplitDeliveryTimeList(WaitOrderPoolItemQueryDto itemQueryDto) {

        if (StrUtil.isBlank(itemQueryDto.getWaitOrderPoolId())){
            throw new ServiceException("待排订单主键数据未传");
        }


//        WaitOrderPoolItem waitOrderPoolItem = waitOrderPoolItemBiz.queryById(itemQueryDto.getWaitOrderPoolItemId());
//        String waitOrderPoolId = waitOrderPoolItem.getWaitOrderPoolId();

        WaitOrderPoolItemQueryDto poolItemQueryDto = WaitOrderPoolItemQueryDto.builder().build();
        poolItemQueryDto.setWaitOrderPoolId(itemQueryDto.getWaitOrderPoolId());
//        poolItemQueryDto.setOrderDeliveryTimeExist(Boolean.TRUE);
        poolItemQueryDto.setSortColumn("+orderDeliveryTime");
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(poolItemQueryDto);
        if (CollUtil.isEmpty(waitOrderPoolItems)){
            throw new ServiceException("查询不到订单明细数据");
        }
        List<WaitOrderPoolItem> filterItemList = waitOrderPoolItems.stream().filter(f -> f.getOrderDeliveryTime() == null).toList();
        if (CollUtil.isNotEmpty(filterItemList)){
            throw new ServiceException("需要全部设置订单交期数据");
        }

        //给前端返回勾选状态、和第一行置灰状态
        List<WaitOrderPoolItemViewDto> orderPoolItemViewDtos = WaitOrderPoolItemMapper.INSTANCE.entityList2ViewDtoList(waitOrderPoolItems);
        orderPoolItemViewDtos.forEach(f ->{
            f.setSelectStatus(Boolean.TRUE);
            f.setHideUsedStatus(Boolean.FALSE);
        });

        orderPoolItemViewDtos.iterator().next().setHideUsedStatus(Boolean.TRUE);
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("disabled", Boolean.TRUE);

        orderPoolItemViewDtos.iterator().next().setSelectStatus_cellConfig(tmpObj);

        return orderPoolItemViewDtos;
    }

    @Override
    public Boolean splitDeliveryTime(List<WaitOrderPoolItemModifyDto> modifyDtoList) {


        //赛选出需要拆分的  索引列表
        List<Integer> indexList = new ArrayList<>();
        for (int i = 0; i < modifyDtoList.size(); i++) {
            WaitOrderPoolItemModifyDto itemModifyDto = modifyDtoList.get(i);
            if (itemModifyDto.getSelectStatus() == null || !itemModifyDto.getSelectStatus()){
                indexList.add(i);
            }
        }

        //校验是否有未勾选的数据
        if (CollUtil.isEmpty(indexList)){
            throw new ServiceException("当前没有未勾选的订单");
        }

        //最后截取长度的索引,后面要做截取数据
        indexList.add(modifyDtoList.size());


        //查询第一条原始的合并订单数据
        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(modifyDtoList.iterator().next().getWaitOrderPoolId());

        //按照索引截取对应的区间来合并数据
        int fromIndex = 0;
        for (Integer toIndex : indexList) {

            List<WaitOrderPoolItemModifyDto> subList = modifyDtoList.subList(fromIndex, toIndex);
            //订单总数重新赋值
            int totalOrderNum = subList.stream().mapToInt(WaitOrderPoolItemModifyDto::getOrderNum).sum();
            subList.forEach(f-> f.setTotalOrderNum(totalOrderNum));
            List<WaitOrderPoolItem> itemList = BeanUtil.copyToList(subList, WaitOrderPoolItem.class);


            //截取对应的区间    因为勾选状态毫无规律可言,只能根据索引来判断（只需要更新的数据）
            if (fromIndex == 0){
                //更新订单总数
                WaitOrderPool orderPool = waitOrderPool.setTotalOrderNum(totalOrderNum);
                List<String> waitOrderPoolItemIdList = itemList.stream().map(WaitOrderPoolItem::getId).toList();
                List<String> deleteWaitOrderPoolItemIdList = modifyDtoList.stream().filter(f -> !waitOrderPoolItemIdList.contains(f.getId())).map(WaitOrderPoolItemModifyDto::getId).toList();


                waitOrderPoolBiz.updateById(orderPool);
                waitOrderPoolItemBiz.updateBatchById(itemList);
                waitOrderPoolItemBiz.removeBatchByIds(deleteWaitOrderPoolItemIdList);

                fromIndex = toIndex;
                continue;
            }
            fromIndex = toIndex;


            //拆分之后需要 新增数据()
            WaitOrderPool newOrderPool = WaitOrderPool.builder().build();
            BeanUtil.copyProperties(waitOrderPool,newOrderPool);
            newOrderPool.setTotalOrderNum(totalOrderNum);
            newOrderPool.setWaitOrderPoolIdJoint("");
            newOrderPool.setStageDictionaryDetailNameJoint("");
            newOrderPool.setId(IdUtil.getSnowflakeNextIdStr());

            //更新绑定id
            itemList.forEach(f -> {
                f.setWaitOrderPoolId(newOrderPool.getId());
                f.setId(null);
            });
            waitOrderPoolBiz.save(newOrderPool);
            waitOrderPoolItemBiz.saveBatch(itemList);
        }

        //拆合交期删除原先的合并订单id
        String waitOrderPoolIdJoint = waitOrderPool.getWaitOrderPoolIdJoint();
        if (StrUtil.isNotBlank(waitOrderPoolIdJoint)){
            List<String> mergeWtaitOrderPoolIdJoint = Arrays.stream(waitOrderPoolIdJoint.split(",")).toList();
            waitOrderPoolBiz.removeBatchByIds(mergeWtaitOrderPoolIdJoint);
            waitOrderPool.setWaitOrderPoolIdJoint("");
            waitOrderPool.setStageDictionaryDetailNameJoint("");
            waitOrderPoolBiz.updateById(waitOrderPool);
        }

        return true;
    }


    /**
     * 更新待排产订单SAH
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateSah(WaitOrderPoolItemModifyDto modifyDto) {
        if (modifyDto.getSah() == null || modifyDto.getSah().compareTo(BigDecimal.ZERO) == 0){
            throw new ServiceException("SAH不能等于null或者0");
        }

        WaitOrderPoolItem waitOrderPoolItem = waitOrderPoolItemBiz.queryById(modifyDto.getId());

        List<WaitOrderPoolItem> orderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolId(waitOrderPoolItem.getWaitOrderPoolId()).build());
        orderPoolItems.forEach(f -> f.setSah(modifyDto.getSah()));

        waitOrderPoolBiz.updateById(WaitOrderPool.builder().id(waitOrderPoolItem.getWaitOrderPoolId()).sah(modifyDto.getSah()).build());
        waitOrderPoolItemBiz.updateBatchById(orderPoolItems);

        return true;
    }


}

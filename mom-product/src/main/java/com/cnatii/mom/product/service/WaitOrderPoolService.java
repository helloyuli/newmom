package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.WaitOrderPoolAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolItemViewDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolViewDto;
import com.cnatii.mom.product.entity.WaitOrderPool;
import com.cnatii.mom.product.vo.output.WaitOrderPoolItemGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 待排产订单池主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
public interface WaitOrderPoolService {

    /**
     * 销售订单写入待排订单池表
     * @param orderIdList
     * @return
     */
    boolean syncWaitOrderPoolByOrderIdList(List<String> orderIdList);

    /**
     * 待排产订单池
     * @param poolQueryDto
     * @return
     */
    List<WaitOrderPoolItemGetVo>  waitOrderPoolList(WaitOrderPoolQueryDto poolQueryDto);

    /**
     * 绑定订单查询可绑定的数据(待排查、计划中)
     * @param poolQueryDto
     * @return
     */
    List<WaitOrderPool> queryOrderApproveBindList(WaitOrderPoolQueryDto poolQueryDto);

    /**
     * 待排订单池预下单与其他订单绑定
     * @param orderPoolAddDto
     * @return
     */
    Boolean bindOrderPool(WaitOrderPoolModifyDto modifyDto);


    /**
     * 合并待排订单的数据(待排查、计划中)
     * @param poolQueryDto
     * @return
     */
    List<WaitOrderPool>  queryMergeOrderPoolBindList(WaitOrderPoolQueryDto poolQueryDto);

    /**
     * 合并待排订单
     * @param modifyDto
     * @return
     */
    Boolean mergeOrderPool(WaitOrderPoolModifyDto modifyDto);


    /**
     * 解除绑定
     * @param modifyDto
     * @return
     */
    Boolean secureBindOrderPool(WaitOrderPoolModifyDto modifyDto);



    /**
     * 待排查订单-预排产主计划
     * @param itemViewDtos
     * @return
     */
    Boolean beforehandScheduling(List<String> waitOrderPoolItemIdList);

    /**
     * 拆分合并待排订单列表
     * @param waitOrderPoolQueryDto
     * @return
     */
    List<WaitOrderPool> splitMergeOrderList(WaitOrderPoolQueryDto waitOrderPoolQueryDto);

    /**
     * 拆分合并待排订单
     * @param modifyDto
     * @return
     */
    Boolean splitMergeOrderPool(WaitOrderPoolModifyDto modifyDto);

    /**
     * 同步订单池数据
     * @param poolQueryDto
     * @return
     */
    Boolean syncWaitOrderPool(WaitOrderPoolQueryDto poolQueryDto);

    /**
     * 解除合并订单
     * @param modifyDto
     * @return
     */
    Boolean secureMergeOrderPool(WaitOrderPoolModifyDto modifyDto);

    /**
     * 主计划导入修改SAH
     * @param file
     * @return
     */
    Boolean importUpdate(MultipartFile file);

    void delete(String orderId);
}

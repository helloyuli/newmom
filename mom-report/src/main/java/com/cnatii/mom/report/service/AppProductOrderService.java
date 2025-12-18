package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.cnatii.mom.common.report.dto.view.AppDayProductionDetailViewDto;
import com.cnatii.mom.common.report.dto.view.AppDayProductionViewDto;
import com.cnatii.mom.common.report.dto.view.AppProductOrderViewDto;
import com.cnatii.mom.common.report.dto.view.MatchingDaySummaryViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * 在产订单报表   服务类
 *
 * @author WangY
 * @date 2024/04/25
 */
public interface AppProductOrderService {


    /**
     * 在线订单报表列表查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AppProductOrderViewDto}>
     */
    List<AppProductOrderViewDto> queryProductOrderList(AppProductOrderQueryDto queryDto);


    /**
     * 日产量报表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AppDayProductionViewDto}>
     */
    List<AppDayProductionViewDto> queryDayProductionList(AppProductOrderQueryDto queryDto);


    /**
     * 根据条件查询日产量报表明细
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AppDayProductionDetailViewDto }>
     */
    List<AppDayProductionDetailViewDto> queryDayProductionDetailList(AppProductOrderQueryDto queryDto);

    /**
     * 查询日生产列表新建
     *
     * @param appProductOrderQueryDto 应用程序产品订单查询dto
     * @return {@link List }<{@link AppDayProductionViewDto }>
     * @author lifuhao
     * @date 2025/05/10 15:54:34
     */
    Boolean queryDayProductionListNew(AppProductOrderQueryDto appProductOrderQueryDto);

    /**
     * 查询日生产列表新建 v2
     *
     * @param appProductOrderQueryDto 应用程序产品订单查询dto
     * @return {@link List }<{@link AppDayProductionViewDto }>
     * @author lifuhao
     * @date 2025/05/10 15:54:34
     */
    List<ObjectNode> queryDayProductionListNewV2(AppProductOrderQueryDto appProductOrderQueryDto);


    /**
     * 查询日生产报表新明细
     *
     * @param appProductOrderQueryDto 应用程序产品订单查询dto
     * @return {@link List }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2025/05/13 11:18:41
     */
    List<ObjectNode> queryDayProductionListNewDetail(AppProductOrderQueryDto appProductOrderQueryDto);
}

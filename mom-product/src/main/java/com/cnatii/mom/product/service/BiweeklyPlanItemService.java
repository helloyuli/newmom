package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.product.vo.output.BiweeklyPlanItemGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanItemQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 双周计划明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
public interface BiweeklyPlanItemService {

    Boolean deleteOne(String id);

    Boolean deleteList(ObjectNode objectNode);

    Boolean deleteAlreadySchedulingList(ObjectNode objectNode);


    List<BiweeklyPlanItemViewDto> queryPlanItemByDay(BiweeklyPlanItemQueryDto planItemQueryDto);

    List<ObjectNode> queryDateTimeByInstructFrom(BiweeklyPlanItemQueryDto planItemQueryDto);

    Boolean updateBiweeklyPlanItem(List<BiweeklyPlanItemModifyDto> biweeklyPlanItemList);

    /**
     * 按双周计划日期批量清空双周计划明细数据
     *
     * @param objectNode 对象节点
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/16 15:18:55
     */
    Boolean batchDeleteDateList(ObjectNode objectNode);

    /**
     * 查询日计划统计
     * @param planItemQueryDto
     * @return
     */
    RestResult<List<ObjectNode>> pageCount(BiweeklyPlanItemQueryDto planItemQueryDto);

    /**
     * 批量撤销配送状态
     * @param idList
     * @return
     */
    Boolean batchRevokeDelivery(List<String> idList);

    /**
     * 日计划确认完成
     * @param idList
     * @return
     */
    Boolean updateDeliveryStatus(List<String> idList);

    /**
     * 分页查询日计划数据
     * @param planItemQueryDto
     * @return
     */
    RestResult<List<BiweeklyPlanItemGetVo>> pagePlanItemByDay(BiweeklyPlanItemQueryDto planItemQueryDto);

    /**
     * 查询日计划同步数据
     * @param queryDto
     * @return
     */
    List<BiweeklyPlanItemViewDto> queryKanBanSyncList(BiweeklyPlanItemQueryDto queryDto);

    /**
     * 撤回配送模板状态
     * @param idList
     * @return
     */
    Boolean revokeDeliveryStatus(List<String> idList);

    /**
     * 补录新增双周计划数据
     * @param param
     * @return
     */
    Boolean supplementAddItem(String param);

    /**
     * 修复历史数据
     * @return
     */
    Boolean fixHistoryData();
}

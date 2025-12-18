package com.cnatii.mom.product.service;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import com.cnatii.mom.product.vo.input.MasterPlanItemPostVo;
import com.cnatii.mom.product.vo.output.MasterPlanIAllocationVo;
import com.cnatii.mom.product.vo.query.MasterPlanQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 主计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
public interface MasterPlanService {

    /**
     * 查询班组产线主计划数据
     * @param masterPlanQueryDto
     * @return
     */
    List<MasterPlanViewDto> queryLineMasterPlan(MasterPlanQueryDto masterPlanQueryDto);

    /**
     * 取消主计划
     * @param modifyDto
     * @return
     */
    Boolean cancelMasterPlant(MasterPlanModifyDto modifyDto);

    /**
     * 执行主计划流转转款计划
     * @param modifyDto
     * @return
     */
    Boolean executeMasterPlant(MasterPlanModifyDto modifyDto);

    /**
     * 查询甘特图
     *
     * @param queryMasterPlanDto 查询主计划dto
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2024/05/26 13:54:58
     */
    JSONArray queryGanttChart(MasterPlanQueryDto queryMasterPlanDto);

    /**
     * 主计划-重新预排生成
     * @param masterPlanAddDto
     * @return
     */
    Boolean beforehandScheduling(MasterPlanAddDto masterPlanAddDto);


    /**
     * 订单甘特图
     *
     * @param queryMasterPlanDto 查询主计划dto
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2024/05/29 10:08:43
     */
    JSONArray orderGanttChart(MasterPlanQueryDto queryMasterPlanDto);

    /**
     * 按条件查询订单计划分配明细数量
     * @param masterPlanQueryDto
     * @return
     */
    RestResult<List<MasterPlanIAllocationVo>> queryAllocationData(MasterPlanQueryDto masterPlanQueryDto);

    /**
     * 查询新产线分配数据
     * @param masterPlanQueryDto
     * @return
     */
    List<ObjectNode> queryNewLineAllocation(MasterPlanQueryDto masterPlanQueryDto);

    /**
     * 保存当前待排订单的分配数据
     * @param postItemList
     * @return
     */
    Boolean saveAllocationData(List<MasterPlanItemPostVo> postItemList);

    /**
     * 更新计划数据，自动更新其他数据
     * @param modifyDto
     * @return
     */
    Boolean updateMasterPlan(MasterPlanModifyDto modifyDto);

    /**
     * 修改计划状态(锁定、解锁、标记完成)
     * @param modifyDto
     * @return
     */
    Boolean updateMasterPlanStatus(MasterPlanModifyDto modifyDto);


    /**
     * 导入主计划
     * @param file
     */
    void importMasterPlan(MultipartFile file);

    /**
     * 查询订单计划提醒
     * @param masterPlanQueryVo
     * @return
     */
    List<JSONObject> queryItemRemind(MasterPlanQueryVo masterPlanQueryVo);

    /**
     * 更新最新的数据计算效率等等
     */
    void updateLastData(List<String> idList);
}

package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.cnatii.mom.hanger.vo.input.OverhaulCombPostVo;
import com.cnatii.mom.hanger.vo.output.OverhaulCountGetVo;
import com.cnatii.mom.hanger.vo.output.OverhaulRepairInRepairGetVo;
import com.cnatii.mom.hanger.vo.output.OverhaulSingleFlowGetVo;
import com.cnatii.mom.hanger.vo.output.OverhaulSumDetailsGetVo;
import com.cnatii.mom.hanger.vo.query.OverhaulCountQueryVo;
import com.cnatii.mom.hanger.vo.query.OverhaulQueryProcessVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 吊挂检修表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
public interface OverhaulService {

    /**
     * 新增并更新吊挂检修表
     *
     * @param postVo 生成吊挂检修表vo
     * @return 新增结果
     */
    Boolean addAndUpdate(OverhaulCombPostVo postVo);

    /**
     * 通知前端平板返回检修衣架信息
     *
     * @param carrierCode 衣架编号
     * @param stationId   站位ID
     * @return
     */
    Boolean noticeAllowOverhaul(String carrierCode, String stationId);

    /**
     * 根据衣架号查询单件流所做的工序信息
     *
     * @param queryVo 检修衣架号对应工序VO
     * @return 衣架号对应单件流工序信息
     */
    OverhaulSingleFlowGetVo getOverhaulSingleFlowGetVo(OverhaulQueryProcessVo queryVo);

    /**
     * 返修工序完成后更新检修状态
     *
     * @param overhaulFlawIds 检修项ID集合
     * @return
     */
    Boolean updateOverhaulStatus(List<String> overhaulFlawIds);

    /**
     * 吊挂检修统计
     *
     * @param queryVo 吊挂检修统计VO
     * @return 吊挂检修统计
     */
    OverhaulCountGetVo getCountBystationId(OverhaulCountQueryVo queryVo);

    /**
     * 是否线外工序
     *
     * @param code 编码
     * @return {@link Boolean }
     */
    Boolean doneOutLineProcess(String code);

    /**
     * 操作返修
     *
     * @param postVo 邮政信箱
     * @return {@link Boolean }
     */
    Boolean backRepairNew(OverhaulCombPostVo postVo);

    /**
     * 返修完成操作
     *
     * @param overhaulId 检修id
     */
    void doneBackRepair(String overhaulId);

    /**
     * 更新质检子表信息
     *
     * @param overhaulId    检修id
     * @param processIdList 工序ID列表
     */
    void doneProcessId(String overhaulId, List<String> processIdList);

    /**
     * 返修中
     *
     * @param carrierCode 衣架编号
     * @return {@link OverhaulRepairInRepairGetVo }
     */
    OverhaulRepairInRepairGetVo repairInRepair(String carrierCode);

    /**
     * 获取返修内容
     *
     * @param queryVo 查询vo
     * @return {@link List }<{@link OverhaulFlaw }>
     */
    List<OverhaulFlaw> getBackRepairList(OverhaulQueryProcessVo queryVo);

    /**
     * 吊挂检修统计合格明细汇总(组检/终检)
     *
     * @param queryVo 吊挂检修统计VO
     * @return 吊挂检修统计
     */
    List<OverhaulSumDetailsGetVo> queryOverhaulSumDetails(OverhaulCountQueryVo queryVo);

    /**
     * Pc端 吊挂检修列表查询 （分页）
     *
     * @param queryOverhaulDto
     * @return
     */
    PageInfo<OverhaulViewDto> queryOverhaulPage(OverhaulQueryDto queryOverhaulDto);

    /**
     * 导出Excel 吊挂检修列表查询
     *
     * @param queryVo2Dto
     * @param response
     */
    void export(OverhaulQueryDto queryVo2Dto, HttpServletResponse response);
}

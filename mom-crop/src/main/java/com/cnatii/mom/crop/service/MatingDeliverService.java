package com.cnatii.mom.crop.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresQueryDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverViewDto;
import com.cnatii.mom.crop.vo.input.MatingDeliverPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMeasuresMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套交接表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
public interface MatingDeliverService {

    /**
     * 删除
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 根据条件分页查询配套交接表列表
     * @param queryMatingDeliverDto
     * @return
     */
    PageInfo<MatingDeliverViewDto> queryMatingDeliverPage(MatingDeliverQueryDto queryMatingDeliverDto);

    /**
     * 新增或者编辑配套交接表
     * @param putVo
     * @return
     */
    Boolean saveOrUpdate(MatingDeliverPutVo putVo);

    /**
     * 提交审核
     * @param modifyDto
     * @return
     */
    Boolean audit(MatingDeliverModifyDto modifyDto);

    /**
     * 查询配套审核进度数据
     * @param queryMatingDeliverDto
     * @return
     */
    List<JSONObject> queryAuditProcessList(MatingDeliverQueryDto queryMatingDeliverDto);

    /**
     * 查询配套详情数据
     * @param id
     * @return
     */
    MatingDeliverGetVo queryDetailById(String id);

    /**
     * 查询尺码齐套列表
     * @param queryMatingDeliverVo
     * @return
     */
    List<JSONObject> querySizeKitting(@Valid MatingDeliverQueryVo queryMatingDeliverVo);

    /**
     * 提交审核
     * @param modifyDto
     * @return
     */
    Boolean submit(MatingDeliverModifyDto modifyDto);

    /**
     * 查询尺码齐套列表
     * @param supermarketSummaryList
     * @return
     */
    List<JSONObject> querySizeKittingBySupermarket(@Valid List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> supermarketSummaryList);

    /**
     * 查询配套交接尺码配套详情数据
     * @param measuresQueryDto
     * @return
     */
    List<SupermarketMeasuresMatingDeliverGetVo> queryMatingDetailListByMeasures(MatingDeliverMeasuresQueryDto measuresQueryDto);
}

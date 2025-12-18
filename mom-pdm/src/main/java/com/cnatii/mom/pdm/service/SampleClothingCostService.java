package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingCostViewDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingCostGetVo;
import com.github.pagehelper.PageInfo;
import org.json.JSONArray;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 样衣核算成本 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
public interface SampleClothingCostService {

    /**
     * 新增样衣核算成本
     *
     * @param postSampleClothingCostVo 新增样衣核算成本参数
     * @return 新增样衣核算成本结果
     */
    Boolean add(SampleClothingCostPostVo postSampleClothingCostVo);

    /**
     * 删除样衣核算成本
     *
     * @param putSampleClothingCostVo 样衣核算成本ID
     * @return 删除样衣核算成本结果
     */
    Boolean update(SampleClothingCostPutVo putSampleClothingCostVo);

    /**
     * 根据样衣核算成本ID查询样衣核算成本详情
     * @param id
     * @return
     */
    SampleClothingCostGetVo queryById(String id);


    /**
     * 查询所有款式
     * @return
     */
    RestResult<List<JSONObject>> queryModelPage(ModelQueryDto modelQueryDto);

    /**
     * 查询款式详情
     * @param param
     * @return
     */
    SampleClothingCostGetVo addQueryModelTab(String param);
}

package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataChinaAreaAddDto;
import com.cnatii.mom.common.data.dto.modify.DataChinaAreaModifyDto;
import com.cnatii.mom.common.data.dto.query.DataChinaAreaQueryDto;
import com.cnatii.mom.common.data.dto.view.DataChinaAreaViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.biz.ChinaAreaBiz;
import com.cnatii.mom.data.entity.ChinaArea;
import com.cnatii.mom.data.mapper.ChinaAreaMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.ChinaAreaService;
import com.cnatii.mom.data.vo.input.ChinaAreaPostVo;
import com.cnatii.mom.data.vo.input.ChinaAreaPutVo;
import com.cnatii.mom.data.vo.output.ChinaAreaGetVo;
import com.cnatii.mom.data.vo.query.ChinaAreaQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 中国城市四级信息表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/chinaArea")
@Tag(name = "中国城市四级信息表")
public class ChinaAreaController {

    private final ChinaAreaBiz biz;

    private final ChinaAreaService service;

    @Autowired(required = false)
    public ChinaAreaController(ChinaAreaBiz biz, ChinaAreaService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成中国城市四级信息表
     *
     * @param postChinaAreaVo 生成中国城市四级信息表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增中国城市四级信息表")
    public RestResult<String> add(@RequestBody @Valid ChinaAreaPostVo postChinaAreaVo) {
        log.info("ChinaAreaController#add,请求参数信息为postChinaAreaVo:{}", JsonUtils.toJsonString(postChinaAreaVo));

        // 1、新增处理
        DataChinaAreaAddDto addDto = ChinaAreaMapper.INSTANCE.postVo2Dto(postChinaAreaVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新中国城市四级信息表
     *
     * @param putChinaAreaVo 更新中国城市四级信息表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新中国城市四级信息表")
    public RestResult<String> update(@RequestBody @Valid ChinaAreaPutVo putChinaAreaVo) {
        log.info("ChinaAreaController#update,请求参数信息为putChinaAreaVo:{}", JsonUtils.toJsonString(putChinaAreaVo));

        // 1、更新处理
        DataChinaAreaModifyDto modifyDto = ChinaAreaMapper.INSTANCE.putVo2Dto(putChinaAreaVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除中国城市四级信息表
     *
     * @param id 中国城市四级信息表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除中国城市四级信息表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ChinaAreaController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询中国城市四级信息表列表
     *
     * @param queryChinaAreaVo 查询中国城市四级信息表vo
     * @return 中国城市四级信息表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询中国城市四级信息表列表")
    public RestResult<List<ChinaAreaGetVo>> queryPage(@RequestBody @Valid ChinaAreaQueryVo queryChinaAreaVo) {
        log.info("ChinaAreaController#queryPage,请求参数信息为queryChinaAreaVo:{}", JsonUtils.toJsonString(queryChinaAreaVo));

        //1、信息转换处理
        DataChinaAreaQueryDto queryChinaAreaDto = ChinaAreaMapper.INSTANCE.queryVo2Dto(queryChinaAreaVo);

        //2、校验租户

        //3、查询处理
        PageInfo<DataChinaAreaViewDto> pageInfo = biz.queryChinaAreaPage(queryChinaAreaDto);

        List<ChinaAreaGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ChinaAreaMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询中国城市四级信息表列表（不分页）
     *
     * @param queryChinaAreaVo 查询中国城市四级信息表vo
     * @return 中国城市四级信息表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询中国城市四级信息表列表")
    public RestResult<List<ChinaAreaGetVo>> queryList(@RequestBody @Valid ChinaAreaQueryVo queryChinaAreaVo) {
        log.info("ChinaAreaController#queryList,请求参数信息为queryChinaAreaVo:{}", JsonUtils.toJsonString(queryChinaAreaVo));

        //1、信息转换处理
        DataChinaAreaQueryDto queryChinaAreaDto = ChinaAreaMapper.INSTANCE.queryVo2Dto(queryChinaAreaVo);

        //2、校验租户

        //3、查询处理
        List<ChinaArea> viewDtoList = biz.queryList(queryChinaAreaDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ChinaAreaGetVo> getVoList = ChinaAreaMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询中国城市四级信息表详情
     *
     * @param id 中国城市四级信息表ID
     * @return 中国城市四级信息表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据中国城市四级信息表ID查询中国城市四级信息表详情")
    public RestResult<ChinaAreaGetVo> queryById(@PathVariable String id) {
        log.info("ChinaAreaController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ChinaArea viewChinaAreaDto = biz.queryById(id);
        if (viewChinaAreaDto == null) {
            return RestResult.success(null);
        }

        ChinaAreaGetVo getChinaAreaVo = ChinaAreaMapper.INSTANCE.entity2Vo(viewChinaAreaDto);
        return RestResult.success(getChinaAreaVo);
    }


    /**
     * 查询省市区街道树
     *
     * @return {@link RestResult}<{@link List}<{@link ChinaAreaGetVo}>>
     */
    @PostMapping("/queryTree")
    @Operation(summary = "查询省市区街道树")
    public RestResult<List<ChinaAreaGetVo>> queryTree() {


        List<DataChinaAreaViewDto> areaViewDtoList = service.queryTree();
        if (CollUtil.isEmpty(areaViewDtoList)) {
            return RestResult.success(null);
        }
        List<ChinaAreaGetVo> voList = ChinaAreaMapper.INSTANCE.viewDtoList2Vo(areaViewDtoList);
        return RestResult.success(voList);
    }

}

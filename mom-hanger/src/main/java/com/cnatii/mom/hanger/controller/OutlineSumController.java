package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.OutlineSumAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OutlineSumModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import com.cnatii.mom.hanger.biz.OutlineSumBiz;
import com.cnatii.mom.hanger.entity.OutlineSum;
import com.cnatii.mom.hanger.mapper.OutlineSumMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.vo.input.OutlineSumPostVo;
import com.cnatii.mom.hanger.vo.input.OutlineSumPutVo;
import com.cnatii.mom.hanger.vo.output.OutlineSumGetVo;
import com.cnatii.mom.hanger.vo.query.OutlineSumQueryVo;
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
 * 线外报工统计表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/outline-sum")
@Tag(name = "线外报工统计表")
public class OutlineSumController {

    private final OutlineSumBiz biz;

    @Autowired(required = false)
    public OutlineSumController(OutlineSumBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成线外报工统计表
     *
     * @param postOutlineSumVo 生成线外报工统计表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增线外报工统计表")
    public RestResult<String> add(@RequestBody @Valid OutlineSumPostVo postOutlineSumVo) {

        // 1、新增处理
        OutlineSumAddDto addDto = OutlineSumMapper.INSTANCE.postVo2Dto(postOutlineSumVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新线外报工统计表
     *
     * @param putOutlineSumVo 更新线外报工统计表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新线外报工统计表")
    public RestResult<String> update(@RequestBody @Valid OutlineSumPutVo putOutlineSumVo) {

        // 1、更新处理
        OutlineSumModifyDto modifyDto = OutlineSumMapper.INSTANCE.putVo2Dto(putOutlineSumVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除线外报工统计表
     *
     * @param id 线外报工统计表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除线外报工统计表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询线外报工统计表列表
     *
     * @param queryOutlineSumVo 查询线外报工统计表vo
     * @return 线外报工统计表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询线外报工统计表列表")
    public RestResult<List<OutlineSumGetVo>> queryPage(@RequestBody @Valid OutlineSumQueryVo queryOutlineSumVo) {

        //1、信息转换处理
        OutlineSumQueryDto queryOutlineSumDto = OutlineSumMapper.INSTANCE.queryVo2Dto(queryOutlineSumVo);

        //2、查询处理
        PageInfo<OutlineSumViewDto> pageInfo = biz.queryOutlineSumPage(queryOutlineSumDto);

        List<OutlineSumGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutlineSumMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询线外报工统计表列表（不分页）
     *
     * @param queryOutlineSumVo 查询线外报工统计表vo
     * @return 线外报工统计表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询线外报工统计表列表")
    public RestResult<List<OutlineSumGetVo>> queryList(@RequestBody @Valid OutlineSumQueryVo queryOutlineSumVo) {

        //1、信息转换处理
        OutlineSumQueryDto queryOutlineSumDto = OutlineSumMapper.INSTANCE.queryVo2Dto(queryOutlineSumVo);

        //2、查询处理
        List<OutlineSum> viewDtoList = biz.queryList(queryOutlineSumDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OutlineSumGetVo> getVoList = OutlineSumMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询线外报工统计表详情
     *
     * @param id 线外报工统计表ID
     * @return 线外报工统计表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据线外报工统计表ID查询线外报工统计表详情")
    public RestResult<OutlineSumGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OutlineSum viewOutlineSumDto = biz.queryById(id);
        if (viewOutlineSumDto == null) {
            return RestResult.success(null);
        }

        OutlineSumGetVo getOutlineSumVo = OutlineSumMapper.INSTANCE.entity2Vo(viewOutlineSumDto);
        return RestResult.success(getOutlineSumVo);
    }

}

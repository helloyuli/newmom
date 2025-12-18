package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.SizeRecordAddDto;
import com.cnatii.mom.common.hanger.dto.modify.SizeRecordModifyDto;
import com.cnatii.mom.common.hanger.dto.query.SizeRecordQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SizeRecordViewDto;
import com.cnatii.mom.hanger.biz.SizeRecordBiz;
import com.cnatii.mom.hanger.entity.SizeRecord;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.SizeRecordMapper;
import com.cnatii.mom.hanger.vo.input.SizeRecordPostVo;
import com.cnatii.mom.hanger.vo.input.SizeRecordPutVo;
import com.cnatii.mom.hanger.vo.output.SizeRecordGetVo;
import com.cnatii.mom.hanger.vo.query.SizeRecordQueryVo;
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
 * 线外质检尺码记录表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/size-record")
@Tag(name = "线外质检尺码记录表")
public class SizeRecordController {

    private final SizeRecordBiz biz;

    @Autowired(required = false)
    public SizeRecordController(SizeRecordBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成线外质检尺码记录表
     *
     * @param postSizeRecordVo 生成线外质检尺码记录表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增线外质检尺码记录表")
    public RestResult<String> add(@RequestBody @Valid SizeRecordPostVo postSizeRecordVo) {

        // 1、新增处理
        SizeRecordAddDto addDto = SizeRecordMapper.INSTANCE.postVo2Dto(postSizeRecordVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新线外质检尺码记录表
     *
     * @param putSizeRecordVo 更新线外质检尺码记录表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新线外质检尺码记录表")
    public RestResult<String> update(@RequestBody @Valid SizeRecordPutVo putSizeRecordVo) {

        // 1、更新处理
        SizeRecordModifyDto modifyDto = SizeRecordMapper.INSTANCE.putVo2Dto(putSizeRecordVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除线外质检尺码记录表
     *
     * @param id 线外质检尺码记录表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除线外质检尺码记录表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询线外质检尺码记录表列表
     *
     * @param querySizeRecordVo 查询线外质检尺码记录表vo
     * @return 线外质检尺码记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询线外质检尺码记录表列表")
    public RestResult<List<SizeRecordGetVo>> queryPage(@RequestBody @Valid SizeRecordQueryVo querySizeRecordVo) {

        //1、信息转换处理
        SizeRecordQueryDto querySizeRecordDto = SizeRecordMapper.INSTANCE.queryVo2Dto(querySizeRecordVo);

        //2、查询处理
        PageInfo<SizeRecordViewDto> pageInfo = biz.querySizeRecordPage(querySizeRecordDto);

        List<SizeRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SizeRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询线外质检尺码记录表列表（不分页）
     *
     * @param querySizeRecordVo 查询线外质检尺码记录表vo
     * @return 线外质检尺码记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询线外质检尺码记录表列表")
    public RestResult<List<SizeRecordGetVo>> queryList(@RequestBody @Valid SizeRecordQueryVo querySizeRecordVo) {

        //1、信息转换处理
        SizeRecordQueryDto querySizeRecordDto = SizeRecordMapper.INSTANCE.queryVo2Dto(querySizeRecordVo);

        //2、查询处理
        List<SizeRecord> viewDtoList = biz.queryList(querySizeRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SizeRecordGetVo> getVoList = SizeRecordMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询线外质检尺码记录表详情
     *
     * @param id 线外质检尺码记录表ID
     * @return 线外质检尺码记录表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据线外质检尺码记录表ID查询线外质检尺码记录表详情")
    public RestResult<SizeRecordGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SizeRecord viewSizeRecordDto = biz.queryById(id);
        if (viewSizeRecordDto == null) {
            return RestResult.success(null);
        }

        SizeRecordGetVo getSizeRecordVo = SizeRecordMapper.INSTANCE.entity2Vo(viewSizeRecordDto);
        return RestResult.success(getSizeRecordVo);
    }

}

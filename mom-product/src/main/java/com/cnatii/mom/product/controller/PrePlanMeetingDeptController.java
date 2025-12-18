package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingDeptViewDto;
import com.cnatii.mom.product.biz.PrePlanMeetingDeptBiz;
import com.cnatii.mom.product.entity.PrePlanMeetingDept;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanMeetingDeptMapper;
import com.cnatii.mom.product.vo.input.PrePlanMeetingDeptPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingDeptPutVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingDeptGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingDeptQueryVo;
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
 * 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-meeting-dept")
@Tag(name = "产前会议部门")
public class PrePlanMeetingDeptController {

    private final PrePlanMeetingDeptBiz biz;

    @Autowired(required = false)
    public PrePlanMeetingDeptController(PrePlanMeetingDeptBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成
     *
     * @param postPrePlanMeetingDeptVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid PrePlanMeetingDeptPostVo postPrePlanMeetingDeptVo) {

        // 1、新增处理
        PrePlanMeetingDeptAddDto addDto = PrePlanMeetingDeptMapper.INSTANCE.postVo2Dto(postPrePlanMeetingDeptVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新
     *
     * @param putPrePlanMeetingDeptVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid PrePlanMeetingDeptPutVo putPrePlanMeetingDeptVo) {

        // 1、更新处理
        PrePlanMeetingDeptModifyDto modifyDto = PrePlanMeetingDeptMapper.INSTANCE.putVo2Dto(putPrePlanMeetingDeptVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除
     *
     * @param id Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询列表
     *
     * @param queryPrePlanMeetingDeptVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<PrePlanMeetingDeptGetVo>> queryPage(@RequestBody @Valid PrePlanMeetingDeptQueryVo queryPrePlanMeetingDeptVo) {

        //1、信息转换处理
        PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto = PrePlanMeetingDeptMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingDeptVo);

        //2、查询处理
        PageInfo<PrePlanMeetingDeptViewDto> pageInfo = biz.queryPrePlanMeetingDeptPage(queryPrePlanMeetingDeptDto);

        List<PrePlanMeetingDeptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanMeetingDeptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryPrePlanMeetingDeptVo 查询vo
     * @return 列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询列表")
    public RestResult<List<PrePlanMeetingDeptGetVo>> queryList(@RequestBody @Valid PrePlanMeetingDeptQueryVo queryPrePlanMeetingDeptVo) {

        //1、信息转换处理
        PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto = PrePlanMeetingDeptMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingDeptVo);

        //2、查询处理
        List<PrePlanMeetingDept> viewDtoList = biz.queryList(queryPrePlanMeetingDeptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanMeetingDeptGetVo> getVoList = PrePlanMeetingDeptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询详情
     *
     * @param id ID
     * @return 信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据ID查询详情")
    public RestResult<PrePlanMeetingDeptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanMeetingDept viewPrePlanMeetingDeptDto = biz.queryById(id);
        if (viewPrePlanMeetingDeptDto == null) {
            return RestResult.success(null);
        }

        PrePlanMeetingDeptGetVo getPrePlanMeetingDeptVo = PrePlanMeetingDeptMapper.INSTANCE.entity2Vo(viewPrePlanMeetingDeptDto);
        return RestResult.success(getPrePlanMeetingDeptVo);
    }

}

package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.AgencySalaryBiz;
import com.cnatii.mom.common.pdm.dto.add.AgencySalaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencySalaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencySalaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencySalaryViewDto;
import com.cnatii.mom.pdm.entity.AgencySalary;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.AgencySalaryMapper;
import com.cnatii.mom.pdm.service.AgencySalaryService;
import com.cnatii.mom.pdm.vo.input.AgencySalaryPostVo;
import com.cnatii.mom.pdm.vo.input.AgencySalaryPutVo;
import com.cnatii.mom.pdm.vo.output.AgencySalaryGetVo;
import com.cnatii.mom.pdm.vo.query.AgencySalaryQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 研发机构薪资表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/agency-salary")
@Tag(name = "研发机构薪资表")
public class AgencySalaryController {

    private final AgencySalaryBiz biz;

    @Resource
    private AgencySalaryService service;


    @Autowired(required = false)
    public AgencySalaryController(AgencySalaryBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成研发机构薪资表
     *
     * @param postAgencySalaryVo 生成研发机构薪资表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增研发机构薪资表")
    public RestResult<String> add(@RequestBody @Valid AgencySalaryPostVo postAgencySalaryVo) {

        // 1、新增处理
        AgencySalaryAddDto addDto = AgencySalaryMapper.INSTANCE.postVo2Dto(postAgencySalaryVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新研发机构薪资表
     *
     * @param putAgencySalaryVo 更新研发机构薪资表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新研发机构薪资表")
    public RestResult<String> update(@RequestBody @Valid AgencySalaryPutVo putAgencySalaryVo) {

        // 1、更新处理
        AgencySalaryModifyDto modifyDto = AgencySalaryMapper.INSTANCE.putVo2Dto(putAgencySalaryVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除研发机构薪资表
     *
     * @param id 研发机构薪资表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除研发机构薪资表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询研发机构薪资表列表
     *
     * @param queryAgencySalaryVo 查询研发机构薪资表vo
     * @return 研发机构薪资表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询研发机构薪资表列表")
    public RestResult<List<AgencySalaryGetVo>> queryPage(@RequestBody @Valid AgencySalaryQueryVo queryAgencySalaryVo) {

        //1、信息转换处理
        AgencySalaryQueryDto queryAgencySalaryDto = AgencySalaryMapper.INSTANCE.queryVo2Dto(queryAgencySalaryVo);

        //2、查询处理
        PageInfo<AgencySalaryViewDto> pageInfo = biz.queryAgencySalaryPage(queryAgencySalaryDto);

        List<AgencySalaryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AgencySalaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询研发机构薪资表列表（不分页）
     *
     * @param queryAgencySalaryVo 查询研发机构薪资表vo
     * @return 研发机构薪资表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询研发机构薪资表列表")
    public RestResult<List<AgencySalaryGetVo>> queryList(@RequestBody @Valid AgencySalaryQueryVo queryAgencySalaryVo) {

        //1、信息转换处理
        AgencySalaryQueryDto queryAgencySalaryDto = AgencySalaryMapper.INSTANCE.queryVo2Dto(queryAgencySalaryVo);

        //2、查询处理
        List<AgencySalary> viewDtoList = biz.queryList(queryAgencySalaryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AgencySalaryGetVo> getVoList = AgencySalaryMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询研发机构薪资表详情
     *
     * @param id 研发机构薪资表ID
     * @return 研发机构薪资表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据研发机构薪资表ID查询研发机构薪资表详情")
    public RestResult<AgencySalaryGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AgencySalary viewAgencySalaryDto = biz.queryById(id);
        if (viewAgencySalaryDto == null) {
            return RestResult.success(null);
        }

        AgencySalaryGetVo getAgencySalaryVo = AgencySalaryMapper.INSTANCE.entity2Vo(viewAgencySalaryDto);
        return RestResult.success(getAgencySalaryVo);
    }


    /**
     * 查询研发机构薪资表详情
     *
     * @param queryVo 查询vo
     * @return 研发机构薪资表信息
     */
    @PostMapping("/querySalary")
    @Operation(summary = "根据条件查询研发机构薪资表详情")
    public RestResult<AgencySalaryGetVo> querySalary(@RequestBody @Valid AgencySalaryQueryVo queryVo) {
        // 1、信息转换处理
        AgencySalaryQueryDto queryDto = AgencySalaryMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        AgencySalaryViewDto viewAgencySalaryDto = service.querySalary(queryDto);
        if (viewAgencySalaryDto == null) {
            return RestResult.success(null);
        }

        AgencySalaryGetVo getAgencySalaryVo = AgencySalaryMapper.INSTANCE.viewDto2Vo(viewAgencySalaryDto);
        return RestResult.success(getAgencySalaryVo);
    }

}

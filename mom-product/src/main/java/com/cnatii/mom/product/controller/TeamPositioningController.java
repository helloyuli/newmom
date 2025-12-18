package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.TeamPositioningAddDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingLineDateViewDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningViewDto;
import com.cnatii.mom.product.biz.TeamPositioningBiz;
import com.cnatii.mom.product.entity.TeamPositioning;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.TeamPositioningMapper;
import com.cnatii.mom.product.service.TeamPositioningService;
import com.cnatii.mom.product.vo.input.TeamPositioningPostVo;
import com.cnatii.mom.product.vo.input.TeamPositioningPutVo;
import com.cnatii.mom.product.vo.output.TeamPositioningGetVo;
import com.cnatii.mom.product.vo.query.TeamPositioningOptionQueryVo;
import com.cnatii.mom.product.vo.query.TeamPositioningQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * 班组定位 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/team-positioning")
@Tag(name = "班组定位")
public class TeamPositioningController {

    private final TeamPositioningBiz biz;

    private final TeamPositioningService service;

    @Autowired(required = false)
    public TeamPositioningController(TeamPositioningBiz biz, TeamPositioningService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成班组定位
     *
     * @param postTeamPositioningVo 生成班组定位vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增班组定位")
    public RestResult<String> add(@RequestBody @Valid TeamPositioningPostVo postTeamPositioningVo) {

        // 1、新增处理
        TeamPositioningAddDto addDto = TeamPositioningMapper.INSTANCE.postVo2Dto(postTeamPositioningVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新班组定位
     *
     * @param putTeamPositioningVo 更新班组定位vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新班组定位")
    public RestResult<String> update(@RequestBody @Valid TeamPositioningPutVo putTeamPositioningVo) {

        // 1、更新处理
        TeamPositioningModifyDto modifyDto = TeamPositioningMapper.INSTANCE.putVo2Dto(putTeamPositioningVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除班组定位
     *
     * @param id 班组定位Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除班组定位")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询班组定位列表
     *
     * @param queryTeamPositioningVo 查询班组定位vo
     * @return 班组定位列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询班组定位列表")
    public RestResult<List<TeamPositioningGetVo>> queryPage(@RequestBody @Valid TeamPositioningQueryVo queryTeamPositioningVo) {

        //1、信息转换处理
        TeamPositioningQueryDto queryTeamPositioningDto = TeamPositioningMapper.INSTANCE.queryVo2Dto(queryTeamPositioningVo);

        //2、查询处理
        PageInfo<TeamPositioningViewDto> pageInfo = service.queryTeamPositioningPage(queryTeamPositioningDto);

        List<TeamPositioningGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TeamPositioningMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询班组定位列表（不分页）
     *
     * @param queryTeamPositioningVo 查询班组定位vo
     * @return 班组定位列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询班组定位列表")
    public RestResult<List<TeamPositioningGetVo>> queryList(@RequestBody @Valid TeamPositioningQueryVo queryTeamPositioningVo) {

        //1、信息转换处理
        TeamPositioningQueryDto queryTeamPositioningDto = TeamPositioningMapper.INSTANCE.queryVo2Dto(queryTeamPositioningVo);

        //2、查询处理
        List<TeamPositioning> viewDtoList = biz.queryList(queryTeamPositioningDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<TeamPositioningGetVo> getVoList = TeamPositioningMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping("/queryOptionList")
    @Operation(summary = "根据条件查询班组定位下拉列表")
    public RestResult<List<TeamPositioningGetVo>> queryOptionList(@RequestBody @Valid TeamPositioningOptionQueryVo queryTeamPositioningVo) {

        BigDecimal productionCapacity = queryTeamPositioningVo.getProductionCapacity();
        String dataStyleClassifyId = queryTeamPositioningVo.getStyleClassifyId();
        String quarterDictionaryDetailCode = queryTeamPositioningVo.getQuarterDictionaryDetailCode();

        List<TeamPositioning> viewDtoList = service.queryOptionList(productionCapacity, Set.of(dataStyleClassifyId), Set.of(quarterDictionaryDetailCode));

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<TeamPositioningGetVo> getVoList = TeamPositioningMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询班组定位详情
     *
     * @param id 班组定位ID
     * @return 班组定位信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据班组定位ID查询班组定位详情")
    public RestResult<TeamPositioningGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        TeamPositioning viewTeamPositioningDto = biz.queryById(id);
        if (viewTeamPositioningDto == null) {
            return RestResult.success(null);
        }

        TeamPositioningGetVo getTeamPositioningVo = TeamPositioningMapper.INSTANCE.entity2Vo(viewTeamPositioningDto);
        return RestResult.success(getTeamPositioningVo);
    }


    @PostMapping("/querySchedulingList")
    @Operation(summary = "查询班组排版设置日期")
    public RestResult<List<SchedulingLineDateViewDto>> queryLineSchedulingDate(@RequestBody @Valid TeamPositioningQueryVo queryTeamPositioningVo){
        TeamPositioningQueryDto queryTeamPositioningDto = TeamPositioningMapper.INSTANCE.queryVo2Dto(queryTeamPositioningVo);

        return RestResult.success(service.querySchedulingList(queryTeamPositioningDto));

    }




    /**
     * 保存班组排产日期设置表
     *
     * @param putVoList 生成班组排产日期设置表vo
     * @return 保存结果
     */
    @PostMapping("/saveSchedulingList")
    @Operation(summary = "保存班组排产日期设置表")
    public RestResult<String> saveSchedulingList(@RequestBody @Valid List<TeamPositioningPutVo> putVoList) {

        // 1、新增处理
        List<TeamPositioningModifyDto> modifyDtoList = TeamPositioningMapper.INSTANCE.putVoList2DtoList(putVoList);
        Boolean saveFlg = service.saveSchedulingList(modifyDtoList);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

}

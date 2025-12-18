package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.client.QualityTestTypeClient;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import com.cnatii.mom.common.data.dto.add.DataWorkshopAddDto;
import com.cnatii.mom.common.data.dto.modify.DataWorkshopModifyDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.WorkshopMapper;
import com.cnatii.mom.data.service.WorkshopService;
import com.cnatii.mom.data.vo.input.WorkshopPostVo;
import com.cnatii.mom.data.vo.input.WorkshopPutVo;
import com.cnatii.mom.data.vo.output.WorkshopGetVo;
import com.cnatii.mom.data.vo.query.WorkshopQueryVo;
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
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 工段表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/workshop")
@Tag(name = "工段表")
public class WorkshopController {

    private final WorkshopBiz biz;

    private final WorkshopService service;
    private final QualityTestTypeClient qualityTestTypeClient;
    @Autowired(required = false)
    public WorkshopController(WorkshopBiz biz, WorkshopService service, QualityTestTypeClient qualityTestTypeClient) {
        this.biz = biz;
        this.service = service;
        this.qualityTestTypeClient = qualityTestTypeClient;
    }


    /**
     * 生成工段表
     *
     * @param postWorkshopVo 生成工段表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工段表")
    public RestResult<String> add(@RequestBody @Valid WorkshopPostVo postWorkshopVo) {

        // 1、新增处理
        DataWorkshopAddDto addDto = WorkshopMapper.INSTANCE.postVo2Dto(postWorkshopVo);
        addDto.setSource(Source.INSERT.getCode());
//        DpsUser user=SecurityUtils.getUser();
//        log.info("OutWorkshopController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新工段表
     *
     * @param putWorkshopVo 更新工段表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新工段表")
    public RestResult<String> update(@RequestBody @Valid WorkshopPutVo putWorkshopVo) {

        // 1、更新处理
        DataWorkshopModifyDto modifyDto = WorkshopMapper.INSTANCE.putVo2Dto(putWorkshopVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("OutWorkshopController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除工段表
     *
     * @param id 工段表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除工段表")
    public RestResult<String> delete(@PathVariable String id) {

//        DpsUser user=SecurityUtils.getUser();
//        log.info("OutWorkshopController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询工段表列表
     *
     * @param queryWorkshopVo 查询工段表vo
     * @return 工段表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工段表列表")
    public RestResult<List<WorkshopGetVo>> queryPage(@RequestBody @Valid WorkshopQueryVo queryWorkshopVo) {

        //1、信息转换处理
        DataWorkshopQueryDto queryWorkshopDto = WorkshopMapper.INSTANCE.queryVo2Dto(queryWorkshopVo);
        queryWorkshopDto.setSortColumn("+sort");
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryWorkshopDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataWorkshopViewDto> pageInfo = service.queryPage(queryWorkshopDto);

        List<WorkshopGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WorkshopMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询工段表列表（不分页）
     *
     * @param queryWorkshopVo 查询工段表vo
     * @return 工段表列表
     */
    @PostMapping({"/queryList"})
    @Operation(summary = "根据条件查询工段表列表")
    public RestResult<List<WorkshopGetVo>> queryList(@RequestBody @Valid WorkshopQueryVo queryWorkshopVo) {

        //1、信息转换处理
        DataWorkshopQueryDto queryWorkshopDto = WorkshopMapper.INSTANCE.queryVo2Dto(queryWorkshopVo);
        queryWorkshopDto.setSortColumn("+sort");
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryWorkshopDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DataWorkshopViewDto> viewDtoList = service.queryList(queryWorkshopDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorkshopGetVo> getVoList = WorkshopMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
    * @describe 获取未被质检分类关联的工段下拉框
    * @author sxm
    * @date 2023/11/24 15:45
    **/
    @PostMapping("/querySelect")
    @Operation(summary = "获取未被质检分类关联的工段下拉框")
    public RestResult<List<WorkshopGetVo>> querySelect(@RequestBody @Valid WorkshopQueryVo queryWorkshopVo) {
        List<DataWorkshopViewDto> viewDtoList = service.queryList(DataWorkshopQueryDto.builder().build());

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorkshopGetVo> getVoList = WorkshopMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        // 获取质检分类
        List<QualityTestTypeViewDto> qualityTestTypeViewDtoList = qualityTestTypeClient.queryList(QualityTestTypeQueryDto.builder().build());
        if (CollUtil.isNotEmpty(qualityTestTypeViewDtoList)){
            getVoList = getVoList.stream().filter(item ->
                    (!qualityTestTypeViewDtoList.stream().map(QualityTestTypeViewDto::getWorkshopId).filter(Objects::nonNull).collect(Collectors.toList()).contains(item.getId())
                    || item.getId().equals(queryWorkshopVo.getId()))
            ).collect(Collectors.toList());
        }
        return RestResult.success(getVoList);
    }


    /**
     * 查询工段表详情
     *
     * @param id 工段表ID
     * @return 工段表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工段表ID查询工段表详情")
    public RestResult<WorkshopGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Workshop viewWorkshopDto = biz.queryById(id);
        if (viewWorkshopDto == null) {
            return RestResult.success(null);
        }

        WorkshopGetVo getWorkshopVo = WorkshopMapper.INSTANCE.entity2Vo(viewWorkshopDto);
        return RestResult.success(getWorkshopVo);
    }

}

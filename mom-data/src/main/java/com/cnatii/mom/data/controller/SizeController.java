package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataSizeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSizeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.SizeBiz;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.SizeMapper;
import com.cnatii.mom.data.service.SizeService;
import com.cnatii.mom.data.vo.input.SizePostVo;
import com.cnatii.mom.data.vo.input.SizePutVo;
import com.cnatii.mom.data.vo.output.SizeGetVo;
import com.cnatii.mom.data.vo.query.SizeQueryVo;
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
 * 尺码表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/size")
@Tag(name = "尺码表")
public class SizeController {

    private final SizeBiz biz;

    private final SizeService service;

    @Autowired(required = false)
    public SizeController(SizeBiz biz, SizeService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 同步SAP尺码数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    @Operation(summary = "同步SAP尺码数据")
    public RestResult<String> sync() {
        service.syncSap();
        return RestResult.success("同步成功");
    }

    /**
     * 生成尺码表
     *
     * @param postSizeVo 生成尺码表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增尺码表")
    public RestResult<String> add(@RequestBody @Valid SizePostVo postSizeVo) {
        log.info("SizeController#add,请求参数信息为postSizeVo:{}", JsonUtils.toJsonString(postSizeVo));

        // 1、新增处理
        DataSizeAddDto addDto = SizeMapper.INSTANCE.postVo2Dto(postSizeVo);
        addDto.setSource(Source.INSERT.getCode());
//        DpsUser user=SecurityUtils.getUser();
//        log.info("SizeController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新尺码表
     *
     * @param putSizeVo 更新尺码表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新尺码表")
    public RestResult<String> update(@RequestBody @Valid SizePutVo putSizeVo) {
        log.info("SizeController#update,请求参数信息为putSizeVo:{}", JsonUtils.toJsonString(putSizeVo));

        // 1、更新处理
        DataSizeModifyDto modifyDto = SizeMapper.INSTANCE.putVo2Dto(putSizeVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("SizeController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除尺码表
     *
     * @param id 尺码表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除尺码表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("SizeController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("SizeController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询尺码表列表
     *
     * @param querySizeVo 查询尺码表vo
     * @return 尺码表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询尺码表列表")
    public RestResult<List<SizeGetVo>> queryPage(@RequestBody @Valid SizeQueryVo querySizeVo) {
        log.info("SizeController#queryPage,请求参数信息为querySizeVo:{}", JsonUtils.toJsonString(querySizeVo));

        //1、信息转换处理
        DataSizeQueryDto querySizeDto = SizeMapper.INSTANCE.queryVo2Dto(querySizeVo);
        querySizeDto.setSortColumn("+sort");
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        querySizeDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataSizeViewDto> pageInfo = service.querySizePage(querySizeDto);

        List<SizeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SizeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询尺码表列表（不分页）
     *
     * @param querySizeVo 查询尺码表vo
     * @return 尺码表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询尺码表列表")
    public RestResult<List<SizeGetVo>> queryList(@RequestBody @Valid SizeQueryVo querySizeVo) {
        log.info("SizeController#queryList,请求参数信息为querySizeVo:{}", JsonUtils.toJsonString(querySizeVo));

        //1、信息转换处理
        DataSizeQueryDto querySizeDto = SizeMapper.INSTANCE.queryVo2Dto(querySizeVo);
        querySizeDto.setSortColumn("+sort");
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        querySizeDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DataSizeViewDto> dataSizeViewDtoList = service.querySizeList(querySizeDto);

        if (CollUtil.isEmpty(dataSizeViewDtoList)) {
            return RestResult.success(null);
        }
        List<SizeGetVo> getVoList = SizeMapper.INSTANCE.viewDtoList2Vo(dataSizeViewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询尺码表详情
     *
     * @param id 尺码表ID
     * @return 尺码表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据尺码表ID查询尺码表详情")
    public RestResult<SizeGetVo> queryById(@PathVariable String id) {
        log.info("SizeController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataSizeViewDto dataSizeViewDto = service.querySizeById(id);
        if (dataSizeViewDto == null) {
            return RestResult.success(null);
        }

        SizeGetVo getSizeVo = SizeMapper.INSTANCE.viewDto2Vo(dataSizeViewDto);
        return RestResult.success(getSizeVo);
    }

    @PostMapping("/queryTree")
    @Operation(summary = "查询尺码树形数据")
    public RestResult<List<SizeGetVo>> queryTree() {
        log.info("SizeController#queryTree,查询尺码树形数据");

        //1、查询处理
        List<DataSizeViewDto> dataSizeViewDtoList = service.queryTree();
        if (dataSizeViewDtoList == null) {
            return RestResult.success(null);
        }

        List<SizeGetVo> getVoList = SizeMapper.INSTANCE.viewDtoList2Vo(dataSizeViewDtoList);
        return RestResult.success(getVoList);
    }

}

package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataDictionaryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.biz.DataDictionaryBiz;
import com.cnatii.mom.data.entity.Dictionary;
import com.cnatii.mom.data.mapper.DataDictionaryMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.DataDictionaryService;
import com.cnatii.mom.data.vo.input.DataDictionaryPostVo;
import com.cnatii.mom.data.vo.input.DataDictionaryPutVo;
import com.cnatii.mom.data.vo.output.DataDictionaryGetVo;
import com.cnatii.mom.data.vo.query.DataDictionaryQueryVo;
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
 * 数据字典表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dataDictionary")
@Tag(name = "数据字典表")
public class DataDictionaryController {

    private final DataDictionaryBiz biz;

    private final DataDictionaryService service;

    @Autowired(required = false)
    public DataDictionaryController(DataDictionaryBiz biz, DataDictionaryService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成数据字典表
     *
     * @param postDataDictionaryVo 生成数据字典表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增数据字典表")
    public RestResult<String> add(@RequestBody @Valid DataDictionaryPostVo postDataDictionaryVo) {
        log.info("DataDictionaryController#add,请求参数信息为postDataDictionaryVo:{}", JsonUtils.toJsonString(postDataDictionaryVo));

        // 1、新增处理
        DataDictionaryAddDto addDto = DataDictionaryMapper.INSTANCE.postVo2Dto(postDataDictionaryVo);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("DataDictionaryController#add,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.insertDictionary(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新数据字典表
     *
     * @param putDataDictionaryVo 更新数据字典表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新数据字典表")
    public RestResult<String> update(@RequestBody @Valid DataDictionaryPutVo putDataDictionaryVo) {
        log.info("DataDictionaryController#update,请求参数信息为putDataDictionaryVo:{}", JsonUtils.toJsonString(putDataDictionaryVo));

        // 1、更新处理
        DataDictionaryModifyDto modifyDto = DataDictionaryMapper.INSTANCE.putVo2Dto(putDataDictionaryVo);

//        DpsUser user = SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("DataDictionaryController#update,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());

        Boolean updateFlg = service.updateDictionary(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除数据字典表
     *
     * @param id 数据字典表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除数据字典表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("DataDictionaryController#delete,请求参数信息为id:{}", id);

//        DpsUser user = SecurityUtils.getUser();
//        log.info("DataDictionaryController#delete,操作用户信息,用户id:{},用户name:{},租户code", user.getAccountId(), user.getUserName(), user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询数据字典表列表
     *
     * @param queryDataDictionaryVo 查询数据字典表vo
     * @return 数据字典表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询数据字典表列表")
    public RestResult<List<DataDictionaryGetVo>> queryPage(@RequestBody @Valid DataDictionaryQueryVo queryDataDictionaryVo) {
        log.info("DataDictionaryController#queryPage,请求参数信息为queryDataDictionaryVo:{}", JsonUtils.toJsonString(queryDataDictionaryVo));

        //1、信息转换处理
        DataDictionaryQueryDto queryDataDictionaryDto = DataDictionaryMapper.INSTANCE.queryVo2Dto(queryDataDictionaryVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null) {
//            queryDataDictionaryDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataDictionaryViewDto> pageInfo = biz.queryDataDictionaryPage(queryDataDictionaryDto);

        List<DataDictionaryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DataDictionaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询数据字典表列表（不分页）
     *
     * @param queryDataDictionaryVo 查询数据字典表vo
     * @return 数据字典表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询数据字典表列表")
    public RestResult<List<DataDictionaryGetVo>> queryList(@RequestBody @Valid DataDictionaryQueryVo queryDataDictionaryVo) {
        log.info("DataDictionaryController#queryList,请求参数信息为queryDataDictionaryVo:{}", JsonUtils.toJsonString(queryDataDictionaryVo));

        //1、信息转换处理
        DataDictionaryQueryDto queryDataDictionaryDto = DataDictionaryMapper.INSTANCE.queryVo2Dto(queryDataDictionaryVo);

        //2、校验租户
//        DpsUser user = SecurityUtils.getUser();
//        if (user != null) {
//            queryDataDictionaryDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<Dictionary> viewDtoList = biz.queryList(queryDataDictionaryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DataDictionaryGetVo> getVoList = DataDictionaryMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询数据字典表详情
     *
     * @param id 数据字典表ID
     * @return 数据字典表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据数据字典表ID查询数据字典表详情")
    public RestResult<DataDictionaryGetVo> queryById(@PathVariable String id) {
        log.info("DataDictionaryController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Dictionary viewDictionaryDto = biz.queryById(id);
        if (viewDictionaryDto == null) {
            return RestResult.success(null);
        }

        DataDictionaryGetVo getDataDictionaryVo = DataDictionaryMapper.INSTANCE.entity2Vo(viewDictionaryDto);
        return RestResult.success(getDataDictionaryVo);
    }

}

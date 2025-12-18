package com.cnatii.mom.third.controller;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.third.dto.add.ThirdApiKeyAddDto;
import com.cnatii.mom.common.third.dto.modify.ThirdApiKeyModifyDto;
import com.cnatii.mom.common.third.dto.query.ThirdApiKeyQueryDto;
import com.cnatii.mom.common.third.dto.view.ThirdApiKeyViewDto;
import com.cnatii.mom.third.biz.ThirdApiKeyBiz;
import com.cnatii.mom.third.entity.ThirdApiKey;
import com.cnatii.mom.third.mapper.PageMapper;
import com.cnatii.mom.third.mapper.ThirdApiKeyMapper;
import com.cnatii.mom.third.service.ThirdApiKeyService;
import com.cnatii.mom.third.vo.input.ThirdApiKeyPostVo;
import com.cnatii.mom.third.vo.input.ThirdApiKeyPutVo;
import com.cnatii.mom.third.vo.output.ThirdApiKeyGetVo;
import com.cnatii.mom.third.vo.query.ThirdApiKeyQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 三方API密钥表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/third-api-key")
@Tag(name = "三方API密钥表")
public class ThirdApiKeyController {

    @Resource
    private ThirdApiKeyBiz biz;

    @Resource
    private ThirdApiKeyService service;


    /**
     * 生成三方API密钥表
     *
     * @param postThirdApiKeyVo 生成三方API密钥表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增三方API密钥表")
    public RestResult<JSONObject> add(@RequestBody @Valid ThirdApiKeyPostVo postThirdApiKeyVo) {
        // 1、新增处理
        ThirdApiKeyAddDto addDto = ThirdApiKeyMapper.INSTANCE.postVo2Dto(postThirdApiKeyVo);
        return RestResult.success(service.create(addDto));
    }



    /**
     * 更新三方API密钥表
     *
     * @param putThirdApiKeyVo 更新三方API密钥表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新三方API密钥表")
    public RestResult<String> update(@RequestBody @Valid ThirdApiKeyPutVo putThirdApiKeyVo) {

        // 1、更新处理
        ThirdApiKeyModifyDto modifyDto = ThirdApiKeyMapper.INSTANCE.putVo2Dto(putThirdApiKeyVo);

        service.update(modifyDto);

        return RestResult.success("更新成功");
    }




    /**
     * 删除三方API密钥表
     *
     * @param id 三方API密钥表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除三方API密钥表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询三方API密钥表列表
     *
     * @param queryThirdApiKeyVo 查询三方API密钥表vo
     * @return 三方API密钥表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询三方API密钥表列表")
    public RestResult<List<ThirdApiKeyGetVo>> queryPage(@RequestBody @Valid ThirdApiKeyQueryVo queryThirdApiKeyVo) {

        //1、信息转换处理
        ThirdApiKeyQueryDto queryThirdApiKeyDto = ThirdApiKeyMapper.INSTANCE.queryVo2Dto(queryThirdApiKeyVo);

        //2、查询处理
        PageInfo<ThirdApiKeyViewDto> pageInfo = service.queryPage(queryThirdApiKeyDto);

        List<ThirdApiKeyGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ThirdApiKeyMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询三方API密钥表列表（不分页）
     *
     * @param queryThirdApiKeyVo 查询三方API密钥表vo
     * @return 三方API密钥表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询三方API密钥表列表")
    public RestResult<List<ThirdApiKeyGetVo>> queryList(@RequestBody @Valid ThirdApiKeyQueryVo queryThirdApiKeyVo) {

        //1、信息转换处理
        ThirdApiKeyQueryDto queryThirdApiKeyDto = ThirdApiKeyMapper.INSTANCE.queryVo2Dto(queryThirdApiKeyVo);

        //2、查询处理
        List<ThirdApiKey> viewDtoList = biz.queryList(queryThirdApiKeyDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ThirdApiKeyGetVo> getVoList = ThirdApiKeyMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询三方API密钥表详情
     *
     * @param id 三方API密钥表ID
     * @return 三方API密钥表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据三方API密钥表ID查询三方API密钥表详情")
    public RestResult<ThirdApiKeyGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ThirdApiKey viewThirdApiKeyDto = biz.queryById(id);
        if (viewThirdApiKeyDto == null) {
            return RestResult.success(null);
        }

        ThirdApiKeyGetVo getThirdApiKeyVo = ThirdApiKeyMapper.INSTANCE.entity2Vo(viewThirdApiKeyDto);
        return RestResult.success(getThirdApiKeyVo);
    }

}

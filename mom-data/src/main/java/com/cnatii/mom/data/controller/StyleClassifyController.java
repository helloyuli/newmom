package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataStyleClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.entity.StyleClassify;
import com.cnatii.mom.data.mapper.StyleClassifyMapper;
import com.cnatii.mom.data.service.StyleClassifyService;
import com.cnatii.mom.data.vo.input.StyleClassifyPostVo;
import com.cnatii.mom.data.vo.input.StyleClassifyPutVo;
import com.cnatii.mom.data.vo.output.StyleClassifyGetVo;
import com.cnatii.mom.data.vo.query.StyleClassifyQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式分类 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/styleClassify")
@Tag(name = "款式分类")
public class StyleClassifyController {


    private final StyleClassifyService service;

    @Autowired(required = false)
    public StyleClassifyController(StyleClassifyService service) {
        this.service = service;
    }

    /**
     * 生成款式分类
     *
     * @param postStyleClassifyVo 生成款式分类vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式分类")
    public RestResult<String> add(@RequestBody @Valid StyleClassifyPostVo postStyleClassifyVo) {
        log.info("StyleClassifyController#add,请求参数信息为postStyleClassifyVo:{}", JsonUtils.toJsonString(postStyleClassifyVo));

        // 1、新增处理
        DataStyleClassifyAddDto addDto = StyleClassifyMapper.INSTANCE.postVo2Dto(postStyleClassifyVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.insertStyleClassify(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式分类
     *
     * @param putStyleClassifyVo 更新款式分类vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式分类")
    public RestResult<String> update(@RequestBody @Valid StyleClassifyPutVo putStyleClassifyVo) {
        log.info("StyleClassifyController#update,请求参数信息为putStyleClassifyVo:{}", JsonUtils.toJsonString(putStyleClassifyVo));

        // 1、更新处理
        DataStyleClassifyModifyDto modifyDto = StyleClassifyMapper.INSTANCE.putVo2Dto(putStyleClassifyVo);

        Boolean updateFlg = service.updateStyleClassify(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式分类
     *
     * @param id 款式分类Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式分类")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("StyleClassifyController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("StyleClassifyController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.deleteStyleClassify(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 查询款式分类列表（不分页）
     *
     * @param queryStyleClassifyVo 查询款式分类vo
     * @return 款式分类列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式分类列表")
    public RestResult<List<StyleClassifyGetVo>> queryList(@RequestBody @Valid StyleClassifyQueryVo queryStyleClassifyVo) {
        log.info("StyleClassifyController#queryList,请求参数信息为queryStyleClassifyVo:{}", JsonUtils.toJsonString(queryStyleClassifyVo));

        //1、信息转换处理
        DataStyleClassifyQueryDto queryStyleClassifyDto = StyleClassifyMapper.INSTANCE.queryVo2Dto(queryStyleClassifyVo);

        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryStyleClassifyDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DataStyleClassifyViewDto> viewDtoList = service.queryStyleClassifyList(queryStyleClassifyDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StyleClassifyGetVo> getVoList = StyleClassifyMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询款式分类列表（不分页）
     *
     * @param queryStyleClassifyVo 查询款式分类vo
     * @return 款式分类列表
     */
    @PostMapping("/queryListNoSon")
    @Operation(summary = "根据条件查询款式分类列表")
    public RestResult<List<StyleClassifyGetVo>> queryListNoSon(@RequestBody @Valid StyleClassifyQueryVo queryStyleClassifyVo) {

        //1、信息转换处理
        DataStyleClassifyQueryDto queryStyleClassifyDto = StyleClassifyMapper.INSTANCE.queryVo2Dto(queryStyleClassifyVo);

        //2、查询处理
        List<StyleClassify> viewDtoList = service.queryListNoSon(queryStyleClassifyDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StyleClassifyGetVo> getVoList = StyleClassifyMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }



    /**
     * 查询款式分类详情
     *
     * @param id 款式分类ID
     * @return 款式分类信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式分类ID查询款式分类详情")
    public RestResult<StyleClassifyGetVo> queryById(@PathVariable String id) {
        log.info("StyleClassifyController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataStyleClassifyViewDto dataStyleClassifyViewDto = service.queryStyleClassifyById(id);
        if (dataStyleClassifyViewDto == null) {
            return RestResult.success(null);
        }

        StyleClassifyGetVo getStyleClassifyVo = StyleClassifyMapper.INSTANCE.viewDto2Vo(dataStyleClassifyViewDto);
        return RestResult.success(getStyleClassifyVo);
    }

}

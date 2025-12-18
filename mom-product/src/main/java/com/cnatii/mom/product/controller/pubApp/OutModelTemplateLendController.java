package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.LendType;
import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ModelTemplateLendBiz;
import com.cnatii.mom.product.entity.ModelTemplateLend;
import com.cnatii.mom.product.mapper.ModelTemplateLendMapper;
import com.cnatii.mom.product.mapper.ModelTemplateMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelTemplateLendService;
import com.cnatii.mom.product.vo.input.ModelTemplateLendPostVo;
import com.cnatii.mom.product.vo.input.ModelTemplateLendPutVo;
import com.cnatii.mom.product.vo.input.ModelTemplatePostVo;
import com.cnatii.mom.product.vo.output.ModelTemplateLendGetVo;
import com.cnatii.mom.product.vo.query.ModelTemplateLendQueryVo;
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
 * 模板管理出借记录表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/modelTemplateLend")
@Tag(name = "模板管理出借记录表")
public class OutModelTemplateLendController {

    @Resource
    private ModelTemplateLendBiz biz;

    @Resource
    private ModelTemplateLendService service;

    /**
     * 领用模板
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/receive")
    @Operation(summary = "领用模板")
    public RestResult<String> receive(@RequestBody ModelTemplatePostVo postVo){
        ModelTemplateAddDto addDto = ModelTemplateMapper.INSTANCE.postVo2Dto(postVo);
        addDto.setLendType(LendType.LEND.getCode());
        service.receive(addDto);
        return RestResult.success("领用成功");
    }

    /**
     * 归还模板
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/returnTemplate")
    @Operation(summary = "归还模板")
    public RestResult<String> returnTemplate(@RequestBody ModelTemplatePostVo postVo){
        ModelTemplateAddDto addDto = ModelTemplateMapper.INSTANCE.postVo2Dto(postVo);
        String tenantId = LoginHelper.getTenantId();
        if (TenantEnum.CHANGTING.getCode().equals(tenantId)) {
            addDto.setLendType(LendType.RETURN.getCode());
            service.receive(addDto);
        } else {
            service.taReturnTemplate(addDto);
        }
        return RestResult.success("归还成功");
    }



    /**
     * 生成模板管理出借记录表
     *
     * @param postModelTemplateLendVo 生成模板管理出借记录表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增模板管理出借记录表")
    public RestResult<String> add(@RequestBody @Valid ModelTemplateLendPostVo postModelTemplateLendVo) {

        // 1、新增处理
        ModelTemplateLendAddDto addDto = ModelTemplateLendMapper.INSTANCE.postVo2Dto(postModelTemplateLendVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新模板管理出借记录表
     *
     * @param putModelTemplateLendVo 更新模板管理出借记录表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新模板管理出借记录表")
    public RestResult<String> update(@RequestBody @Valid ModelTemplateLendPutVo putModelTemplateLendVo) {

        // 1、更新处理
        ModelTemplateLendModifyDto modifyDto = ModelTemplateLendMapper.INSTANCE.putVo2Dto(putModelTemplateLendVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除模板管理出借记录表
     *
     * @param id 模板管理出借记录表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除模板管理出借记录表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询模板管理出借记录表列表
     *
     * @param queryModelTemplateLendVo 查询模板管理出借记录表vo
     * @return 模板管理出借记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询模板管理出借记录表列表")
    public RestResult<List<ModelTemplateLendGetVo>> queryPage(@RequestBody @Valid ModelTemplateLendQueryVo queryModelTemplateLendVo) {

        //1、信息转换处理
        ModelTemplateLendQueryDto queryModelTemplateLendDto = ModelTemplateLendMapper.INSTANCE.queryVo2Dto(queryModelTemplateLendVo);

        //2、查询处理
        PageInfo<ModelTemplateLendViewDto> pageInfo = biz.queryModelTemplateLendPage(queryModelTemplateLendDto);

        List<ModelTemplateLendGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelTemplateLendMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询模板管理出借记录表列表（不分页）
     *
     * @param queryModelTemplateLendVo 查询模板管理出借记录表vo
     * @return 模板管理出借记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询模板管理出借记录表列表")
    public RestResult<List<ModelTemplateLendGetVo>> queryList(@RequestBody @Valid ModelTemplateLendQueryVo queryModelTemplateLendVo) {

        //1、信息转换处理
        ModelTemplateLendQueryDto queryModelTemplateLendDto = ModelTemplateLendMapper.INSTANCE.queryVo2Dto(queryModelTemplateLendVo);

        //2、查询处理
        List<ModelTemplateLend> viewDtoList = biz.queryList(queryModelTemplateLendDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelTemplateLendGetVo> getVoList = ModelTemplateLendMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询模板管理出借记录表详情
     *
     * @param id 模板管理出借记录表ID
     * @return 模板管理出借记录表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据模板管理出借记录表ID查询模板管理出借记录表详情")
    public RestResult<ModelTemplateLendGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelTemplateLend viewModelTemplateLendDto = biz.queryById(id);
        if (viewModelTemplateLendDto == null) {
            return RestResult.success(null);
        }

        ModelTemplateLendGetVo getModelTemplateLendVo = ModelTemplateLendMapper.INSTANCE.entity2Vo(viewModelTemplateLendDto);
        return RestResult.success(getModelTemplateLendVo);
    }

}

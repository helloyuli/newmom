package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataProductFileAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProductFileModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProductFileQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProductFileViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.biz.ProductFileBiz;
import com.cnatii.mom.data.entity.ProductFile;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.ProductFileMapper;
import com.cnatii.mom.data.vo.input.ProductFilePostVo;
import com.cnatii.mom.data.vo.input.ProductFilePutVo;
import com.cnatii.mom.data.vo.output.ProductFileGetVo;
import com.cnatii.mom.data.vo.query.ProductFileQueryVo;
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
 * 文件库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/product-file")
@Tag(name = "文件库")
public class ProductFileController {

    private final ProductFileBiz biz;

    @Autowired(required = false)
    public ProductFileController(ProductFileBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成文件库
     *
     * @param postProductFileVo 生成文件库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增文件库")
    public RestResult<String> add(@RequestBody @Valid ProductFilePostVo postProductFileVo) {
        log.info("ProductFileController#add,请求参数信息为postProductFileVo:{}", JsonUtils.toJsonString(postProductFileVo));

        // 1、新增处理
        DataProductFileAddDto addDto = ProductFileMapper.INSTANCE.postVo2Dto(postProductFileVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新文件库
     *
     * @param putProductFileVo 更新文件库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新文件库")
    public RestResult<String> update(@RequestBody @Valid ProductFilePutVo putProductFileVo) {
        log.info("ProductFileController#update,请求参数信息为putProductFileVo:{}", JsonUtils.toJsonString(putProductFileVo));

        // 1、更新处理
        DataProductFileModifyDto modifyDto = ProductFileMapper.INSTANCE.putVo2Dto(putProductFileVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除文件库
     *
     * @param id 文件库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除文件库")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ProductFileController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询文件库列表
     *
     * @param queryProductFileVo 查询文件库vo
     * @return 文件库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询文件库列表")
    public RestResult<List<ProductFileGetVo>> queryPage(@RequestBody @Valid ProductFileQueryVo queryProductFileVo) {
        log.info("ProductFileController#queryPage,请求参数信息为queryProductFileVo:{}", JsonUtils.toJsonString(queryProductFileVo));

        //1、信息转换处理
        DataProductFileQueryDto queryProductFileDto = ProductFileMapper.INSTANCE.queryVo2Dto(queryProductFileVo);

        //2、校验租户

        //3、查询处理
        PageInfo<DataProductFileViewDto> pageInfo = biz.queryProductFilePage(queryProductFileDto);

        List<ProductFileGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProductFileMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询文件库列表（不分页）
     *
     * @param queryProductFileVo 查询文件库vo
     * @return 文件库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询文件库列表")
    public RestResult<List<ProductFileGetVo>> queryList(@RequestBody @Valid ProductFileQueryVo queryProductFileVo) {
        log.info("ProductFileController#queryList,请求参数信息为queryProductFileVo:{}", JsonUtils.toJsonString(queryProductFileVo));

        //1、信息转换处理
        DataProductFileQueryDto queryProductFileDto = ProductFileMapper.INSTANCE.queryVo2Dto(queryProductFileVo);

        //2、校验租户

        //3、查询处理
        List<ProductFile> viewDtoList = biz.queryList(queryProductFileDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProductFileGetVo> getVoList = ProductFileMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询文件库详情
     *
     * @param id 文件库ID
     * @return 文件库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据文件库ID查询文件库详情")
    public RestResult<ProductFileGetVo> queryById(@PathVariable String id) {
        log.info("ProductFileController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ProductFile viewProductFileDto = biz.queryById(id);
        if (viewProductFileDto == null) {
            return RestResult.success(null);
        }

        ProductFileGetVo getProductFileVo = ProductFileMapper.INSTANCE.entity2Vo(viewProductFileDto);
        return RestResult.success(getProductFileVo);
    }

}

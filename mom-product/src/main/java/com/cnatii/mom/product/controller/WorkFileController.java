package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.product.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.WorkFileViewDto;
import com.cnatii.mom.product.biz.WorkFileBiz;
import com.cnatii.mom.product.entity.WorkFile;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.WorkFileMapper;
import com.cnatii.mom.product.vo.input.WorkFilePostVo;
import com.cnatii.mom.product.vo.input.WorkFilePutVo;
import com.cnatii.mom.product.vo.output.WorkFileGetVo;
import com.cnatii.mom.product.vo.query.WorkFileQueryVo;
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
 * 生产文件库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/work-file")
@Tag(name = "生产文件库")
public class WorkFileController {

    private final WorkFileBiz biz;

    @Autowired(required = false)
    public WorkFileController(WorkFileBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成生产文件库
     *
     * @param postWorkFileVo 生成生产文件库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增生产文件库")
    public RestResult<String> add(@RequestBody @Valid WorkFilePostVo postWorkFileVo) {
        log.info("WorkFileController#add,请求参数信息为postWorkFileVo:{}", JsonUtils.toJsonString(postWorkFileVo));

        // 1、新增处理
        WorkFileAddDto addDto = WorkFileMapper.INSTANCE.postVo2Dto(postWorkFileVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新生产文件库
     *
     * @param putWorkFileVo 更新生产文件库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新生产文件库")
    public RestResult<String> update(@RequestBody @Valid WorkFilePutVo putWorkFileVo) {
        log.info("WorkFileController#update,请求参数信息为putWorkFileVo:{}", JsonUtils.toJsonString(putWorkFileVo));

        // 1、更新处理
        WorkFileModifyDto modifyDto = WorkFileMapper.INSTANCE.putVo2Dto(putWorkFileVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除生产文件库
     *
     * @param id 生产文件库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除生产文件库")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("WorkFileController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询生产文件库列表
     *
     * @param queryWorkFileVo 查询生产文件库vo
     * @return 生产文件库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询生产文件库列表")
    public RestResult<List<WorkFileGetVo>> queryPage(@RequestBody @Valid WorkFileQueryVo queryWorkFileVo) {
        log.info("WorkFileController#queryPage,请求参数信息为queryWorkFileVo:{}", JsonUtils.toJsonString(queryWorkFileVo));

        //1、信息转换处理
        WorkFileQueryDto queryWorkFileDto = WorkFileMapper.INSTANCE.queryVo2Dto(queryWorkFileVo);

        //2、校验租户

        //3、查询处理
        PageInfo<WorkFileViewDto> pageInfo = biz.queryWorkFilePage(queryWorkFileDto);

        List<WorkFileGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WorkFileMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询生产文件库列表（不分页）
     *
     * @param queryWorkFileVo 查询生产文件库vo
     * @return 生产文件库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询生产文件库列表")
    public RestResult<List<WorkFileGetVo>> queryList(@RequestBody @Valid WorkFileQueryVo queryWorkFileVo) {
        log.info("WorkFileController#queryList,请求参数信息为queryWorkFileVo:{}", JsonUtils.toJsonString(queryWorkFileVo));

        //1、信息转换处理
        WorkFileQueryDto queryWorkFileDto = WorkFileMapper.INSTANCE.queryVo2Dto(queryWorkFileVo);

        //2、校验租户

        //3、查询处理
        List<WorkFile> viewDtoList = biz.queryList(queryWorkFileDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorkFileGetVo> getVoList = WorkFileMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询生产文件库详情
     *
     * @param id 生产文件库ID
     * @return 生产文件库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据生产文件库ID查询生产文件库详情")
    public RestResult<WorkFileGetVo> queryById(@PathVariable String id) {
        log.info("WorkFileController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        WorkFile viewWorkFileDto = biz.queryById(id);
        if (viewWorkFileDto == null) {
            return RestResult.success(null);
        }

        WorkFileGetVo getWorkFileVo = WorkFileMapper.INSTANCE.entity2Vo(viewWorkFileDto);
        return RestResult.success(getWorkFileVo);
    }

}

package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.DeptMapBiz;
import com.cnatii.mom.product.dto.add.DeptMapAddDto;
import com.cnatii.mom.product.dto.modify.DeptMapModifyDto;
import com.cnatii.mom.product.mapper.DeptMapMapper;
import com.cnatii.mom.product.vo.input.DeptMapPostVo;
import com.cnatii.mom.product.vo.input.DeptMapPutVo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dept-map")
@Tag(name = "部门映射")
public class DeptMapController {

    private final DeptMapBiz biz;

    @Autowired(required = false)
    public DeptMapController(DeptMapBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成
     *
     * @param postDeptMapVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid DeptMapPostVo postDeptMapVo) {
        log.info("DeptMapController#add,请求参数信息为postDeptMapVo:{}", JsonUtils.toJsonString(postDeptMapVo));

        // 1、新增处理
        DeptMapAddDto addDto = DeptMapMapper.INSTANCE.postVo2Dto(postDeptMapVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新
     *
     * @param putDeptMapVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid DeptMapPutVo putDeptMapVo) {
        log.info("DeptMapController#update,请求参数信息为putDeptMapVo:{}", JsonUtils.toJsonString(putDeptMapVo));

        // 1、更新处理
        DeptMapModifyDto modifyDto = DeptMapMapper.INSTANCE.putVo2Dto(putDeptMapVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除
     *
     * @param id Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("DeptMapController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

}

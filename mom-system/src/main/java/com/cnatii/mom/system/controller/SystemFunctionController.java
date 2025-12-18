package com.cnatii.mom.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.system.dto.add.SystemFunctionAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemFunctionModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.cnatii.mom.system.biz.SystemFunctionBiz;
import com.cnatii.mom.system.entity.SystemFunction;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.mapper.SystemFunctionMapper;
import com.cnatii.mom.system.service.SystemFunctionService;
import com.cnatii.mom.system.vo.input.SystemFunctionPostVo;
import com.cnatii.mom.system.vo.input.SystemFunctionPutVo;
import com.cnatii.mom.system.vo.output.SystemFunctionGetVo;
import com.cnatii.mom.system.vo.query.SystemFunctionQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/systemFunction")
@Tag(name = "系统功能清单")
public class SystemFunctionController {

    @Resource
    private SystemFunctionBiz biz;

    @Resource
    private SystemFunctionService service;

    /**
     * 生成
     *
     * @param postSystemFunctionVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid SystemFunctionPostVo postSystemFunctionVo) {

        // 1、新增处理
        SystemFunctionAddDto addDto = SystemFunctionMapper.INSTANCE.postVo2Dto(postSystemFunctionVo);
        long count = biz.count(new LambdaQueryWrapper<SystemFunction>()
                .eq(SystemFunction::getFunctionPath, addDto.getFunctionPath()));
        if (count != 0L) {
            return RestResult.fail("新增失败,功能代码已存在");
        }

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新
     *
     * @param putSystemFunctionVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid SystemFunctionPutVo putSystemFunctionVo) {

        // 1、更新处理
        SystemFunctionModifyDto modifyDto = SystemFunctionMapper.INSTANCE.putVo2Dto(putSystemFunctionVo);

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

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "excel导入")
    public RestResult<String> importExcel(@RequestPart("file") MultipartFile file) {
        service.importExcel(file);
        return RestResult.success("导入成功");
    }


    /**
     * 分页查询列表
     *
     * @param querySystemFunctionVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<SystemFunctionGetVo>> queryPage(@RequestBody @Valid SystemFunctionQueryVo querySystemFunctionVo) {

        //1、信息转换处理
        SystemFunctionQueryDto querySystemFunctionDto = SystemFunctionMapper.INSTANCE.queryVo2Dto(querySystemFunctionVo);

        //2、查询处理
        PageInfo<SystemFunctionViewDto> pageInfo = biz.querySystemFunctionPage(querySystemFunctionDto);

        List<SystemFunctionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SystemFunctionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }
}

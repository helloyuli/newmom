package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.ProcessLibMapper;
import com.cnatii.mom.data.service.ProcessLibService;
import com.cnatii.mom.data.vo.input.ProcessLibMatchVo;
import com.cnatii.mom.data.vo.input.ProcessLibPostVo;
import com.cnatii.mom.data.vo.input.ProcessLibPutVo;
import com.cnatii.mom.data.vo.output.Column;
import com.cnatii.mom.data.vo.output.ProcessLibGetVo;
import com.cnatii.mom.data.vo.query.ProcessLibQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工序库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/processLib")
@Tag(name = "临时工序库")
public class ProcessLibController {


    private final ProcessLibService service;

    @Autowired(required = false)
    public ProcessLibController(ProcessLibService service) {
        this.service = service;
    }


    /**
     * 生成工序库
     *
     * @param postProcessLibVo 生成工序库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工序库")
    public RestResult<String> add(@RequestBody @Valid ProcessLibPostVo postProcessLibVo) {
        log.info("ProcessLibController#add,请求参数信息为postProcessLibVo:{}", JsonUtils.toJsonString(postProcessLibVo));

        // 1、新增处理
        DataProcessLibAddDto addDto = ProcessLibMapper.INSTANCE.postVo2Dto(postProcessLibVo);

        Boolean addFlg = service.insertProcessLib(addDto, true, false);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 生成工序库
     *
     * @param postProcessLibVo 生成工序库vo
     * @return 新增结果
     */
    @PostMapping("/taCreate")
    @Operation(summary = "新增工序库")
    public RestResult<String> taAdd(@RequestBody @Valid ProcessLibPostVo postProcessLibVo) {
        if (StrUtil.isBlank(postProcessLibVo.getCategoryCode())){
            return RestResult.fail("请选择正确的工序类别！");
        }

        DataProcessLibAddDto addDto = ProcessLibMapper.INSTANCE.postVo2Dto(postProcessLibVo);

        Boolean addFlg = service.insertProcessLib(addDto, true, true);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @Operation(summary = "临时工序库导入")
    @PostMapping("/importXls")
    public RestResult<String> importXls(@RequestPart("file") MultipartFile file) {
        log.info("开始导入");
        //获取文件名称
        String fileName = file.getOriginalFilename();
        if (StringUtil.isBlank(fileName)){
            throw new CheckedException("文件名为空");
        }
        //判断文件名称是否以特定后缀结尾
        if (!fileName.endsWith("xls") && !fileName.endsWith("xlsx")) {
            throw new CheckedException(fileName + "不是excel文件");
        }

        service.importXls(file);
        return RestResult.success("导入成功");
    }

    /**
     * 标准工序库导入
     *
     * @param file
     * @return
     */
    @Operation(summary = "标准工序库导入")
    @PostMapping("/taImportXls")
    public RestResult<String> taImportXls(@RequestPart("file") MultipartFile file) {
        //获取文件名称
        String fileName = file.getOriginalFilename();
        if (StringUtil.isBlank(fileName)){
            throw new CheckedException("文件名为空");
        }

        //判断文件名称是否以特定后缀结尾
        if (!fileName.endsWith("xls") && !fileName.endsWith("xlsx")) {
            throw new CheckedException(fileName + "不是excel文件");
        }

        service.taImportXls(file);
        return RestResult.success("导入成功");
    }

    @Operation(summary = "GST临时工序库导入")
    @PostMapping("/importGstXls")
    public RestResult<String> importGstXls(@RequestPart("file") MultipartFile file) {
        //获取文件名称
        String fileName = file.getOriginalFilename();
        if (StringUtil.isBlank(fileName)){
            throw new CheckedException("文件名为空");
        }
        //判断文件名称是否以特定后缀结尾
        if (!fileName.endsWith("xls") && !fileName.endsWith("xlsx")) {
            throw new CheckedException(fileName + "不是excel文件");
        }
        service.importGstXls(file);
        return RestResult.success("导入成功");

    }

    /**
     * 临时工序库导出
     *
     * @param response
     * @param queryProcessLibVo
     */
    @Operation(summary = "临时工序库导出")
    @PostMapping("/exportXls")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid ProcessLibQueryVo queryProcessLibVo) {
        log.info("临时工序库导出");

        service.exportXls(response, queryProcessLibVo);
    }

    /**
     * 临时工序库导出
     *
     * @param response
     * @param queryProcessLibVo
     */
    @Operation(summary = "标准工序库导出")
    @PostMapping("/taExportXls")
    public void taExportXls(HttpServletResponse response, @RequestBody @Valid ProcessLibQueryVo queryProcessLibVo) {
        service.taExportXls(response, queryProcessLibVo);
    }

    /**
     * 更新工序库
     *
     * @param putProcessLibVo 更新工序库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新工序库")
    public RestResult<String> update(@RequestBody @Valid ProcessLibPutVo putProcessLibVo) {
        log.info("ProcessLibController#update,请求参数信息为putProcessLibVo:{}", JsonUtils.toJsonString(putProcessLibVo));

        // 1、更新处理
        DataProcessLibModifyDto modifyDto = ProcessLibMapper.INSTANCE.putVo2Dto(putProcessLibVo);


        Boolean updateFlg = service.updateProcessLib(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 更新工序库
     *
     * @param putProcessLibVo 更新工序库vo
     * @return 更新结果
     */
    @PutMapping("/taUpdate")
    @Operation(summary = "更新工序库")
    public RestResult<String> taUpdate(@RequestBody @Valid ProcessLibPutVo putProcessLibVo) {
        DataProcessLibModifyDto modifyDto = ProcessLibMapper.INSTANCE.putVo2Dto(putProcessLibVo);

        Boolean updateFlg = service.updateProcessLib(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除工序库
     *
     * @param id 工序库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除工序库")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = service.deleteProcessLib(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询工序库列表
     *
     * @param queryProcessLibVo 查询工序库vo
     * @return 工序库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工序库列表")
    public RestResult<List<ProcessLibGetVo>> queryPage(@RequestBody @Valid ProcessLibQueryVo queryProcessLibVo) {
        //1、信息转换处理
        DataProcessLibQueryDto queryProcessLibDto = ProcessLibMapper.INSTANCE.queryVo2Dto(queryProcessLibVo);
        queryProcessLibDto.setSortColumn("-createTime,-id");

        //3、查询处理
        PageInfo<DataProcessLibViewDto> pageInfo = service.queryPage(queryProcessLibDto);

        List<ProcessLibGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcessLibMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询工序库列表（不分页）
     *
     * @param queryProcessLibVo 查询工序库vo
     * @return 工序库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工序库列表")
    public RestResult<List<ProcessLibGetVo>> queryList(@RequestBody @Valid ProcessLibQueryVo queryProcessLibVo) {
        //1、信息转换处理
        DataProcessLibQueryDto queryProcessLibDto = ProcessLibMapper.INSTANCE.queryVo2Dto(queryProcessLibVo);

        //2、查询处理
        List<DataProcessLibViewDto> viewDtoList = service.queryList(queryProcessLibDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessLibGetVo> getVoList = ProcessLibMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询工序库列表-下拉（不分页）
     *
     * @param queryProcessLibVo 查询工序库vo
     * @return 工序库列表
     */
    @PostMapping("/queryCodeList")
    @Operation(summary = "根据条件查询工序库列表")
    public RestResult<List<Column>> queryCodeList(@RequestBody @Valid ProcessLibQueryVo queryProcessLibVo) {
        //1、信息转换处理
        DataProcessLibQueryDto queryProcessLibDto = ProcessLibMapper.INSTANCE.queryVo2Dto(queryProcessLibVo);

        //2、查询处理
        return RestResult.success(service.queryCodeList(queryProcessLibDto));
    }


    /**
     * 查询工序库详情
     *
     * @param id 工序库ID
     * @return 工序库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工序库ID查询工序库详情")
    public RestResult<ProcessLibGetVo> queryById(@PathVariable String id) {
        log.info("ProcessLibController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataProcessLibViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        ProcessLibGetVo getProcessLibVo = ProcessLibMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getProcessLibVo);
    }


    /**
     * 匹配工序代码
     *
     * @param matchCodeVo 匹配代码vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/matchProcessCode")
    @Operation(summary = "匹配工序代码")
    public RestResult<List<DataProcessLibViewDto>> matchProcessCode(@RequestBody @Valid ProcessLibMatchVo matchCodeVo){
        DataProcessLibAddDto dataProcessLibAddDto = ProcessLibMapper.INSTANCE.matchVo2AddDto(matchCodeVo);
        List<DataProcessLibViewDto> dataProcessLibViewDto = service.matchProcessCode(dataProcessLibAddDto);
        return RestResult.success(dataProcessLibViewDto);
    }


}

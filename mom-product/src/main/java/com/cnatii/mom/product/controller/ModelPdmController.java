package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.service.ModelPdmService;
import com.cnatii.mom.product.vo.input.ModelPdmInsPostVo;
import com.cnatii.mom.product.vo.input.ModelPdmPostVo;
import com.cnatii.mom.product.vo.input.ModelPostVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.ModelSyncVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * pdm款式基础信息 前端控制器
 * 注：说明不想和之前的糅合到一起，单独拎出来
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pdm/model")
@Tag(name = "pdm款式基础信息")
public class ModelPdmController {

    private final ModelPdmService service;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Autowired(required = false)
    public ModelPdmController(ModelBiz biz, ModelPdmService service) {
        this.service = service;
    }


    /**
     * 生成款式基础信息
     *
     * @param postModelVo 生成款式基础信息vo
     * @return 新增结果
     */
    @RepeatSubmit
    @PostMapping("/create")
    @Operation(summary = "新增款式基础信息")
    public RestResult<String> add(@RequestBody @Valid ModelPostVo postModelVo) {
        Boolean addFlg = service.insertModel(postModelVo);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 生成开发款式基础信息(同安)
     *
     * @param postModelVo 生成开发款式基础信息
     * @return 新增结果
     */
    @RepeatSubmit
    @PostMapping("/taCreate")
    @Operation(summary = "生成开发款式基础信息(同安)")
    public RestResult<String> taCreate(@RequestBody @Valid ModelPdmInsPostVo postModelVo) {
        Boolean addFlg = service.taInsertModel(postModelVo);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式基础信息
     *
     * @param putModelVo 更新款式基础信息vo
     * @return 更新结果
     */
    @RepeatSubmit
    @PutMapping("/update")
    @Operation(summary = "更新款式基础信息")
    public RestResult<String> update(@RequestBody @Valid ModelPutVo putModelVo) {
        Boolean updateFlg = service.updateModel(putModelVo);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * (同安修改)更新款式基础信息
     *
     * @param putModelVo 更新款式基础信息vo
     * @return 更新结果
     */
    @RepeatSubmit
    @PutMapping("/taUpdate")
    @Operation(summary = "(同安)更新款式基础信息")
    public RestResult<String> taUpdate(@RequestBody @Valid ModelPutVo putModelVo) {
        Boolean updateFlg = service.taUpdateModel(putModelVo);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式基础信息
     *
     * @param id 款式基础信息Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式基础信息")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = service.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式基础信息列表
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return 款式基础信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式基础信息列表")
    public RestResult<List<ModelGetVo>> queryPage(@RequestBody @Valid ModelQueryVo queryModelVo) {
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                .memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        // 阶段集合为空 才按照默认的查询
        if (CollUtil.isEmpty(queryModelVo.getStageDictionaryDetailCodeList())){
            queryModelVo.setStageDictionaryDetailCodeList(dictCodeList);
        }
        //3、查询处理
        return service.queryModelPage(queryModelVo);
    }


    /**
     * 查询款式基础信息详情
     *
     * @param id 款式基础信息ID
     * @return 款式基础信息信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式基础信息ID查询款式基础信息详情")
    public RestResult<ModelGetVo> queryById(@PathVariable String id) {

        return RestResult.success(service.queryById(id));
    }


    /**
     * 齐套页面查询款式信息
     *
     * @param queryDto 查询dto
     * @return {@link RestResult }<{@link ModelGetVo }>
     * @author lifuhao
     * @date 2024/12/10 16:55:57
     */
    @PostMapping("/queryModel")
    @Operation(summary = "齐套页面查询款式信息")
    public RestResult<ModelGetVo> queryModel(@RequestBody @Valid ModelSamplingTaskQueryDto queryDto) {

        return RestResult.success(service.queryModel(queryDto));
    }


    @PostMapping("/confirm")
    @Operation(summary = "确认款式")
    public RestResult<String> confirm(@RequestBody @Valid ModelPutVo putModelVo) {

        if (StrUtil.isBlank(putModelVo.getId())) {
            throw new ServiceException("确认款式未传入款式主键");
        }
        Boolean confirmFlg = service.confirm(putModelVo.getId());
        return confirmFlg ? RestResult.success("确认成功") : RestResult.fail("确认失败");
    }

    @PostMapping("/batchConfirm")
    @Operation(summary = "批量确认款式生产打样任务")
    public RestResult<String> batchConfirm(@RequestBody @Valid ModelPutVo putModelVo) {

        if (CollUtil.isNotEmpty(putModelVo.getIdList())) {
            throw new ServiceException("确认款式未传入款式主键:idList");
        }
        for (String modelId : putModelVo.getIdList()) {
            service.confirm(modelId);
        }
        return RestResult.success("确认成功");
    }


    /**
     * 导入PDM款式
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importPdmModel")
    @Operation(summary = "导入PDM款式")
    public RestResult<String> importPdmModel(@RequestPart("file") MultipartFile file) {
        service.importPdmModel(file);
        return RestResult.success("导入成功");
    }


    /**
     * 批量设置跟单
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchSetOrderTrack")
    @Operation(summary = "批量设置跟单")
    public RestResult<String> batchSetOrderTrack(@RequestBody ModelPdmPostVo postVo) {
        ModelAddDto modelAddDto = ModelMapper.INSTANCE.pdmPostVo2AddDto(postVo);
        service.batchSetOrderTrack(modelAddDto);
        return RestResult.success("设置成功");
    }

    /**
     * 同步bom
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/syncBom")
    @Operation(summary = "同步bom")
    @RepeatSubmit
    public RestResult<String> syncBom(@RequestBody ModelPdmPostVo postVo) {
        ModelAddDto modelAddDto = ModelMapper.INSTANCE.pdmPostVo2AddDto(postVo);
        service.syncBom(modelAddDto);
        return RestResult.success("同步成功");
    }


    /**
     * 复版款式基础信息
     *
     * @param postModelVo 生成款式基础信息vo
     * @return 新增结果
     */
    @PostMapping("/reproduce")
    @Operation(summary = "复版款式基础信息")
    public RestResult<String> reproduce(@RequestBody @Valid ModelPdmPostVo postModelVo) {
        ModelAddDto modelAddDto = ModelMapper.INSTANCE.pdmPostVo2AddDto(postModelVo);
        service.reproduceModel(modelAddDto);
        return RestResult.success("复版成功");
    }


    /**
     * 批量复版款式基础信息
     *
     * @param postModelVo 生成款式基础信息vo
     * @return 新增结果
     */
    @PostMapping("/batchReproduce")
    @Operation(summary = "批量复版款式基础信息")
    public RestResult<String> batchReproduce(@RequestBody @Valid ModelPdmPostVo postModelVo) {
        ModelAddDto modelAddDto = ModelMapper.INSTANCE.pdmPostVo2AddDto(postModelVo);
        service.batchReproduce(modelAddDto);
        return RestResult.success("复版成功");
    }


    /**
     * 导入PDM款式尺码
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/12/24 09:50:45
     */
    @PostMapping("/importPdmModelSize")
    @Operation(summary = "导入PDM款式尺码")
    public RestResult<String> importPdmModelSize(@RequestPart("file") MultipartFile file) {
        service.importPdmModelSize(file);
        return RestResult.success("导入成功");
    }

    /**
     * 导出
     *
     * @param param    请求参数
     * @param response 响应
     * @author lifuhao
     * @date 2025/05/10 14:08:04
     */
    @PostMapping("/exportModel")
    @Operation(summary = "导出款式数据")
    public void exportModel(@RequestBody @Valid ModelQueryVo param, HttpServletResponse response) {
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        param.setStageDictionaryDetailCodeList(dictCodeList);
        service.exportModel(ModelMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * (同安)同步款式信息")
     *
     * @param queryDto (同安)同步款式信息")
     * @return 同步结果
     */
    @Operation(summary = "(同安)同步款式信息")
    @PostMapping("/taSync")
    @RepeatSubmit
    public RestResult taSync(@RequestBody @Valid ModelSyncVo queryDto) {
        //校验筛选条件不能为空
        if (StrUtil.isBlank(queryDto.getQuarterDictionaryDetailCode())
                || StrUtil.isBlank(queryDto.getStageDictionaryDetailCode())
                || StrUtil.isBlank(queryDto.getBrandId())) {
            throw new CheckedException("季度|品牌|阶段必须选择才能同步款式!");
        }
        return service.taSync(queryDto);
    }


    /**
     * 同安-批量更新标志字段
     *
     * @param modelPutVo 更新vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/taBatchUpdateSign")
    @Operation(summary = "同安-批量更新标志字段")
    public RestResult<String> taBatchUpdateSign(@RequestBody @Valid ModelPutVo modelPutVo) {
        // 1. 信息转换
        ModelModifyDto modelModifyDto = ModelMapper.INSTANCE.putVo2Dto(modelPutVo);

        // 2。修改处理
        Boolean updateFlg = service.taBatchUpdateSign(modelModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/taBatchUpdateSuit")
    @Operation(summary = "同安-批量更新套装标识")
    public RestResult<String> taBatchUpdateSuit(@RequestBody @Valid ModelPutVo modelPutVo) {
        // 1. 信息转换
        ModelModifyDto modelModifyDto = ModelMapper.INSTANCE.putVo2Dto(modelPutVo);

        // 2。修改处理
        Boolean updateFlg = service.taBatchUpdateSuit(modelModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 导入车缝单价
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importSewingPrice")
    @Operation(summary = "导入车缝单价")
    public RestResult<String> importSewingPrice(@RequestPart("file") MultipartFile file) {
        service.importSewingPrice(file);
        return RestResult.success("导入成功");
    }


}

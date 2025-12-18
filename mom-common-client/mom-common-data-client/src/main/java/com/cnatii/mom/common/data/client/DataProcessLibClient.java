package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataProcessLibClientFallback;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工序库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/processLib", contextId = "DataProcessLibClient", fallback = DataProcessLibClientFallback.class)
public interface DataProcessLibClient {

    /**
     * 批量导入新工序
     *
     * @param file 文件
     * @return {@link List}<{@link DataProcessLibViewDto}>
     */
    @PostMapping(value = "/importNewExcel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    List<DataProcessLibViewDto> importNewExcel(@RequestPart("file") MultipartFile file);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataProcessLibViewDto }>
     */
    @PostMapping(value = "/list")
    List<DataProcessLibViewDto> queryList(@RequestBody DataProcessLibQueryDto queryDto);

    /**
     * 查询id列表
     * @param queryDto 查询dto
     * @return
     */
    @PostMapping(value = "/queryIdList")
     List<String> queryIdList(@RequestBody DataProcessLibQueryDto queryDto);
    /**
     * 通过主键查询工序
     *
     * @param id id
     * @return {@link DataProcessLibViewDto}
     */
    @GetMapping("/queryById/{id}")
    DataProcessLibViewDto queryById(@PathVariable(value = "id") String id);

    /**
     * 根据主键修改
     *
     * @param dataProcessLibModifyDto
     * @return
     */
    @PostMapping("/updateById")
    public Boolean updateProcessLib(@RequestBody DataProcessLibModifyDto dataProcessLibModifyDto);


    /**
     *  批量修改工序库
     *
     * @param updateDto 修改dto
     * @return {@link Boolean }
     */
    @PostMapping("/batchUpdate")
    Boolean batchUpdateProcessLib(@RequestBody List<DataProcessLibModifyDto> updateDto);

    /**
     * 批量新增临时工序库
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @PostMapping("/batchAdd")
    List<DataProcessLibViewDto> batchAddProcessLib(@RequestBody List<DataProcessLibAddDto> addDto);

    /**
     * 查询单条
     *
     * @return {@link DataProcessLibViewDto}
     */
    @PostMapping(value = "/queryModel")
    DataProcessLibViewDto queryModel(@RequestBody DataProcessLibQueryDto queryDto);

    /**
     * 校验代码
     *
     * @param checkCodeList 检查代码列表
     * @return {@link List }<{@link AnalysisProcessDraftsViewDto }>
     */
    @PostMapping("/checkCode")
    List<AnalysisProcessDraftsViewDto> checkCode(@RequestBody List<AnalysisProcessDraftsViewDto> checkCodeList);

    /**
     * 草稿箱保存
     *
     * @param addDto 添加dto
     * @return {@link DataProcessLibViewDto }
     */
    @PostMapping("/draftsSave")
    DataProcessLibViewDto draftsSave(@RequestBody DataProcessLibAddDto addDto);
}

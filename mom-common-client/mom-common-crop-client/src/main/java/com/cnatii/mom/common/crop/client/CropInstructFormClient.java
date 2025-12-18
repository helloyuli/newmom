package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.CropInstructFormClientFallback;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropMatingStatisticQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.MatingStatisticViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 裁剪任务单 服务类 (0.3优化 裁剪任务单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪任务单 服务类 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_form", contextId = "CropInstructFormClient", fallback = CropInstructFormClientFallback.class)
public interface CropInstructFormClient {
    /**
     * 配套统计-裁剪
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/matingStatisticCJ")
    List<MatingStatisticViewDto> matingStatisticCJ(@RequestBody CropMatingStatisticQueryDto queryDto);

    /**
     * 根据条件查询裁剪任务单 信息
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单 信息
     */
    @PostMapping("/queryByModel")
    CropInstructFormViewDto queryByModel(@RequestBody CropInstructFormQueryDto queryCropCropInstructFormDto);

    @PostMapping("/queryList")
    List<CropInstructFormViewDto> queryList(@RequestBody CropInstructFormQueryDto queryCropCropInstructFormDto);

    @PostMapping("/queryInitList")
    List<CropInstructFormViewDto> queryInitList(@RequestBody CropInstructFormQueryDto queryCropCropInstructFormDto);


    /**
     * 根据 裁剪单号，款式主键,款号，货号，裁次 布种 以面料编号维度保存裁剪任务单
     *
     * @param cropInstructFormAddDtoList 裁剪任务指示表单添加数据到列表
     * @return {@link List}<{@link CropInstructFormViewDto}>
     */
    @PostMapping("/addBatch")
    List<CropInstructFormViewDto> addBatch(@RequestBody List<CropInstructFormAddDto> cropInstructFormAddDtoList);


    /**
     * 根据裁剪计划单号批量删除裁剪任务单
     *
     * @param id
     * @return
     */
    @GetMapping("/deleteByCropCode")
    public Boolean deleteByCropCode(@RequestParam("id") String id);


    @PostMapping("/updateUsage")
    void updateUsage(@RequestBody CropInstructFormModifyDto instructFormModifyDto);

    @PostMapping("/updateUsageBatch")
    void updateUsageBatch(@RequestBody List<CropInstructFormModifyDto> instructFormModifyDtos);

    @PostMapping("/update")
    Boolean update(@RequestBody CropInstructFormModifyDto cropInstructFormModifyDto);

    @PostMapping("/updateBatch")
    Boolean updateBatch(@RequestBody List<CropInstructFormModifyDto> cropInstructFormModifyDtoList);

    @PostMapping("/deleteBatch")
    Boolean deleteBatch(@RequestBody List<String> instructFormIdList);

}

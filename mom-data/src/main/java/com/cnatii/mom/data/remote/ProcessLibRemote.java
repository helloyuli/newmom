package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.DefaultComponent;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import com.cnatii.mom.data.biz.*;
import com.cnatii.mom.data.entity.*;
import com.cnatii.mom.data.mapper.ProcessLibMapper;
import com.cnatii.mom.data.service.ProcessLibService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author Coke
 */
@RestController
@RequestMapping("/remote/processLib")
@Slf4j
public class ProcessLibRemote {

    @Resource
    private ProcessLibService processLibService;

    @Resource
    private ProcessLibBiz processLibBiz;

    @Resource
    private StyleClassifyBiz styleClassifyBiz;

    @Resource
    private ComponentBiz componentBiz;

    @Resource
    private WorkshopBiz workshopBiz;

    @Resource
    private DataDictionaryDetailBiz dataDictionaryDetailBiz;

    @Resource
    private ClothingTypeBiz clothingTypeBiz;

    @PostMapping(value = "/list")
    public List<DataProcessLibViewDto> queryList(@RequestBody DataProcessLibQueryDto queryDto) {
        return processLibService.queryList(queryDto);
    }

    @PostMapping(value = "/queryIdList")
    public List<String> queryIdList(@RequestBody DataProcessLibQueryDto queryDto) {
        return processLibBiz.queryIdList(queryDto);
    }

    /**
     * 查询单条
     *
     * @return {@link DataProcessLibViewDto}
     */
    @PostMapping(value = "/queryModel")
    public DataProcessLibViewDto queryModel(@RequestBody DataProcessLibQueryDto queryDto) {
        return ProcessLibMapper.INSTANCE.entity2ViewDto(processLibBiz.queryByModel(queryDto));
    }

    @GetMapping("/queryById/{id}")
    public DataProcessLibViewDto queryById(@PathVariable String id) {
        return processLibService.queryById(id);
    }

    /**
     * 批量导入新的工序
     *
     * @param file 文件
     * @return {@link List}<{@link DataProcessLibViewDto}>
     */
    @PostMapping(value = "/importNewExcel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public List<DataProcessLibViewDto> importNewExcel(@RequestPart("file") MultipartFile file) {
        return processLibService.importXlsReturn(file);
    }


    /**
     * 根据主键修改
     *
     * @param dataProcessLibModifyDto
     * @return
     */
    @PostMapping("/updateById")
    public Boolean updateProcessLib(@RequestBody DataProcessLibModifyDto dataProcessLibModifyDto) {

        return processLibService.updateProcessLib(dataProcessLibModifyDto);
    }

    /**
     * 批量新增临时工序库
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @PostMapping("/batchAdd")
    public List<DataProcessLibViewDto> batchAddProcessLib(@RequestBody List<DataProcessLibAddDto> addDto) {
        return ProcessLibMapper.INSTANCE.entityList2ViewDtoList(processLibBiz.batchAdd(addDto));
    }


    /**
     * 校验代码
     *
     * @param checkCodeList 检查代码列表
     * @return {@link List }<{@link AnalysisProcessDraftsViewDto }>
     */
    @PostMapping("/checkCode")
    public List<AnalysisProcessDraftsViewDto> checkCode(@RequestBody List<AnalysisProcessDraftsViewDto> checkCodeList) {
        if (CollUtil.isNotEmpty(checkCodeList)) {
            List<String> processCodeList = checkCodeList.stream().map(AnalysisProcessDraftsViewDto::getProcessCode).toList();
            List<ProcessLib> checkList = processLibBiz.queryList(DataProcessLibQueryDto.builder().processCodeList(processCodeList).build());
            if (CollUtil.isNotEmpty(checkList)) {
                List<String> repedList = checkList.stream().map(ProcessLib::getProcessCode).toList();
                for (AnalysisProcessDraftsViewDto viewDto : checkCodeList) {
                    if (repedList.contains(viewDto.getProcessCode())) {
                        viewDto.setProcessCode(viewDto.getKnitWovenDictionaryDetailCode() + viewDto.getStyleClassifyMemo() + viewDto.getComposeCodeComponentCode()
                                + viewDto.getComposeCodeClothingTypeCode() + RandomUtil.randomNumbers(4));
                    }
                }
                return checkCode(checkCodeList);
            }
        }
        return checkCodeList;
    }


    /**
     * 草稿箱保存
     *
     * @param addDto 添加dto
     * @return {@link DataProcessLibViewDto }
     */
    @PostMapping("/draftsSave")
    public DataProcessLibViewDto draftsSave(@RequestBody DataProcessLibAddDto addDto) {
        ProcessLib processLib = processLibBiz.queryByModel(DataProcessLibQueryDto.builder().eqProcessName(addDto.getProcessName()).build());
        if (processLib != null) {
            throw new CheckedException("要添加的工序已存在");
        }
        //校验参数
        if (StrUtil.isBlank(addDto.getKnittingCode())) {
            throw new CheckedException("针梭织代码不能为空");
        }
        if (StrUtil.isBlank(addDto.getStyleClassifyId())) {
            throw new CheckedException("品类不能为空");
        }
        if (StrUtil.isBlank(addDto.getWorkshopCode())) {
            throw new CheckedException("工段不能为空");
        }
        if (StrUtil.isBlank(addDto.getClothingTypeCode())) {
            throw new CheckedException("针布类别不能为空");
        }
        //获取品类代码
        StyleClassify styleClassify = styleClassifyBiz.queryById(addDto.getStyleClassifyId());
        if (styleClassify == null) {
            throw new CheckedException("品类匹配失败");
        }
        //获取工段
        Workshop workshop = workshopBiz.queryById(addDto.getWorkshopCode());
        if (workshop == null) {
            throw new CheckedException("工段匹配失败");
        }
        //获取工段对应的部件
        String componentCode = getComponentCodeByWorkShopCode(workshop.getCode());
        if (StrUtil.isBlank(componentCode)) {
            throw new CheckedException("部件匹配失败");
        }
        //获取对应的部件
        Component component = componentBiz.queryByModel(DataComponentQueryDto.builder().eqCode(componentCode).build());
        //针梭织
        DictionaryDetail dictionaryDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.KNITTING.getCode())
                .dictCode(addDto.getKnittingCode()).build());
        //针布类别
        ClothingType clothingType = clothingTypeBiz.queryByModel(ClothingTypeQueryDto.builder()
                .eqCode(addDto.getClothingTypeCode()).build());
        String processCode = getProcessCode(addDto.getKnittingCode(), styleClassify.getMemo(), componentCode, addDto.getClothingTypeCode());
        addDto.setProcessCode(processCode);
        addDto.setWorkshop(workshop.getId());
        addDto.setWorkshopNo(workshop.getCode());
        addDto.setWorkshopName(workshop.getName());
        if (dictionaryDetail != null) {
            addDto.setKnittingCode(dictionaryDetail.getId());
            addDto.setKnittingName(dictionaryDetail.getDictName());
        }
        if (clothingType != null) {
            addDto.setClothingTypeCode(clothingType.getId());
            addDto.setClothingTypeName(clothingType.getName());
        }
        addDto.setStyleType(styleClassify.getId());
        addDto.setStyleName(styleClassify.getName());
        if (component != null) {
            addDto.setComponent(component.getId());
            addDto.setComponentName(component.getName());
        }
        String processId = processLibBiz.add(addDto);
        if (StrUtil.isBlank(processId)) {
            throw new CheckedException("添加工序失败");
        }
        //反查并返回
        ProcessLib processEntity = processLibBiz.queryById(processId);
        return ProcessLibMapper.INSTANCE.entity2ViewDto(processEntity);
    }


    /**
     * 通过默认的工段代码来匹配默认的部件代码
     *
     * @param workshopCode 车间代码
     * @return {@link String }
     */
    private String getComponentCodeByWorkShopCode(String workshopCode) {
        if (DefaultWorkShop.CR.getCode().equals(workshopCode)) {
            return DefaultComponent.CR.getCode();
        } else if (DefaultWorkShop.MB.getCode().equals(workshopCode)) {
            return DefaultComponent.MB.getCode();
        } else if (DefaultWorkShop.PTZXW.getCode().equals(workshopCode)) {
            return DefaultComponent.XW.getCode();
        } else if (DefaultWorkShop.CKXWZ.getCode().equals(workshopCode)) {
            return DefaultComponent.XW.getCode();
        } else {
            throw new CheckedException("无法根据工段代码匹配到对应的部件代码");
        }
    }


    /**
     * 获取并校验工序代码
     *
     * @param knittingCode      针织代码
     * @param styleClassifyMemo 风格分类
     * @param componentCode     成分
     * @return {@link String }
     */
    private String getProcessCode(String knittingCode, String styleClassifyMemo, String componentCode, String clothingTypeCode) {
        String processCode = knittingCode + styleClassifyMemo + componentCode + clothingTypeCode + RandomUtil.randomNumbers(4);
        List<ProcessLib> processLibs = processLibBiz.queryList(DataProcessLibQueryDto.builder().eqProcessCode(processCode).build());
        if (CollUtil.isNotEmpty(processLibs)) {
            return this.getProcessCode(knittingCode, styleClassifyMemo, componentCode, clothingTypeCode);
        }
        return processCode;
    }


    /**
     * 批量修改工序
     */
    @PostMapping(value = "/batchUpdate")
    public Boolean batchUpdate(@RequestBody List<DataProcessLibModifyDto> updateDto) {
        if (CollUtil.isEmpty(updateDto)) {
            return true;
        }
        List<ProcessLib> processLibs = ProcessLibMapper.INSTANCE.modifyDtoList2Entity(updateDto);
        return processLibBiz.updateBatchById(processLibs);
    }
}

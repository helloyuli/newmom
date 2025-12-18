package com.cnatii.mom.data.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.SystemUtils;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.add.DataProductFileAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.data.FileNode;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.DefaultClothingType;
import com.cnatii.mom.common.enums.wms.Coefficient;
import com.cnatii.mom.data.biz.*;
import com.cnatii.mom.data.entity.*;
import com.cnatii.mom.data.listener.XlsListener;
import com.cnatii.mom.data.mapper.ProcessLibMapper;
import com.cnatii.mom.data.service.ProcessLibService;
import com.cnatii.mom.data.vo.output.*;
import com.cnatii.mom.data.vo.query.ProcessLibQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.cnatii.mom.common.core.constant.Constants.PROCESS_LIB;

/**
 * <p>
 * 工序库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Slf4j
@Service
public class ProcessLibServiceImpl implements ProcessLibService {
    private final ProcessLibBiz biz;
    private final ProductFileBiz fileBiz;
    private final ProcessLevelBiz processLevelBiz;
    private final StyleClassifyBiz styleClassifyBiz;
    private final ComponentBiz componentBiz;
    private final WorkshopBiz workshopBiz;
    private final DeviceTypeBiz deviceTypeBiz;
    private final ClothingTypeBiz clothingTypeBiz;
    private final DataDictionaryDetailBiz dataDictionaryDetailBiz;

    @Autowired
    public ProcessLibServiceImpl(ProcessLibBiz biz, ClothingTypeBiz clothingTypeBiz, DataDictionaryDetailBiz dataDictionaryDetailBiz, ProductFileBiz fileBiz, ProcessLevelBiz processLevelBiz, StyleClassifyBiz styleClassifyBiz, ComponentBiz componentBiz, WorkshopBiz workshopBiz, DeviceTypeBiz deviceTypeBiz) {
        this.biz = biz;
        this.fileBiz = fileBiz;
        this.processLevelBiz = processLevelBiz;
        this.styleClassifyBiz = styleClassifyBiz;
        this.componentBiz = componentBiz;
        this.workshopBiz = workshopBiz;
        this.deviceTypeBiz = deviceTypeBiz;
        this.dataDictionaryDetailBiz = dataDictionaryDetailBiz;
        this.clothingTypeBiz = clothingTypeBiz;
    }

    /**
     * 新增工序库    实现方法
     *
     * @param addDto 添加dto
     * @param front  是否新增
     * @param isTag  是否同安逻辑
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertProcessLib(DataProcessLibAddDto addDto, Boolean front, Boolean isTag) {
        if (front) {
            ClothingType clothingType = initClothingType(addDto);
            DictionaryDetail dictionaryDetail = initDictionaryDetail(addDto);

            StyleClassify styleClassify = initStyleClassify(addDto);
            Component component = initComponent(addDto);
            //工段
            initWorkshop(addDto);
            //机种
            initMatchineType(addDto);
            initProcessCode(addDto, dictionaryDetail, styleClassify, component, clothingType);
        } else {
            checkProcessCode(addDto, isTag);
            //代码集合
            initCode(addDto);
        }

        //检验工序类别
        if (StrUtil.isNotBlank(addDto.getCategoryCode())) {
            DictionaryDetail categoryCodeDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.PROCESS_CATEGORY.getCode())
                    .dictCode(addDto.getCategoryCode())
                    .build()
            );

            if (categoryCodeDetail == null) {
                throw new CheckedException("工序类别" + addDto.getCategoryCode() + "数据字典不存在");
            }

            addDto.setCategoryName(categoryCodeDetail.getDictName());
        }

        //检测工段
        if (addDto.getAnalysisTime() > 0) {
            BigDecimal analysisTime = new BigDecimal(addDto.getAnalysisTime());
            BigDecimal drainageTime = analysisTime.multiply(PROCESS_LIB).setScale(0, RoundingMode.CEILING);
            addDto.setDrainageTime(drainageTime.intValue());
        }

        //对名称进行校验
        List<ProcessLib> processLibs = biz.queryList(DataProcessLibQueryDto.builder().eqProcessName(addDto.getProcessName()).build());
        if (CollUtil.isNotEmpty(processLibs)) {
            throw new CheckedException("工序名称" + addDto.getProcessName() + " 已存在");
        }

        //对工序编号进行校验
        List<ProcessLib> existProcessCodeList = biz.queryList(DataProcessLibQueryDto.builder().eqProcessCode(addDto.getProcessCode()).build());
        if (CollUtil.isNotEmpty(existProcessCodeList)) {
            throw new CheckedException("工序代码" + addDto.getProcessCode() + " 已存在");
        }

        //新增工序库信息
        String processLibId = biz.add(addDto);
        if (StrUtil.isBlank(processLibId)) {
            return false;
        }

        addDto.setId(processLibId);
        if (ObjectUtil.isEmpty(addDto.getProcessCode())) {
            ProcessLib processLib1 = biz.queryById(processLibId);

            String number = queryNumber(processLib1.getNumber());
            String processCode = processLib1.getCode() + number;

            if (StrUtil.isNotBlank(addDto.getCategoryCode())) {
                processCode = addDto.getCategoryCode() + number;
            }

            processLib1.setId(processLibId);
            processLib1.setProcessCode(processCode);

            boolean up = biz.updateById(processLib1);
            if (!up) {
                throw new CheckedException("更新工序代码失败");
            }
        }

        return addFile(addDto.getImageList(), addDto.getVideoList(), processLibId);
    }

    private static void initCode(DataProcessLibAddDto addDto) {
        String code = addDto.getKnCode() + addDto.getStyleTypeCode() + addDto.getComponentCode() + addDto.getCtCode();

        if (ObjectUtil.isEmpty(addDto.getProcessCode())) {
            addDto.setCode(code);
        }
    }


    /**
     * 工序导入生成编码
     *
     * @param addDto 新增dto
     */
    private void initImportProcessCode(DataProcessLibAddDto addDto) {
        //代码集合
        if (StrUtil.isNotBlank(addDto.getCategoryCode())) {
            addDto.setProcessCode(addDto.getCategoryCode() + RandomUtil.randomNumbers(4));
        }
    }

    private static void checkProcessCode(DataProcessLibAddDto addDto, Boolean isTag) {
        if (!isTag) {
            if (addDto.getKnCode() == null || addDto.getStyleTypeCode() == null || addDto.getComponentCode() == null || addDto.getCtCode() == null) {
                throw new CheckedException("代码不能为空");
            }
        } else {
            if (addDto.getStyleTypeCode() == null || addDto.getComponentCode() == null || addDto.getCtCode() == null) {
                throw new CheckedException("代码不能为空");
            }
        }

    }

    private static void initProcessCode(DataProcessLibAddDto addDto, DictionaryDetail dictionaryDetail, StyleClassify styleClassify, Component component, ClothingType clothingType) {
        if (dictionaryDetail != null && styleClassify != null && component != null && clothingType != null) {
            //代码集合
            String code = dictionaryDetail.getDictCode() + styleClassify.getCode() + component.getCode() + clothingType.getCode();
            if (ObjectUtil.isEmpty(addDto.getProcessCode())) {
                addDto.setCode(code);

                if (StrUtil.isNotBlank(addDto.getCategoryCode())) {
                    addDto.setProcessCode(addDto.getCategoryCode() + RandomUtil.randomNumbers(4));
                } else {
                    addDto.setProcessCode(code);
                }
            }
        }
    }

    private void initMatchineType(DataProcessLibAddDto addDto) {
        DeviceType deviceType;
        if (StrUtil.isNotBlank(addDto.getMachineType())) {
            deviceType = deviceTypeBiz.queryByModel(DataDeviceTypeQueryDto.builder().id(addDto.getMachineType()).build());
            if (deviceType != null) {
                addDto.setMachineName(deviceType.getTypeName());
            }
        }
    }

    private void initWorkshop(DataProcessLibAddDto addDto) {
        Workshop workshop;
        if (StrUtil.isNotBlank(addDto.getWorkshop())) {
            workshop = workshopBiz.queryByModel(DataWorkshopQueryDto.builder().id(addDto.getWorkshop()).build());
            if (workshop != null) {
                addDto.setWorkshopNo(workshop.getCode());
                addDto.setWorkshopName(workshop.getName());
            }
        }
    }

    private Component initComponent(DataProcessLibAddDto addDto) {
        Component component = new Component();

        //部件
        if (StrUtil.isNotBlank(addDto.getComponent())) {
            component = componentBiz.queryByModel(DataComponentQueryDto.builder().id(addDto.getComponent()).build());
            if (component != null) {
                addDto.setComponentName(component.getName());
                if (component.getCode() == null) {
                    throw new CheckedException("代码不能为空");
                }
            }
        }
        return component;
    }

    private StyleClassify initStyleClassify(DataProcessLibAddDto addDto) {
        StyleClassify styleClassify = new StyleClassify();
        //款式类型
        if (StrUtil.isNotBlank(addDto.getStyleType())) {
            styleClassify = styleClassifyBiz.queryByModel(DataStyleClassifyQueryDto.builder().id(addDto.getStyleType()).build());
            if (styleClassify != null) {
                addDto.setStyleName(styleClassify.getName());
                if (styleClassify.getCode() == null) {
                    throw new CheckedException("代码不能为空");
                }

            }
        }
        return styleClassify;
    }

    private DictionaryDetail initDictionaryDetail(DataProcessLibAddDto addDto) {
        DictionaryDetail dictionaryDetail = new DictionaryDetail();
        //针梭织
        if (StrUtil.isNotBlank(addDto.getKnittingCode())) {
            dictionaryDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.KNITTING.getCode()).dictCode(addDto.getKnittingCode()).build());
            if (dictionaryDetail != null) {
                addDto.setKnittingName(dictionaryDetail.getDictName());
                if (dictionaryDetail.getDictCode() == null) {
                    throw new CheckedException("代码不能为空");
                }
            }
        }
        return dictionaryDetail;
    }

    private ClothingType initClothingType(DataProcessLibAddDto addDto) {
        ClothingType clothingType = new ClothingType();
        //针布类别
        if (StrUtil.isNotBlank(addDto.getClothingTypeCode())) {
            clothingType = clothingTypeBiz.queryByModel(ClothingTypeQueryDto.builder().id(addDto.getClothingTypeCode()).build());
            if (clothingType != null) {
                addDto.setClothingTypeName(clothingType.getName());
                if (clothingType.getCode() == null) {
                    throw new CheckedException("代码不能为空");
                }
            } else {
                throw new CheckedException("针布类别不存在");
            }
        }
        return clothingType;
    }

    @Override
    public List<String> importXls(MultipartFile file) {
        List<String> ids = new ArrayList<>();
        try {
            List<ProcessLibImportVo> list = EasyExcel.read(file.getInputStream(), ProcessLibImportVo.class, new XlsListener()).sheet()
                    //指定第一行为表头，从第二行开始读取
                    .headRowNumber(1)
                    //返回导入数据
                    .doReadSync();
            if (CollectionUtil.isNotEmpty(list)) {
                List<DataProcessLibAddDto> dataProcessLibAddDtoList = ProcessLibMapper.INSTANCE.import2AddDto(list);
                codeCheck(dataProcessLibAddDtoList, Boolean.FALSE);
                dataProcessLibAddDtoList.forEach(dataProcessLibAddDto -> {
                    insertProcessLib(dataProcessLibAddDto, false, false);
                    ids.add(dataProcessLibAddDto.getId());
                });

            } else {
                throw new CheckedException("临时工序库导入数据不存在");
            }
        } catch (IOException e) {
            throw new CheckedException("读取" + file.getName() + "文件失败，失败原因：{}" + e.getMessage());
        }
        return ids;
    }

    @Override
    public List<DataProcessLibViewDto> importXlsReturn(MultipartFile file) {
        List<String> ids = importXls(file);
        List<ProcessLib> processLibList = biz.listByIds(ids);
        List<DataProcessLibViewDto> processLibViewDtoList = ProcessLibMapper.INSTANCE.entityList2ViewDtoList(processLibList);
        if (CollectionUtil.isNotEmpty(processLibViewDtoList)) {
            List<String> processLevelIds = processLibViewDtoList.stream().map(DataProcessLibViewDto::getProcessLevel).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(processLevelIds)) {
                List<ProcessLevel> list1 = processLevelBiz.listByIds(processLevelIds);
                if (CollectionUtil.isNotEmpty(list1)) {
                    processLibViewDtoList.stream().forEach(dataProcessLibViewDto -> {
                        list1.stream().forEach(processLevel -> {
                            if (dataProcessLibViewDto.getProcessLevel().equals(processLevel.getId())) {
                                dataProcessLibViewDto.setProcessLevelName(processLevel.getName());
                            }
                        });
                    });

                }
            }
        }
        return processLibViewDtoList;
    }

    @Override
    public Boolean importGstXls(MultipartFile file) {
        try {
            List<ProcessLibImportGstVo> list = new ArrayList<>();
            EasyExcel.read(file.getInputStream(), ProcessLibImportGstVo.class, new AnalysisEventListener<ProcessLibImportGstVo>() {
                // 每读取一行就调用该方法
                public void invoke(ProcessLibImportGstVo data, AnalysisContext context) {
                    if (CommonStringUtils.isNotEmpty(data.getProcessCode())) {
                        if (data.getAnalysisTimeByMinute() != null) {
                            data.setAnalysisTime((int) (data.getAnalysisTimeByMinute() * 60));
                        }
                        //部件
                        if (CommonStringUtils.isNotEmpty(data.getComponentName())) {
                            //01.帽子
                            String[] split = data.getComponentName().split(".");
                            if (split.length > 1) {
                                data.setComponentName(split[1]);
                            }
                        }

                        list.add(data);
                    }
                }

                // 全部读取完成就调用该方法
                public void doAfterAllAnalysed(AnalysisContext context) {
                    System.out.println("读取完成");
                }
            }).sheet().headRowNumber(14).doRead();

            if (CollectionUtil.isNotEmpty(list)) {
                List<DataProcessLibAddDto> dataProcessLibAddDtoList = ProcessLibMapper.INSTANCE.importGst2AddDto(list);
                codeCheck(dataProcessLibAddDtoList, Boolean.FALSE);
                dataProcessLibAddDtoList.stream().forEach(dataProcessLibAddDto -> {
                    insertProcessLib(dataProcessLibAddDto, false, false);
                });

            } else {
                throw new CheckedException("临时工序库导入数据不存在");
            }
        } catch (IOException e) {
            throw new CheckedException("读取" + file.getName() + "文件失败，失败原因：{}" + e.getMessage());
        }
        return true;
    }

    /**
     * 批量导出功能
     *
     * @param response
     * @param processLibQueryVo
     */
    @Override
    public void exportXls(HttpServletResponse response, ProcessLibQueryVo processLibQueryVo) {
        List<ProcessLib> processLibList = biz.listByIds(processLibQueryVo.getIdList());
        if (CollectionUtil.isEmpty(processLibList)) {
            throw new CheckedException("找不到要导出的数据!");
        }

        List<ProcessLibExportVo> instructFormSortExportVoList = new ArrayList<>();
        processLibList.stream().forEach(processLib -> instructFormSortExportVoList.add(ProcessLibExportVo.builder()
                .id(processLib.getId())
                .processCode(processLib.getProcessCode())
                .processLevel(processLib.getProcessLevel())
                .processName(processLib.getProcessName())
                .knittingName(processLib.getKnittingName())
                .styleName(processLib.getStyleName())
                .componentName(processLib.getComponentName())
                .workshopName(processLib.getWorkshopName())
                .machineName(processLib.getMachineName())
                .clothingTypeName(processLib.getClothingTypeName())
                .analysisTime(processLib.getAnalysisTime())
                .drainageTime(processLib.getDrainageTime())
                .widthSite(processLib.getWidthSite())
                .difficultyLevel(processLib.getDifficultyLevel())
                .standTime(processLib.getStandTime())
                .wages(processLib.getWages()).build())
        );

        try {
            String path = getPath("/xls");
            //将Excel写到服务器本地
            String fileNamea = (path + "/processLib.xls").toString();
            String fileName = "processLib.xls";
            fileName = new String(fileName.getBytes("gbk"), "iso8859-1");
            ExcelWriter excelWriter = EasyExcel.write(fileNamea).build();
            WriteSheet mainSheet = EasyExcel.writerSheet(0, "临时工序库").head(ProcessLibExportVo.class).build();
            excelWriter.write(instructFormSortExportVoList, mainSheet);
            excelWriter.finish();
            // 下载本地文件
            // 读到流中
            InputStream inStream = new FileInputStream(fileNamea);
            // 文件的存放路径
            // 设置输出的格式
            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            // 循环取出流中的数据
            byte[] b = new byte[100];
            int len;

            while ((len = inStream.read(b)) > 0) {
                response.getOutputStream().write(b, 0, len);
            }
            inStream.close();
        } catch (Exception e) {
            log.error("临时工序库导出失败:", e);
            throw new CheckedException("临时工序库导出失败");
        }

    }


    /**
     * 修改工序库，并做数据备份    实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateProcessLib(DataProcessLibModifyDto modifyDto) {
        //对更新名称做重复性校验
        List<ProcessLib> processLibs = biz.queryList(DataProcessLibQueryDto.builder()
                .neId(modifyDto.getId())
                .eqProcessName(modifyDto.getProcessName())
                .build()
        );

        if (CollUtil.isNotEmpty(processLibs)) {
            throw new CheckedException("工序名称:" + modifyDto.getProcessName() + " 已存在");
        }

        //检验工序类别
        if (StrUtil.isNotBlank(modifyDto.getCategoryCode())) {
            DictionaryDetail categoryCodeDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.PROCESS_CATEGORY.getCode())
                    .dictCode(modifyDto.getCategoryCode())
                    .build()
            );

            if (categoryCodeDetail == null) {
                throw new CheckedException("工序类别" + modifyDto.getCategoryCode() + "数据字典不存在");
            }

            modifyDto.setCategoryName(categoryCodeDetail.getDictName());
        }

        //工段修改后，冗余字段也要跟着改变
        ProcessLib currentProcess = biz.queryById(modifyDto.getId());
        if (StrUtil.isNotBlank(modifyDto.getWorkshop()) && !currentProcess.getWorkshop().equals(modifyDto.getWorkshop())) {
            Workshop workshop = workshopBiz.queryById(modifyDto.getWorkshop());
            if (workshop != null) {
                modifyDto.setWorkshopNo(workshop.getCode());
                modifyDto.setWorkshopName(workshop.getName());
            }
        }

        // 对应名称冗余字段更新
        updateRedundancy(modifyDto, currentProcess);


        if (!biz.update(modifyDto)) {
            return false;
        }

        removeFileList(modifyDto.getId());
        addFile(modifyDto.getImageList(), modifyDto.getVideoList(), modifyDto.getId());

        return true;
    }

    /**
     * 工序更新对应name字段
     *
     * @param modifyDto      修改dto
     * @param currentProcess 当前工序
     */
    private void updateRedundancy(DataProcessLibModifyDto modifyDto, ProcessLib currentProcess) {
        // 机种
        handletMachine(modifyDto, currentProcess);
        // 针布类别
        handleClothingType(modifyDto);
        // 款式类别
        handelStyleType(modifyDto, currentProcess);
        // 部件
        handelComponent(modifyDto, currentProcess);
        // 针梭织
        handelKnitting(modifyDto, currentProcess);
    }

    private void handelKnitting(DataProcessLibModifyDto modifyDto, ProcessLib currentProcess) {
        if (StrUtil.isNotBlank(modifyDto.getKnittingCode()) && !Objects.equals(modifyDto.getKnittingCode(), currentProcess.getKnittingCode())) {
            DictionaryDetail dictionaryDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto
                    .builder().dictionaryCode(SelectDataSource.KNITTING.getCode())
                    .dictCode(modifyDto.getKnittingCode()).build());
            if (dictionaryDetail == null) {
                throw new CheckedException("对应针梭织不存在!");

            }
            modifyDto.setKnittingName(dictionaryDetail.getDictName());
            modifyDto.setKnittingCode(dictionaryDetail.getDictCode());
        }
    }

    private void handelComponent(DataProcessLibModifyDto modifyDto, ProcessLib currentProcess) {
        if (StrUtil.isNotBlank(modifyDto.getComponent()) && !Objects.equals(modifyDto.getComponent(), currentProcess.getComponent())) {
            Component component = componentBiz.queryById(modifyDto.getComponent());
            if (component == null) {
                throw new CheckedException("对应部件不存在!");
            }
            modifyDto.setComponentName(component.getName());
            modifyDto.setComponent(component.getId());
        }
    }

    private void handelStyleType(DataProcessLibModifyDto modifyDto, ProcessLib currentProcess) {
        if (StrUtil.isNotBlank(modifyDto.getStyleType()) && !Objects.equals(modifyDto.getStyleType(), currentProcess.getStyleType())) {
            StyleClassify styleClassify = styleClassifyBiz.queryById(modifyDto.getStyleType());
            if (styleClassify == null) {
                throw new CheckedException("对应款式类别不存在!");
            }
            modifyDto.setStyleName(styleClassify.getName());
            modifyDto.setStyleType(styleClassify.getId());
        }
    }

    private void handleClothingType(DataProcessLibModifyDto modifyDto) {
        if (StrUtil.isNotBlank(modifyDto.getClothingTypeCode())) {
            ClothingType clothingType = clothingTypeBiz.queryById(modifyDto.getClothingTypeCode());
            if (clothingType == null) {
                throw new CheckedException("对应针布类别不存在!");
            }
            modifyDto.setClothingTypeName(clothingType.getName());
            modifyDto.setClothingTypeCode(clothingType.getId());
        }
    }

    private void handletMachine(DataProcessLibModifyDto modifyDto, ProcessLib currentProcess) {
        if (StrUtil.isNotBlank(modifyDto.getMachineType()) && !Objects.equals(modifyDto.getMachineType(), currentProcess.getMachineType())) {
            DeviceType deviceType = deviceTypeBiz.queryById(modifyDto.getMachineType());
            if (deviceType == null) {
                throw new CheckedException("对应机种不存在!");
            }
            modifyDto.setMachineName(deviceType.getTypeName());
            modifyDto.setMachineType(deviceType.getId());
        }
    }

    /**
     * 删除工序及关联数据    实现方法
     *
     * @param processId 进程id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteProcessLib(String processId) {
        //删除主表信息
        if (!biz.delete(processId)) {
            return false;
        }
        removeFileList(processId);
        return true;
    }

    /**
     * 通过主键查询工序库详情    实现方法
     *
     * @param processId 进程id
     * @return {@link DataProcessLibViewDto}
     */
    @Override
    public DataProcessLibViewDto queryById(String processId) {
        ProcessLib processLib = biz.queryById(processId);
        if (processLib == null) {
            return null;
        }
        DataProcessLibViewDto viewDto = ProcessLibMapper.INSTANCE.entity2ViewDto(processLib);
        initVoResult(viewDto);
        return viewDto;
    }

    /**
     * 通过条件查询工序库列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataProcessLibViewDto}>
     */
    @Override
    public List<DataProcessLibViewDto> queryList(DataProcessLibQueryDto queryDto) {
        List<ProcessLib> processLibs = biz.queryList(queryDto);
        if (CollUtil.isEmpty(processLibs)) {
            return null;
        }
        List<DataProcessLibViewDto> viewDtoList = ProcessLibMapper.INSTANCE.entityList2ViewDtoList(processLibs);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 分页查询工序库列表   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataProcessLibViewDto}>
     */
    @Override
    public PageInfo<DataProcessLibViewDto> queryPage(DataProcessLibQueryDto queryDto) {
        PageInfo<DataProcessLibViewDto> pageInfo = biz.queryProcessLibPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 匹配工序代码
     *
     * @param addDto 添加dto
     * @return {@link String }
     */
    @Override
    public List<DataProcessLibViewDto> matchProcessCode(DataProcessLibAddDto addDto) {
        List<DataProcessLibViewDto> returnList = new ArrayList<>();

        //工序名称需要先提前去除前后空格
        addDto.setProcessName(StrUtil.trim(addDto.getProcessName()));
        //1. 通过名称匹配工序代码
        List<ProcessLib> processLibs = biz.queryList(DataProcessLibQueryDto.builder().eqProcessName(addDto.getProcessName()).build());
        if (CollUtil.isNotEmpty(processLibs)) {
            //2. 如果存在多个，则默认取创建时间最大的
            List<DataProcessLibViewDto> tmpProcessList = ProcessLibMapper.INSTANCE.entityList2ViewDtoList(processLibs);
            for (DataProcessLibViewDto dataProcessLibViewDto : tmpProcessList) {
                dataProcessLibViewDto.setExistFlag(Boolean.TRUE);
            }
            returnList.addAll(tmpProcessList);
        } else {
            DataProcessLibViewDto viewDto = new DataProcessLibViewDto();
            //3. 如果不存在，则自动生成
            //获取针梭织
            if (StrUtil.isBlank(addDto.getKnittingCode())) {
                throw new CheckedException("针梭织代码不能为空");
            }
            //获取类别
            StyleClassify styleClassify = styleClassifyBiz.queryById(addDto.getStyleClassifyId());
            if (styleClassify == null) {
                throw new CheckedException("类别匹配失败");
            }
            Component component = null;
            if (StrUtil.isNotBlank(addDto.getComponent())) {
                component = componentBiz.queryById(addDto.getComponent());
            }
            //获取部件
            if (component == null) {
                throw new CheckedException("部件匹配失败");
            }
            viewDto.setProcessName(addDto.getProcessName());
            viewDto.setComponent(component.getId());
            viewDto.setComponentName(component.getName());
            viewDto.setStyleType(styleClassify.getId());
            viewDto.setStyleTypeName(styleClassify.getName());
            viewDto.setExistFlag(Boolean.FALSE);
            viewDto.setProcessCode(getProcessCode(addDto.getKnittingCode(), styleClassify, component, addDto.getCategoryCode()));

            returnList.add(viewDto);
        }
        return returnList;
    }

    /**
     * 导入标准工序库
     *
     * @param file 文件
     * @return {@link String }
     */
    @Override
    public List<String> taImportXls(MultipartFile file) {
        List<String> ids = new ArrayList<>();

        ImportParams params = new ImportParams();
        List<TaProcessLibImportVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(file.getInputStream(), TaProcessLibImportVo.class, params);
            if (CollectionUtil.isEmpty(importList)) {
                throw new CheckedException("导入标准工序库数据为空！");
            }

            List<DataProcessLibAddDto> dataProcessLibAddDtoList = ProcessLibMapper.INSTANCE.taImport2AddDtoList(importList);

            //批量校验数据
            codeCheck(dataProcessLibAddDtoList, Boolean.TRUE);
            dataProcessLibAddDtoList.stream().forEach(dataProcessLibAddDto -> {
                initImportProcessCode(dataProcessLibAddDto);
                insertProcessLib(dataProcessLibAddDto, false, true);
                ids.add(dataProcessLibAddDto.getId());
            });
        } catch (Exception e) {
            throw new CheckedException("读取" + file.getName() + "文件失败，失败原因：{}" + e.getMessage());
        }

        return ids;
    }

    /**
     * 标准工序库导出
     *
     * @param response
     * @param queryProcessLibVo
     */
    @Override
    public void taExportXls(HttpServletResponse response, ProcessLibQueryVo queryProcessLibVo) {
        if (CollUtil.isEmpty(queryProcessLibVo.getIdList())) {
            throw new ServiceException("请勾选需要导出的数据!");
        }
        List<ProcessLib> processLibList = biz.listByIds(queryProcessLibVo.getIdList());
        if (CollectionUtil.isEmpty(processLibList)) {
            throw new CheckedException("找不到要导出的数据!");
        }

        // 查询工序等级
        List<ProcessLevel> processLevelList = processLevelBiz.queryList(DataProcessLevelQueryDto.builder().build());
        if (CollectionUtil.isEmpty(processLevelList)) {
            throw new CheckedException("找不到工序等级数据!");
        }

        Map<String, String> processLeveMap = processLevelList.stream().collect(Collectors.toMap(ProcessLevel::getId, ProcessLevel::getName));

        List<TaProcessLibExportVo> taProcessLibExportVoList = new ArrayList<>();
        processLibList.stream().forEach(processLib -> taProcessLibExportVoList.add(TaProcessLibExportVo.builder()
                .processCode(processLib.getProcessCode())
                .processLevel(processLeveMap.get(processLib.getProcessLevel()))
                .processName(processLib.getProcessName())
                .categoryCode(StrUtil.isBlank(processLib.getCategoryName()) ? processLib.getCategoryCode() :
                        processLib.getCategoryCode() + "-" + processLib.getCategoryName())
                .knittingName(processLib.getKnittingName())
                .styleName(processLib.getStyleName())
                .componentName(processLib.getComponentName())
                .workshopName(processLib.getWorkshopName())
                .machineName(processLib.getMachineName())
                .clothingTypeName(processLib.getClothingTypeName())
                .analysisTime(processLib.getAnalysisTime())
                .widthSite(processLib.getWidthSite())
                .difficultyLevel(processLib.getDifficultyLevel())
                .standTime(processLib.getStandTime())
                .wages(processLib.getWages()).build())


        );

        try {
            String path = getPath("/xls");
            //将Excel写到服务器本地
            String fileNamea = (path + "/processLib.xls").toString();
            String fileName = "标准工序库.xls";
            fileName = java.net.URLEncoder.encode(fileName, "UTF-8");
            ExcelWriter excelWriter = EasyExcel.write(fileNamea).build();
            WriteSheet mainSheet = EasyExcel.writerSheet(0, "标准工序库").head(TaProcessLibExportVo.class).build();
            excelWriter.write(taProcessLibExportVoList, mainSheet);
            excelWriter.finish();
            // 下载本地文件
            // 读到流中
            InputStream inStream = new FileInputStream(fileNamea);
            // 文件的存放路径
            // 设置输出的格式
            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            // 循环取出流中的数据
            byte[] b = new byte[100];
            int len;

            while ((len = inStream.read(b)) > 0) {
                response.getOutputStream().write(b, 0, len);
            }
            inStream.close();
        } catch (Exception e) {
            log.error("标准工序库导出失败:", e);
            throw new CheckedException("标准工序库导出失败");
        }
    }

    /**
     * 查询工序库列表-匹配工序代码
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return {@link List }<{@link Column }>
     */
    @Override
    public List<Column> queryCodeList(DataProcessLibQueryDto queryProcessLibDto) {
        queryProcessLibDto.setSortColumn("-create_time");
        List<ProcessLib> processLibList = biz.queryList(queryProcessLibDto);
        if (CollUtil.isEmpty(processLibList)) {
            return null;
        }
        return processLibList.stream().map(processLib -> Column.builder()
                .code(processLib.getProcessCode())
                .name(processLib.getProcessName())
                .build()).toList();
    }

    /**
     * 特殊工序元组
     *
     * @author WangY
     * @date 2024/08/22
     */
    private record SpaceProcess(String code, String name) {

    }


    /**
     * 获取并校验工序代码
     *
     * @param knittingCode  针织代码
     * @param styleClassify 风格分类
     * @param component     成分
     * @return {@link String }
     */
    private String getProcessCode(String knittingCode, StyleClassify styleClassify, Component component, String categoryCode) {
        String processCode = knittingCode + styleClassify.getMemo() + component.getCode() + DefaultClothingType.CF.getCode() + RandomUtil.randomNumbers(4);

        if (StrUtil.isNotBlank(categoryCode)) {
            processCode = categoryCode + RandomUtil.randomNumbers(4);
        }

        List<ProcessLib> processLibs = biz.queryList(DataProcessLibQueryDto.builder().eqProcessCode(processCode).build());
        if (CollUtil.isNotEmpty(processLibs)) {
            return this.getProcessCode(knittingCode, styleClassify, component, categoryCode);
        }
        return processCode;
    }

    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(DataProcessLibViewDto viewDto) {
        if (viewDto != null) {
            //工序类别
            if (StrUtil.isNotBlank(viewDto.getCategoryCode())) {
                viewDto.setCategoryCodeName(viewDto.getCategoryCode() + "-" + viewDto.getCategoryName());
            }

            //工序等级
            if (StrUtil.isNotBlank(viewDto.getProcessLevel())) {
                ProcessLevel processLevel = processLevelBiz.queryById(viewDto.getProcessLevel());
                if (processLevel != null) {
                    viewDto.setProcessLevelName(processLevel.getName());
                }
            }

            //视频和图片
            List<ProductFile> productFiles = fileBiz.queryList(DataProductFileQueryDto.builder().fileNode(FileNode.PROCESS_LIB.getCode()).linkId(viewDto.getId()).build());
            setFiles(viewDto, productFiles);
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataProcessLibViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            //工序等级
            Map<String, ProcessLevel> processLevelMap = getProcessLevelMap(viewDtoList);
            //工段
            Map<String, Workshop> workshopMap = getWorkshopMap(viewDtoList);
            //图片和视频
            Map<String, List<ProductFile>> fileMap = getFileMap(viewDtoList);
            //机种
            Map<String, DeviceType> deviceTypeMap = getDeviceTypeMap(viewDtoList);
            //针步类别
            Map<String, ClothingType> clothingTypeMap = getClothingTypeMap(viewDtoList);
            //款式类型
            Map<String, StyleClassify> styleClassifyMap = getStyleClassifyMap(viewDtoList);

            for (DataProcessLibViewDto viewDto : viewDtoList) {
                //工序类别
                if (StrUtil.isNotBlank(viewDto.getCategoryCode())) {
                    viewDto.setCategoryCodeName(viewDto.getCategoryCode() + "-" + viewDto.getCategoryName());
                }

                //工序等级
                initProcessLevel(viewDto, processLevelMap);
                //工段
                initWorkshopData(viewDto, workshopMap);
                //图片和视频
                initFile(viewDto, fileMap);

                //机种
                initDeviceType(viewDto, deviceTypeMap);
                //针步类别
                initClothingType(viewDto, clothingTypeMap);

                initStyleType(viewDto, styleClassifyMap);
            }
        }
    }

    /**
     * init样式类型
     *
     * @param viewDto          查看dto
     * @param styleClassifyMap 样式分类图
     */
    private void initStyleType(DataProcessLibViewDto viewDto, Map<String, StyleClassify> styleClassifyMap) {
        if (CollUtil.isNotEmpty(styleClassifyMap)) {
            StyleClassify styleClassify = styleClassifyMap.get(viewDto.getStyleType());
            if (styleClassify != null) {
                viewDto.setStyleTypeName(styleClassify.getName());
            }
        }
    }

    /**
     * init服装类型
     *
     * @param viewDto         查看dto
     * @param clothingTypeMap 服装类型图
     */
    private void initClothingType(DataProcessLibViewDto viewDto, Map<String, ClothingType> clothingTypeMap) {
        if (CollUtil.isNotEmpty(clothingTypeMap) && clothingTypeMap.containsKey(viewDto.getClothingTypeCode())) {
            viewDto.setClothingTypeName(clothingTypeMap.get(viewDto.getClothingTypeCode()).getName());
        }
    }

    /**
     * init设备类型
     *
     * @param viewDto       查看dto
     * @param deviceTypeMap 设备类型图
     */
    private void initDeviceType(DataProcessLibViewDto viewDto, Map<String, DeviceType> deviceTypeMap) {
        if (CollUtil.isNotEmpty(deviceTypeMap)) {
            DeviceType deviceType = deviceTypeMap.get(viewDto.getMachineType());
            if (deviceType != null) {
                viewDto.setMachineName(deviceType.getTypeName());
            }
        }
    }

    /**
     * init文件
     *
     * @param viewDto 查看dto
     * @param fileMap 文件映射
     */
    private void initFile(DataProcessLibViewDto viewDto, Map<String, List<ProductFile>> fileMap) {
        if (CollUtil.isNotEmpty(fileMap)) {
            List<ProductFile> productFileList = fileMap.get(viewDto.getId());
            setFiles(viewDto, productFileList);
        }
    }

    /**
     * init车间
     *
     * @param viewDto     查看dto
     * @param workshopMap 车间地图
     */
    private void initWorkshopData(DataProcessLibViewDto viewDto, Map<String, Workshop> workshopMap) {
        if (CollUtil.isNotEmpty(workshopMap) && StrUtil.isNotBlank(viewDto.getWorkshop())) {
            Workshop workshop = workshopMap.get(viewDto.getWorkshop());
            if (workshop != null) {
                viewDto.setWorkshopName(workshop.getName());
                viewDto.setWorkshopCode(workshop.getCode());
            }
        }
    }

    /**
     * 初始化进程级别
     *
     * @param viewDto         查看dto
     * @param processLevelMap 过程级图
     */
    private void initProcessLevel(DataProcessLibViewDto viewDto, Map<String, ProcessLevel> processLevelMap) {
        if (CollUtil.isNotEmpty(processLevelMap) && StrUtil.isNotBlank(viewDto.getProcessLevel())) {
            ProcessLevel processLevel = processLevelMap.get(viewDto.getProcessLevel());
            if (processLevel != null) {
                viewDto.setProcessLevelName(processLevel.getName());
            }
        }
    }

    /**
     * 获取样式分类图
     *
     * @param viewDtoList 查看dto列表
     * @return {@link Map }<{@link String }, {@link StyleClassify }>
     */
    private Map<String, StyleClassify> getStyleClassifyMap(List<DataProcessLibViewDto> viewDtoList) {
        Map<String, StyleClassify> styleClassifyMap = null;
        List<String> styleTypeList = viewDtoList.stream().map(DataProcessLibViewDto::getStyleType).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(styleTypeList)) {
            List<StyleClassify> styleClassifies = styleClassifyBiz.queryList(DataStyleClassifyQueryDto.builder().idList(styleTypeList).build());
            if (CollUtil.isNotEmpty(styleClassifies)) {
                styleClassifyMap = styleClassifies.stream().collect(Collectors.toMap(StyleClassify::getId, Function.identity()));
            }
        }
        return styleClassifyMap;
    }

    /**
     * 获取服装类型图
     *
     * @param viewDtoList 查看dto列表
     * @return {@link Map }<{@link String }, {@link ClothingType }>
     */
    private Map<String, ClothingType> getClothingTypeMap(List<DataProcessLibViewDto> viewDtoList) {
        List<String> clothingTypeCodeList = viewDtoList.stream().map(DataProcessLibViewDto::getClothingTypeCode).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ClothingType> clothingTypeMap = null;
        if (CollUtil.isNotEmpty(clothingTypeCodeList)) {
            List<ClothingType> clothingTypes = clothingTypeBiz.queryList(ClothingTypeQueryDto.builder().idList(clothingTypeCodeList).build());
            if (CollUtil.isNotEmpty(clothingTypes)) {
                clothingTypeMap = clothingTypes.stream().collect(Collectors.toMap(ClothingType::getId, Function.identity()));
            }
        }
        return clothingTypeMap;
    }

    /**
     * 获取设备类型映射
     *
     * @param viewDtoList 查看dto列表
     * @return {@link Map }<{@link String }, {@link DeviceType }>
     */
    private Map<String, DeviceType> getDeviceTypeMap(List<DataProcessLibViewDto> viewDtoList) {
        Map<String, DeviceType> deviceTypeMap = null;
        List<String> machinTypeIdList = viewDtoList.stream().map(DataProcessLibViewDto::getMachineType).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(machinTypeIdList)) {
            List<DeviceType> deviceTypeList = deviceTypeBiz.queryList(DataDeviceTypeQueryDto.builder().idList(machinTypeIdList).build());
            if (CollUtil.isNotEmpty(deviceTypeList)) {
                deviceTypeMap = deviceTypeList.stream().collect(Collectors.toMap(DeviceType::getId, Function.identity()));
            }

        }
        return deviceTypeMap;
    }

    /**
     * 获取文件映射
     *
     * @param viewDtoList 查看dto列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ProductFile }>>
     */
    private Map<String, List<ProductFile>> getFileMap(List<DataProcessLibViewDto> viewDtoList) {
        List<String> idList = viewDtoList.stream().map(DataProcessLibViewDto::getId).toList();
        Map<String, List<ProductFile>> fileMap = null;
        if (CollUtil.isNotEmpty(idList)) {
            List<ProductFile> productFiles = fileBiz.queryList(DataProductFileQueryDto.builder().fileNode(FileNode.PROCESS_LIB.getCode()).linkIdList(idList).build());
            if (CollUtil.isNotEmpty(productFiles)) {
                fileMap = productFiles.stream().collect(Collectors.groupingBy(ProductFile::getLinkId));
            }
        }
        return fileMap;
    }

    /**
     * 获取车间地图
     *
     * @param viewDtoList 查看dto列表
     * @return {@link Map }<{@link String }, {@link Workshop }>
     */
    private Map<String, Workshop> getWorkshopMap(List<DataProcessLibViewDto> viewDtoList) {
        List<String> workshopIdList = viewDtoList.stream().map(DataProcessLibViewDto::getWorkshop).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, Workshop> workshopMap = null;
        if (CollUtil.isNotEmpty(workshopIdList)) {
            List<Workshop> workshops = workshopBiz.queryList(DataWorkshopQueryDto.builder().idList(workshopIdList).build());
            if (CollUtil.isNotEmpty(workshops)) {
                workshopMap = workshops.stream().collect(Collectors.toMap(Workshop::getId, Function.identity()));
            }
        }
        return workshopMap;
    }

    /**
     * 获取流程级映射
     *
     * @param viewDtoList 查看dto列表
     * @return {@link Map }<{@link String }, {@link ProcessLevel }>
     */
    private Map<String, ProcessLevel> getProcessLevelMap(List<DataProcessLibViewDto> viewDtoList) {
        List<String> processIsList = viewDtoList.stream().map(DataProcessLibViewDto::getProcessLevel).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, ProcessLevel> processLevelMap = null;
        if (CollUtil.isNotEmpty(processIsList)) {
            List<ProcessLevel> processLevelList = processLevelBiz.queryList(DataProcessLevelQueryDto.builder().idList(processIsList).build());
            if (CollUtil.isNotEmpty(processLevelList)) {
                processLevelMap = processLevelList.stream().collect(Collectors.toMap(ProcessLevel::getId, Function.identity()));
            }
        }
        return processLevelMap;
    }

    /**
     * 写入图片和视频
     *
     * @param viewDto         查看dto
     * @param productFileList 产品文件列表
     */
    private void setFiles(DataProcessLibViewDto viewDto, List<ProductFile> productFileList) {
        if (CollUtil.isNotEmpty(productFileList)) {
            viewDto.setImageList(productFileList.stream().filter(i -> FileType.IMAGE.getCode().equals(i.getFileType())).map(ProductFile::getUrl).toList());
            viewDto.setVideoList(productFileList.stream().filter(i -> FileType.VIDEO.getCode().equals(i.getFileType())).map(ProductFile::getUrl).toList());
        }
    }

    /**
     * 将文件数据落库
     *
     * @param imageList    图像列表
     * @param videoList    视频列表
     * @param processLibId 进程库id
     * @return {@link Boolean}
     */
    private Boolean addFile(List<String> imageList, List<String> videoList, String processLibId) {
        List<DataProductFileAddDto> addDtoList = assemblyFileList(imageList, FileNode.PROCESS_LIB.getCode(), FileType.IMAGE.getCode(), processLibId);
        addDtoList.addAll(assemblyFileList(videoList, FileNode.PROCESS_LIB.getCode(), FileType.VIDEO.getCode(), processLibId));
        if (CollUtil.isNotEmpty(addDtoList)) {
            return fileBiz.batchAdd(addDtoList);
        }
        return true;
    }


    /**
     * 删除文件列表
     *
     * @param processLibId 进程库id
     */
    private void removeFileList(String processLibId) {
        fileBiz.remove(new QueryWrapper<ProductFile>().lambda().eq(ProductFile::getFileNode, FileNode.PROCESS_LIB.getCode()).eq(ProductFile::getLinkId, processLibId));
    }

    /**
     * 拼接文件数据列表
     *
     * @param fileList     文件列表
     * @param fileNode     文件节点
     * @param fileType     文件类型
     * @param processLibId 进程库id
     * @return {@link List}<{@link DataProductFileAddDto}>
     */
    private List<DataProductFileAddDto> assemblyFileList(List<String> fileList, String fileNode, String fileType, String processLibId) {
        List<DataProductFileAddDto> addDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(fileList)) {
            for (String image : fileList) {
                DataProductFileAddDto tmpAddDto = new DataProductFileAddDto();
                tmpAddDto.setFileNode(fileNode);
                tmpAddDto.setLinkId(processLibId);
                tmpAddDto.setFileType(fileType);
                tmpAddDto.setUrl(image);
                addDtoList.add(tmpAddDto);
            }
        }
        return addDtoList;
    }

    public String getPath(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {

            path = Coefficient.WPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }

        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }


    /**
     * code 字段获取效验
     *
     * @param isTag 是否同安逻辑(true:是|false:否)
     */
    public void codeCheck(List<DataProcessLibAddDto> list, Boolean isTag) {
        List<Component> componentList = componentBiz.queryList(DataComponentQueryDto.builder().build());
        List<StyleClassify> styleClassifyList = styleClassifyBiz.queryList(DataStyleClassifyQueryDto.builder().build());
        List<DeviceType> deviceTypeList = deviceTypeBiz.queryList(DataDeviceTypeQueryDto.builder().build());
        List<Workshop> workshopList = workshopBiz.queryList(DataWorkshopQueryDto.builder().build());
        List<DictionaryDetail> knittingList = dataDictionaryDetailBiz.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.KNITTING.getCode()).build());
        List<ClothingType> clothingTypeList = clothingTypeBiz.queryList(ClothingTypeQueryDto.builder().build());
        List<ProcessLevel> processLevelList = processLevelBiz.queryList(DataProcessLevelQueryDto.builder().build());
        List<DictionaryDetail> ProcessCategoryList = dataDictionaryDetailBiz.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.PROCESS_CATEGORY.getCode()).build());

        List<String> stringList = new ArrayList<>();


        checkName(list, stringList);
        checkCode(list, isTag, stringList);
        if (isTag) {
            //对工序类别做非空校验
            List<DataProcessLibAddDto> checkProcessCategoryList = list.stream().filter(dataProcessLibAddDto ->
                    StrUtil.isBlank(dataProcessLibAddDto.getCategoryCode())).toList();
            if (CollUtil.isNotEmpty(checkProcessCategoryList)) {
                throw new CheckedException("记录中工序分类存在空值");
            }
        }

        list.forEach(processLibImportVo -> {
            //工序类别
            checkCategory(isTag, processLibImportVo, ProcessCategoryList, stringList);
            //工序等级
            checkProcessLevel(processLibImportVo, processLevelList, stringList);
            //针布类别
            checkClothingType(processLibImportVo, clothingTypeList, stringList);
            //针梭织
            checkKnitting(processLibImportVo, knittingList, stringList);
            //款式类型
            checkStyleType(processLibImportVo, styleClassifyList, stringList);
            //部件
            checkComponent(processLibImportVo, componentList, stringList);
            //工段
            checkWorkshop(processLibImportVo, workshopList, stringList);
            //机种
            checkMachineType(processLibImportVo, deviceTypeList, stringList);
        });

        if (CollUtil.isNotEmpty(stringList)) {
            throw new CheckedException(stringList.stream().map(String::valueOf).collect(Collectors.joining(",")));
        }
    }

    private static void checkMachineType(DataProcessLibAddDto processLibImportVo, List<DeviceType> deviceTypeList, List<String> stringList) {
        if (StrUtil.isNotBlank(processLibImportVo.getMachineName())) {
            DeviceType deviceType = deviceTypeList.stream().filter(s -> s.getTypeName().equals(processLibImportVo.getMachineName())).findFirst().orElse(null);
            if (deviceType != null) {
                processLibImportVo.setMachineType(deviceType.getId());
                processLibImportVo.setMachineTypeCode(deviceType.getTypeCode());
            } else {
                stringList.add(processLibImportVo.getMachineName() + "对应的code不存在");
            }
        }
    }

    private static void checkWorkshop(DataProcessLibAddDto processLibImportVo, List<Workshop> workshopList, List<String> stringList) {
        if (StrUtil.isNotBlank(processLibImportVo.getWorkshopName())) {
            Workshop workshop = workshopList.stream().filter(s -> s.getName().equals(processLibImportVo.getWorkshopName())).findFirst().orElse(null);
            if (workshop != null) {
                processLibImportVo.setWorkshop(workshop.getId());
                processLibImportVo.setWorkshopNo(workshop.getCode());
                processLibImportVo.setWorkshopCode(workshop.getCode());
            } else {
                stringList.add(processLibImportVo.getWorkshopName() + "对应的code不存在");
            }
        }
    }

    private static void checkComponent(DataProcessLibAddDto processLibImportVo, List<Component> componentList, List<String> stringList) {
        if (StrUtil.isNotBlank(processLibImportVo.getComponentName())) {
            Component component = componentList.stream().filter(s -> s.getName().equals(processLibImportVo.getComponentName())).findFirst().orElse(null);
            if (component != null) {
                processLibImportVo.setComponent(component.getId());
                processLibImportVo.setComponentCode(component.getCode());
            } else {
                stringList.add(processLibImportVo.getComponentName() + "对应的code不存在");
            }
        }
    }

    private static void checkStyleType(DataProcessLibAddDto processLibImportVo, List<StyleClassify> styleClassifyList, List<String> stringList) {
        if (StrUtil.isNotBlank(processLibImportVo.getStyleName())) {
            StyleClassify styleClassify = styleClassifyList.stream().filter(s -> s.getName().equals(processLibImportVo.getStyleName())).findFirst().orElse(null);
            if (styleClassify != null) {
                processLibImportVo.setStyleType(styleClassify.getId());
                processLibImportVo.setStyleTypeCode(styleClassify.getCode());
            } else {
                stringList.add(processLibImportVo.getStyleType() + "对应的code不存在");
            }
        }
    }

    private static void checkKnitting(DataProcessLibAddDto processLibImportVo, List<DictionaryDetail> knittingList, List<String> stringList) {
        if (StrUtil.isNotBlank(processLibImportVo.getKnittingName())) {
            DictionaryDetail dictionaryDetail = knittingList.stream().filter(s -> s.getDictName().equals(processLibImportVo.getKnittingName())).findFirst().orElse(null);
            if (dictionaryDetail != null) {
                processLibImportVo.setKnittingCode(dictionaryDetail.getId());
                processLibImportVo.setKnCode(dictionaryDetail.getDictCode());
            } else {
                stringList.add(processLibImportVo.getKnittingName() + "对应的code不存在");
            }
        }
    }

    private static void checkClothingType(DataProcessLibAddDto processLibImportVo, List<ClothingType> clothingTypeList, List<String> stringList) {
        if (StrUtil.isNotBlank(processLibImportVo.getClothingTypeName())) {
            ClothingType clothingType = clothingTypeList.stream().filter(s -> s.getName().equals(processLibImportVo.getClothingTypeName())).findFirst().orElse(null);
            if (clothingType != null) {
                processLibImportVo.setClothingTypeCode(clothingType.getId());
                processLibImportVo.setCtCode(clothingType.getCode());
            } else {
                stringList.add(processLibImportVo.getClothingTypeName() + "对应的code不存在");
            }
        }
    }

    private static void checkProcessLevel(DataProcessLibAddDto processLibImportVo, List<ProcessLevel> processLevelList, List<String> stringList) {
        if (StrUtil.isNotBlank(processLibImportVo.getProcessLevel())) {
            ProcessLevel processLevel = processLevelList.stream().filter(s -> s.getName().equals(processLibImportVo.getProcessLevel())).findFirst().orElse(null);
            if (processLevel != null) {
                processLibImportVo.setProcessLevel(processLevel.getId());
                processLibImportVo.setDifficultyLevel(processLevel.getCoefficient());
            } else {
                stringList.add(processLibImportVo.getProcessLevel() + "对应的code不存在");
            }
        }
    }

    private static void checkCategory(Boolean isTag, DataProcessLibAddDto processLibImportVo, List<DictionaryDetail> ProcessCategoryList, List<String> stringList) {
        if (isTag && StrUtil.isNotBlank(processLibImportVo.getCategoryCode())) {
            DictionaryDetail processCategoryDetail = ProcessCategoryList.stream().filter(s -> s.getDictCode()
                    .equals(processLibImportVo.getCategoryCode())).findFirst().orElse(null);
            if (processCategoryDetail != null) {
                processLibImportVo.setCategoryCode(processCategoryDetail.getDictCode());
                processLibImportVo.setCategoryName(processCategoryDetail.getDictName());
            } else {
                stringList.add(processLibImportVo.getCategoryCode() + "对应的code不存在");
            }
        }
    }

    private void checkCode(List<DataProcessLibAddDto> list, Boolean isTag, List<String> stringList) {
        //对工序代码，工序名称做非空校验
        if (!isTag) {
            List<DataProcessLibAddDto> checkCodeList = list.stream().filter(dataProcessLibAddDto -> StrUtil.isBlank(dataProcessLibAddDto.getProcessCode())).toList();
            if (CollUtil.isNotEmpty(checkCodeList)) {
                throw new CheckedException("记录中工序代码存在空值");
            }
        }
        //工序代码重复性校验重构，新增工序名称重复性校验
        //1. 工序代码在表格内判定是否存在重复
        List<DataProcessLibAddDto> processLibAddDtoList = list.stream().filter(dataProcessLibAddDto -> StrUtil.isNotBlank(dataProcessLibAddDto.getProcessCode())).toList();
        if (CollUtil.isNotEmpty(processLibAddDtoList)) {
            processLibAddDtoList.stream().collect(Collectors.groupingBy(DataProcessLibAddDto::getProcessCode)).forEach((processCode, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    stringList.add("工序代码: " + processCode + " 在表格内重复");
                }
            });
        }

        //2. 工序代码在库内是否存在重复
        List<String> processCodeList = list.stream().map(DataProcessLibAddDto::getProcessCode).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(processCodeList)) {
            List<ProcessLib> processLibs = biz.queryList(DataProcessLibQueryDto.builder().processCodeList(processCodeList).build());
            if (CollUtil.isNotEmpty(processLibs)) {
                stringList.add("工序代码: " + processLibs.stream().map(ProcessLib::getProcessCode).filter(StrUtil::isNotBlank).distinct().toList() + " 在系统中已存在");
            }
        }
    }

    private void checkName(List<DataProcessLibAddDto> list, List<String> stringList) {
        //对工序名称做非空校验
        List<DataProcessLibAddDto> checkNameList = list.stream().filter(dataProcessLibAddDto -> StrUtil.isBlank(dataProcessLibAddDto.getProcessName())).toList();
        if (CollUtil.isNotEmpty(checkNameList)) {
            throw new CheckedException("记录中工序名称存在空值");
        }
        //3. 工序名称在表格内判定是否存在重复
        list.stream().collect(Collectors.groupingBy(DataProcessLibAddDto::getProcessName)).forEach((processName, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                stringList.add("工序名称: " + processName + " 在表格内重复");
            }
        });
        //4. 工序名称在库内判定是否存在重复
        List<String> processNameList = list.stream().map(DataProcessLibAddDto::getProcessName).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(processNameList)) {
            List<ProcessLib> processLibs = biz.queryList(DataProcessLibQueryDto.builder().processNameList(processNameList).build());
            if (CollUtil.isNotEmpty(processLibs)) {
                stringList.add("工序名称: " + processLibs.stream().map(ProcessLib::getProcessName).filter(StrUtil::isNotBlank).distinct().toList() + " 在系统中已存在");
            }
        }
    }

    /**
     * 生成编码
     */
    public String queryNumber(Long number) {
        String nb = number.toString();

        String start = null;

        if (nb.length() == 1) {
            start = "000" + nb;
        } else if (nb.length() == 2) {
            start = "00" + nb;
        } else if (nb.length() == 3) {
            start = "0" + nb;
        } else if (nb.length() == 4) {
            start = nb;
        } else {
            throw new CheckedException("位置格式错误");
        }
        return start;
    }

}

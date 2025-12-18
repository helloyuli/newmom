package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.csv.CsvImportUtil;
import cn.afterturn.easypoi.csv.entity.CsvImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.InstructFormBedClient;
import com.cnatii.mom.common.crop.client.InstructFormBedNumClient;
import com.cnatii.mom.common.crop.client.InstructFormMarkerPropClient;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.crop.TicketPrintStatus;
import com.cnatii.mom.common.enums.product.ProductInstructCropStatus;
import com.cnatii.mom.common.enums.product.ProductInstructCropType;
import com.cnatii.mom.common.enums.product.UpdateStatus;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedAddDto;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedNumAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.MarkerPropBedMapper;
import com.cnatii.mom.product.mapper.MarkerPropBedNumMapper;
import com.cnatii.mom.product.mapper.MarkerPropMapper;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.input.MarkerPropPostVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiMarkerProp;
import com.cnatii.mom.product.vo.input.poi.EasyPoiMarkerPropConver;
import com.cnatii.mom.product.vo.input.poi.EasyPoiSizeMarker;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * <p>
 * 唛架配比主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class MarkerPropServiceImpl implements MarkerPropService {
    private final MarkerPropBiz biz;

    private final MarkerPropBedBiz bedBiz;

    private final MarkerPropBedNumBiz bedNumBiz;

    private final MarkerPropBatchBiz markerPropBatchBiz;

    private final OrderBiz orderBiz;

    private final OrderDetailsService orderDetailsService;

    @Resource
    private DataSizeClient dataSizeClient;

    private final ModelSizeBiz modelSizeBiz;

    private final CropPlanTimesDetailBiz cropPlanTimesDetailBiz;

    private final CommonLogic commonLogic;

    private final CropPlanTimesBiz cropPlanTimesBiz;

    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelColourGroupService modelColourGroupService;

    private final ModelBomBiz modelBomBiz;
    private final ModelBomItemBiz modelBomItemBiz;
    private final ModelBiz modelBiz;

    private final OrderDetailsBiz orderDetailsBiz;

    @Resource
    private MarkerPropBedService markerPropBedService;
    @Resource
    private DataMergingRuleCountryClient dataMergingRuleCountryClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private MarkerPropImportService markerPropImportService;

    @Resource
    private InstructCropBiz instructCropBiz;

    @Resource
    private InstructFormMarkerPropClient instructFormMarkerPropClient;

    @Resource
    private InstructFormBedClient instructFormBedClient;

    @Resource
    private InstructFormBedNumClient instructFormBedNumClient;


    @Resource
    private ModelBomService modelBomService;

    @Resource
    private InstructSettingOrderBiz instructSettingOrderBiz;

    @Resource
    private MarkerPropArticleNoMergeBiz markerPropArticleNoMergeBiz;

    @Resource
    @Lazy
    private MarkerPropBedNumService markerPropBedNumService;

    @Autowired
    public MarkerPropServiceImpl(MarkerPropBiz biz,
                                 MarkerPropBedBiz bedBiz,
                                 MarkerPropBedNumBiz bedNumBiz,
                                 MarkerPropBatchBiz markerPropBatchBiz, OrderBiz orderBiz, OrderDetailsService orderDetailsService,
                                 CropPlanTimesDetailBiz cropPlanTimesDetailBiz,
                                 CommonLogic commonLogic,
                                 CropPlanTimesBiz cropPlanTimesBiz,
                                 ModelColourGroupBiz modelColourGroupBiz,
                                 ModelBomBiz modelBomBiz,
                                 ModelSizeBiz modelSizeBiz, ModelColourGroupService modelColourGroupService, ModelBomItemBiz modelBomItemBiz, ModelBiz modelBiz, OrderDetailsBiz orderDetailsBiz) {
        this.biz = biz;
        this.bedBiz = bedBiz;
        this.bedNumBiz = bedNumBiz;
        this.markerPropBatchBiz = markerPropBatchBiz;
        this.orderBiz = orderBiz;
        this.orderDetailsService = orderDetailsService;
        this.cropPlanTimesDetailBiz = cropPlanTimesDetailBiz;
        this.commonLogic = commonLogic;
        this.cropPlanTimesBiz = cropPlanTimesBiz;
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelBomBiz = modelBomBiz;
        this.modelSizeBiz = modelSizeBiz;
        this.modelColourGroupService = modelColourGroupService;
        this.modelBomItemBiz = modelBomItemBiz;
        this.modelBiz = modelBiz;
        this.orderDetailsBiz = orderDetailsBiz;
    }

    /**
     * 新增布种
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public String create(MarkerPropAddDto addDto) {
        if (StrUtil.isBlank(addDto.getBatchId())) {
            throw new ServiceException("批次主键未传:batchId");
        }
        //防止前端乱给数据
        if (StrUtil.isNotBlank(addDto.getProductInstructCropId())) {
            addDto.setProductInstructCropId(null);
        }

        MarkerPropQueryDto propQueryDto = MarkerPropQueryDto.builder()
                .partCode(addDto.getPartCode())
                //做兼容，裁剪指令单主键批次两者只有一个
                .eqBatchId(addDto.getBatchId())
                .productInstructCropId(addDto.getProductInstructCropId())
                .articleNoList(addDto.getArticleNoList())
                .oldArticleNo(addDto.getArticleNo()).build();
        if (StrUtil.isNotBlank(addDto.getSelectPartCode())){
            propQueryDto.setLikeSelectPartCode(addDto.getPartCode());
            propQueryDto.setPartCode(null);
        }
        List<MarkerProp> markerProps = biz.queryList(propQueryDto);
        if (CollUtil.isNotEmpty(markerProps)) {
            throw new ServiceException("货号布种重复");
        }

        return handleAddMarkerProp(addDto,true);
    }


    /**
     * (同安新接口)新增唛架配比主表
     *
     * @param addDto
     * @return
     */
    public String taCreateNaw(MarkerPropAddDto addDto) {
        if (StrUtil.isBlank(addDto.getProductInstructCropId())) {
            throw new ServiceException("裁剪指令单主键未传:productInstructCropId");
        }
        //防止前端乱给东西，后面这个值，前端传了，就清空，不然后面查询的时候会出问题
        if (StrUtil.isNotBlank(addDto.getBatchId())) {
            addDto.setBatchId(null);
        }
        addDto.setCropDetailStatus(ProductInstructCropStatus.WAIT_MARKER.getValue());
        addDto.setArticleNoList(Arrays.stream(addDto.getArticleNo().split("/")).toList());
//        addDto.setSelectPartCode(addDto.getPartCode());
//        addDto.setPartCode(null);


        MarkerPropQueryDto propQueryDto = MarkerPropQueryDto.builder()
                .partCode(addDto.getPartCode())
                //做兼容，裁剪指令单主键批次两者只有一个
                .eqBatchId(addDto.getBatchId())
                .productInstructCropId(addDto.getProductInstructCropId())
//                .articleNoList(addDto.getArticleNoList())
                .build();
        if (StrUtil.isNotBlank(addDto.getSelectPartCode())){
            propQueryDto.setLikeSelectPartCode(addDto.getPartCode());
            propQueryDto.setPartCode(null);
        }

        //查询该裁剪指令单下，该货号是否已生成布种
        List<MarkerProp> markerProps = biz.queryList(propQueryDto);
        if (CollUtil.isNotEmpty(markerProps)) {
            boolean anyMatch = markerProps.stream()
                    .anyMatch(f -> addDto.getArticleNoList().stream().anyMatch(articleNo -> f.getArticleNo().contains(articleNo)));
            if (anyMatch){
                throw new ServiceException("货号布种重复");
            }
        }

        //新增唛架布种处理
        return handleAddMarkerProp(addDto,false);
    }


    /**
     * 批量新增唛架布种同安
     *
     * @param markerPropPostVo
     * @return
     */
    @Override
    public String batchTaCreateNaw(MarkerPropPostVo markerPropPostVo) {

        if (StrUtil.isBlank(markerPropPostVo.getProductInstructCropId())
                || StrUtil.isBlank(markerPropPostVo.getArticleNo())
                || CollUtil.isEmpty(markerPropPostVo.getMarkerPropList())) {
            throw new ServiceException("裁剪指令单主键未传:productInstructCropId,货号必填:articleNo,新增唛架必填:markerPropList");
        }

        //查询指令单
        InstructCrop instructCrop = instructCropBiz.queryById(markerPropPostVo.getProductInstructCropId());
        if (instructCrop == null) {
            throw new ServiceException("裁剪指令单不存在");
        }

        //转换数据
        List<MarkerPropPostVo> postVoMarkerPropList = markerPropPostVo.getMarkerPropList();
        List<MarkerPropAddDto> addDtoList = MarkerPropMapper.INSTANCE.postListVo2Dto(postVoMarkerPropList);
        addDtoList.forEach(addDto -> {
            //数据设置
            addDto.setStyleId(instructCrop.getModelId());
            addDto.setProductInstructCropId(markerPropPostVo.getProductInstructCropId());
            addDto.setArticleNo(markerPropPostVo.getArticleNo());
        });

        String returnFlag = "";
        for (MarkerPropAddDto markerPropAddDto : addDtoList) {
            markerPropAddDto.setSelectPartCode(markerPropAddDto.getPartCode());
            returnFlag = this.taCreateNaw(markerPropAddDto);
        }

        return returnFlag;
    }

    /**
     * 同安接口-合并新增
     * @param markerPropPostVo
     * @return
     */
    @Override
    public String mergeTaCreateNaw(MarkerPropPostVo markerPropPostVo){

        if (StrUtil.isBlank(markerPropPostVo.getProductInstructCropId())
                || StrUtil.isBlank(markerPropPostVo.getArticleNo())
                || CollUtil.isEmpty(markerPropPostVo.getMarkerPropList())) {
            throw new ServiceException("裁剪指令单主键未传:productInstructCropId,货号必填:articleNo,新增唛架必填:markerPropList");
        }
        //查询指令单
        InstructCrop instructCrop = instructCropBiz.queryById(markerPropPostVo.getProductInstructCropId());
        if (instructCrop == null) {
            throw new ServiceException("裁剪指令单不存在");
        }

        //转换数据
        List<MarkerPropPostVo> postVoMarkerPropList = markerPropPostVo.getMarkerPropList();


        List<String> articleNoList = Arrays.stream(markerPropPostVo.getArticleNo().split("/")).toList();
        //查询并校验已保存过的唛架
        List<MarkerProp> markerPropList = biz.queryList(MarkerPropQueryDto.builder()
                .productInstructCropId(instructCrop.getId())
                .build());
        if (CollUtil.isNotEmpty(markerPropList)){

            boolean anyMatch = markerPropList.stream()
                    .filter(markerProp -> articleNoList.stream().anyMatch(articleNo -> markerProp.getArticleNo().contains(articleNo)))
                    .anyMatch(markerProp -> postVoMarkerPropList.stream()
                            .anyMatch(filterMarker -> markerProp.getSelectPartCode().contains(filterMarker.getPartCode())));

            if (anyMatch){
                throw new ServiceException("该裁剪指令单已存在该货号、款、部位的唛架布种");
            }
        }


        //查询款式bom —> 查询对应的bom里面对应物料的材料商是否一致匹配
        List<String> partCodeList = postVoMarkerPropList.stream().map(MarkerPropPostVo::getPartCode).toList();
        List<String> materialCodeList = postVoMarkerPropList.stream().map(MarkerPropPostVo::getMaterialCode).toList();
        List<ModelBomViewDto> bomViewDtoList = modelBomService.queryList(ModelBomQueryDto.builder()
                .modelId(instructCrop.getModelId())
//                .articleNo(markerPropPostVo.getArticleNo())
                .articleNoList(articleNoList)
                .partCodeList(partCodeList)
                .materialCodeList(materialCodeList)
                .build());
        //过滤bom对应的材料商数据
        Map<String, Map<String, String>> articleNoBomCustomerNameMap = bomViewDtoList.stream()
                .peek(p -> {
                    p.setCustomerName(StringUtils.defaultString(p.getCustomerName()));
                }).collect(Collectors.groupingBy(ModelBomViewDto::getColourArticleNo, Collectors.toMap(
                        m -> m.getColourArticleNo()
                                + "," + m.getPartCode()
                                + "," + m.getMaterialCode()
                                + "," + m.getItemColour(), ModelBomViewDto::getCustomerName, (k1, k2) -> k1)));


        articleNoList.forEach(articleNo -> {
            Map<String, String> bomCustomerNameMap = articleNoBomCustomerNameMap.get(articleNo);
            postVoMarkerPropList.forEach(postVoMarkerProp -> {
                postVoMarkerProp.setCustomerName(bomCustomerNameMap.get(markerPropPostVo.getArticleNo()
                        + "," + postVoMarkerProp.getPartCode()
                        + "," + postVoMarkerProp.getMaterialCode()
                        + "," + postVoMarkerProp.getItemColour()));
            });

            //校验选择的物料、颜色、供应商是否一直
            Map<String, List<MarkerPropPostVo>> grup = postVoMarkerPropList.stream()
                    .collect(Collectors.groupingBy(g ->
                            g.getMaterialCode()
                                    + "," + g.getItemColour()
                                    + "," + g.getCustomerName()));
            if (grup.size() != 1){
                throw new ServiceException("合并新增,选中的布种不属于同一物料、颜色、供应商");
            }
        });

//        //查询并校验已保存过的唛架
//        List<MarkerProp> markerPropList = biz.queryList(MarkerPropQueryDto.builder()
//                .productInstructCropId(instructCrop.getId())
//                .articleNo(markerPropPostVo.getArticleNo()).build());
//        if (CollUtil.isNotEmpty(markerPropList)){
//            boolean anyMatch = markerPropList.stream().anyMatch(markerProp -> postVoMarkerPropList.stream().anyMatch(filterMarker -> markerProp.getSelectPartCode().contains(filterMarker.getPartCode())));
//            if (anyMatch){
//                throw new ServiceException("该裁剪指令单已存在该货号、款、部位的唛架布种");
//            }
//        }


//        //查询款式bom —> 查询对应的bom里面对应物料的材料商是否一致匹配
//        List<String> partCodeList = postVoMarkerPropList.stream().map(MarkerPropPostVo::getPartCode).toList();
//        List<String> materialCodeList = postVoMarkerPropList.stream().map(MarkerPropPostVo::getMaterialCode).toList();
//        List<ModelBomViewDto> bomViewDtoList = modelBomService.queryList(ModelBomQueryDto.builder()
//                .modelId(instructCrop.getModelId())
////                .articleNo(markerPropPostVo.getArticleNo())
//                .articleNoList(articleNoList)
//                .partCodeList(partCodeList)
//                .materialCodeList(materialCodeList)
//                .build());
//        //过滤bom对应的材料商数据
//        Map<String, String> bomCustomerNameMap = bomViewDtoList.stream()
//                .peek(p -> {
//                    p.setCustomerName(StringUtils.defaultString(p.getCustomerName()));
//                })
//                .collect(Collectors.toMap(
//                        m -> m.getColourArticleNo()
//                                + "," + m.getPartCode()
//                                + "," + m.getMaterialCode()
//                                + "," + m.getItemColour(), ModelBomViewDto::getCustomerName, (k1, k2) -> k1));
//
//        postVoMarkerPropList.forEach(postVoMarkerProp -> {
//            postVoMarkerProp.setCustomerName(bomCustomerNameMap.get(markerPropPostVo.getArticleNo()
//                    + "," + postVoMarkerProp.getPartCode()
//                    + "," + postVoMarkerProp.getMaterialCode()
//                    + "," + postVoMarkerProp.getItemColour()));
//        });
//
//        //校验选择的物料、颜色、供应商是否一直
//        Map<String, List<MarkerPropPostVo>> grup = postVoMarkerPropList.stream()
//                .collect(Collectors.groupingBy(g ->
//                        g.getMaterialCode()
//                        + "," + g.getItemColour()
//                        + "," + g.getCustomerName()));
//        if (grup.size() != 1){
//            throw new ServiceException("合并新增,选中的布种不属于同一物料、颜色、供应商");
//        }

        //合并裁剪新增布种处理
        MarkerPropPostVo propPostVo = postVoMarkerPropList.get(0);
        MarkerPropAddDto propAddDto = MarkerPropMapper.INSTANCE.postVo2Dto(propPostVo);
        propAddDto.setStyleId(instructCrop.getModelId());
        propAddDto.setProductInstructCropId(markerPropPostVo.getProductInstructCropId());
        propAddDto.setArticleNo(markerPropPostVo.getArticleNo());

        List<String> sortedPartCodeList = partCodeList.stream().sorted().toList();
        propAddDto.setPartCode(sortedPartCodeList.get(0));
        propAddDto.setPartCodeMemo(sortedPartCodeList.stream().filter(f -> !f.equals(propAddDto.getPartCode())).collect(Collectors.joining("/")));

//        propAddDto.setPartCode(postVoMarkerPropList.stream().map(MarkerPropPostVo::getPartCode).collect(Collectors.joining("/")));
//        propAddDto.setPartCodeList(postVoMarkerPropList.stream().map(MarkerPropPostVo::getPartCode).toList());

        return this.taCreateNaw(propAddDto);

//        return "true";
//        return this.taCreateNaw(propAddDto);
    }

    /**
     * 新增唛架布种处理
     *
     * @param addDto
     * @return
     */
    private String handleAddMarkerProp(MarkerPropAddDto addDto,Boolean suitQueryStatus) {

        //查询新增布种的套装标识，有些布种对应的套装只有一个的
        List<String> partCodeList = new ArrayList();
        if (CollUtil.isNotEmpty(addDto.getPartCodeList())){
            partCodeList = addDto.getPartCodeList();
        }else {
            partCodeList = Collections.singletonList(addDto.getPartCode());
        }
        List<ModelBomViewDto> modelBomViewDtoList = modelBomBiz.selectByPartCode(partCodeList, addDto.getArticleNo(), addDto.getStyleId());
        List<String> suitList = modelBomViewDtoList.stream()
                .filter(f -> StrUtil.isNotBlank(f.getSuitType())).map(m -> Arrays.stream(m.getSuitType().split(",")).collect(Collectors.toList()))
                .flatMap(Collection::stream)
                .distinct().toList();

        //查询货号

        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().modelId(addDto.getStyleId()).oldArticleNo(addDto.getArticleNo()).oldArticleNoList(addDto.getArticleNoList()).build();
        if (CollUtil.isNotEmpty(addDto.getArticleNoList())){
            colourGroupQueryDto.setOldArticleNo(null);
        }
        if (CollUtil.isNotEmpty(suitList) && suitQueryStatus) {
            colourGroupQueryDto.setSuitList(suitList);
        }
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(colourGroupQueryDto);
        //新增唛架布种
        List<MarkerPropAddDto> propAddDtos = new ArrayList<>();

        if (CollUtil.isNotEmpty(addDto.getArticleNoList()) && addDto.getArticleNoList().size() > 1){
            ModelColourGroup modelColourGroup = modelColourGroups.get(0);
            MarkerPropAddDto markerPropAddDto = BeanUtil.copyProperties(addDto, MarkerPropAddDto.class);
            markerPropAddDto.setOldArticleNo(markerPropAddDto.getArticleNoList().stream().collect(Collectors.joining("/")));
            markerPropAddDto.setArticleNo(markerPropAddDto.getArticleNoList().stream().collect(Collectors.joining("/")));
            markerPropAddDto.setSuit(modelColourGroup.getSuit());
            markerPropAddDto.setSeparateStatus(Boolean.FALSE);
            //布种查询字段设置
            String selectPartCode = markerPropAddDto.getPartCode();
            if (StrUtil.isNotBlank(markerPropAddDto.getPartCodeMemo())) {
                selectPartCode = selectPartCode + "/" + markerPropAddDto.getPartCodeMemo();
            }
            markerPropAddDto.setSelectPartCode(selectPartCode);
            propAddDtos.add(markerPropAddDto);

        }else {
            //兼容套装标识,查询是否多个货号，如果是，需要同步新增多条套装货号的唛架布种
            for (ModelColourGroup modelColourGroup : modelColourGroups) {
                MarkerPropAddDto markerPropAddDto = BeanUtil.copyProperties(addDto, MarkerPropAddDto.class);
                markerPropAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
                markerPropAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                markerPropAddDto.setSuit(modelColourGroup.getSuit());
                markerPropAddDto.setSeparateStatus(Boolean.FALSE);

                //布种查询字段设置
                String selectPartCode = markerPropAddDto.getPartCode();
                if (StrUtil.isNotBlank(markerPropAddDto.getPartCodeMemo())) {
                    selectPartCode = selectPartCode + "/" + markerPropAddDto.getPartCodeMemo();
                }
                markerPropAddDto.setSelectPartCode(selectPartCode);

                propAddDtos.add(markerPropAddDto);
            }
        }
        List<MarkerProp> markerPropList = biz.batchAdd(propAddDtos);
        if (CollUtil.isEmpty(markerPropList)) {
            throw new ServiceException("新增布种失败");
        }
        return markerPropList.get(0).getId();
    }

    /**
     * 导入唛架
     *
     * @param file
     * @param batchId
     * @param styleId
     */
    @Override
    public void importMarker(MultipartFile file, String batchId, String styleId) {
        try {
            List<EasyPoiMarkerProp> propList = getEasyPoiMarkerProps(file);

            //过滤对应的货号数据信息
//            List<String> articleNoAbbrJoinList = propList.stream().map(EasyPoiMarkerProp::getArticleNoAbbrJoin).distinct().toList();
            List<String> articleNoAbbrJoinList = propList.stream()
                    .map(f -> StrUtil.isNotBlank(f.getArticleNoAbbrJoin()) ? f.getArticleNoAbbrJoin() : "")
                    .distinct()
                    .toList();

            Model model = modelBiz.queryById(styleId);

            //处理货号数据  todo 处理货号数据
            List<String> articleNoList = new ArrayList<>();
            Boolean allArticleNoBoolean = handleArticleNo(UpdateStatus.ADD.getValue(), batchId, styleId, articleNoAbbrJoinList, model, articleNoList);


            // 校验尺码 --> 只需要款式下面的尺码就好
            List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(styleId).build());
            if (CollUtil.isEmpty(modelSizeList)) {
                throw new ServiceException("未找到该款式对应尺码信息");
            }
            List<String> sizeNameList = modelSizeList.stream().map(ModelSize::getDataSizeName).toList();


            //根据唛架批次查询对应的国家订单数量 --> 查询批次关联的国家 与 订单的国家一一对应
            MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
            List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
            if (CollUtil.isEmpty(ruleCountryViewDtos)) {
                throw new ServiceException("找不到对应的国家信息");
            }
            List<String> countryIdList = ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();
            List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqStyleId(styleId).countryIdList(countryIdList).build());
            if (CollUtil.isEmpty(orders)) {
                throw new ServiceException("找不到对应的国家订单信息");
            }
            List<String> orderIdList = orders.stream().map(Order::getId).toList();

            //计算所有订单数量列表  ----> 根据货号查询对应的货号下面的订单数据
            List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsService.queryByModelIdAndColorList(styleId, articleNoList, orderIdList);
            Map<String, List<OrderDetailsViewDto>> orderDetailsArticleNoGroup = new HashMap<>();
            if (CollUtil.isNotEmpty(orderDetailsViewDtos)) {
                orderDetailsArticleNoGroup = orderDetailsViewDtos.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo));
            }


            //获取已导入的部位  ----> 根据货号条件查询已经导入过的部位信息
            List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().eqBatchId(batchId).eqStyleId(styleId).oldArticleNoList(articleNoList).build());

            Map<String, List<MarkerProp>> markerPropArticleNoGroup = new HashMap<>();
            Map<String, List<MarkerPropBedNum>> markerPropBedNumArticleNoGroupMap = new HashMap<>();
            if (CollUtil.isNotEmpty(markerProps)) {
                markerPropArticleNoGroup = markerProps.stream().collect(Collectors.groupingBy(MarkerProp::getArticleNo));
                List<String> markerPropIdList = markerProps.stream().map(MarkerProp::getId).toList();

                //计算当前所有已存在批次的数量列表
                List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerPropIdList).articleNoList(articleNoList).build());
                if (CollUtil.isNotEmpty(markerPropBedNums)) {
                    markerPropBedNumArticleNoGroupMap = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getArticleNo));
                }
            }

            //二次解析数据
            disassemblyPoiDto(propList);


            //
            Map<String, List<OrderDetailsViewDto>> finalOrderDetailsArticleNoGroup = orderDetailsArticleNoGroup;
            Map<String, List<MarkerProp>> finalMarkerPropArticleNoGroup = markerPropArticleNoGroup;
            Map<String, List<MarkerPropBedNum>> finalMarkerPropBedNumArticleNoGroupMap = markerPropBedNumArticleNoGroupMap;

            //校验尺码 --->导入唛架
            List<String> badSize = propList.stream().flatMap(a -> a.getSizeMarkers().stream()).map(EasyPoiSizeMarker::getMeasures).distinct()
                    .filter(item -> !sizeNameList.contains(item)).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(badSize)) {
                throw new ServiceException("未找到该款式对应:" + badSize + "尺码信息");
            }


            //对解析的数据进行筛选，只保留bom中存在部位的数据
            List<ModelBomViewDto> bomViewDtoList = modelBomBiz.selectByArticleNoList(styleId, articleNoList);
            if (CollUtil.isEmpty(bomViewDtoList)) {
                throw new CheckedException("当前导入的款式下，bom为空");
            }


            //忽略掉不在系统内基础数据的部位代码的数据
            List<String> allEscmPartCode = bomViewDtoList.stream().map(ModelBomViewDto::getPartCode).filter(StrUtil::isNotBlank).distinct().toList();
            propList = propList.stream().filter(i -> allEscmPartCode.contains(i.getPartCode())).toList();

            //校验部位代码是否重复
            long beforeCount = propList.stream().map(EasyPoiMarkerProp::getPartCode).filter(StrUtil::isNotBlank).distinct().count();
            long afterCount = propList.stream().filter(i -> StrUtil.isNotBlank(i.getPartCode())).map(i -> i.getPartCode().replaceAll("\\d", "")).distinct().count();
            if (afterCount != beforeCount) {
                throw new CheckedException("当前款式的BOM下MES部位代码存在重复");
            }
            //循环处理对应的货号数据
            for (String articleNo : articleNoList) {
                handleData(batchId, styleId, articleNo, finalMarkerPropArticleNoGroup, finalMarkerPropBedNumArticleNoGroupMap, finalOrderDetailsArticleNoGroup, allArticleNoBoolean, propList, model);
            }
            //唛架创建:XX款唛架已创建，请创建工作指令单 （接收人:销售订单创建人+角色为生管专员的员工。  接收方式:智行安踏+邮件）
            //款式
            //接收消息
            String content = model.getModelCode() + ",款唛架已创建，请创建工作指令单";
            //唛架导入推送
            markerImportPush(batchId, styleId, content, List.of(RoleEnum.SGZY.getName(), RoleEnum.MJS.getName()), "唛架创建");


        } catch (IOException e) {
            throw new ServiceException("导入文件发生异常");
        }
    }


    /**
     * 裁剪指令单导入唛架
     *
     * @param file                  裁剪任务导入文件
     * @param productInstructCropId 裁剪任务ID
     */
    @Override
    public void instructCropImportMarker(MultipartFile file, String productInstructCropId) {
        try {

            //1、查询工作指令单、校验工作指令单数据是否异常
            InstructCrop instructCrop = instructCropBiz.queryById(productInstructCropId);
            if (instructCrop == null) {
                throw new ServiceException("查询不到裁剪指令单数据:productInstructCropId");
            }
            if (!instructCrop.getInstructCropType().equals(ProductInstructCropType.ORDER.getValue())) {
                throw new ServiceException("导入唛架仅支持裁剪指令单为销售单类型的导入");
            }
            //2、导入数据解析
            List<EasyPoiMarkerProp> propList = getEasyPoiMarkerProps(file);
            //2.1、二次解析数据(解析具体的唛架数据)
            disassemblyPoiDto(propList);
            //3、查询款式相关数据
            //3.1、查询尺码
            checkSize(instructCrop, propList);

            //3.2、获取所有的货号
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(instructCrop.getModelId()).build());
            if (CollUtil.isEmpty(modelColourGroups)) {
                throw new CheckedException("当前款无货号信息");
            }
            List<String> articleNoList = modelColourGroups.stream().map(ModelColourGroup::getOldArticleNo).distinct().toList();

            //3.3、对解析的数据进行筛选，只保留bom中存在部位的数据
            List<ModelBomViewDto> bomViewDtoList = modelBomBiz.selectByArticleNoList(instructCrop.getModelId(), articleNoList);
            if (CollUtil.isEmpty(bomViewDtoList)) {
                throw new CheckedException("当前导入的款式下，bom为空");
            }
            //忽略掉不在系统内基础数据的部位代码的数据 (系统:A B C   导入:A B C D,需要过滤D)
            List<String> allEscmPartCode = bomViewDtoList.stream().map(ModelBomViewDto::getPartCode).filter(StrUtil::isNotBlank).distinct().toList();
            propList = propList.stream().filter(i -> allEscmPartCode.contains(i.getPartCode())).toList();

            //4、查询裁剪指令单订单数据
            List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().productInstructCropId(productInstructCropId).build());
            Map<String, Map<String, Long>> articleNoAndMeasureNumGroupMap = instructSettingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getArticleNo, Collectors.toMap(InstructSettingOrder::getMeasures, m -> m.getSumNum().longValue())));

            //5、查询历史数据
            //5.1、获取已导入的部位  ----> 校验重复导入布种信息
            Map<String, Set<String>> markerPropArticleNoGroup = getPropArticleNoGroup(instructCrop, articleNoList);

            //5.2、查询历史床次方便递增
//            long bedCode = bedBiz.totalCount(MarkerPropBedQueryDto.builder().productInstructCropId(instructCrop.getId()).build()) + 1;
//            AtomicLong bedCodeIncrease = new AtomicLong(bedCode);

            //6、循环处理对应的货号数据
            for (String articleNo : articleNoList) {
                //对应货号需要保存的数据
                Map<String, Long> orderSizeMap = articleNoAndMeasureNumGroupMap.get(articleNo);
                if (CollUtil.isEmpty(orderSizeMap)) {
                    //对应的订单没这个货号
                    continue;
                }

                //过滤出来包含的数据
                List<EasyPoiMarkerProp> easyPoiMarkerProps = propList.stream().filter(f -> {
                    //校验是否有包含这个货号数据 (importArticleNoList = 在：disassemblyPoiDto 方法中已经解析过了)
                    List<String> importArticleNoList = f.getArticleNoList();
                    if (CollUtil.isEmpty(importArticleNoList)) {
                        //如果没有设置对应货号，直接每个货号都可以导入
                        return true;
                    }
                    //articleNoAbbrJoin = -1,-2,-3,下面拼接之后的货号如果包含则导入，不包含不导入
                    //如果没有包含这个货号则返回不处理数据
                    return importArticleNoList.contains(articleNo);
                }).toList();
                if (CollUtil.isEmpty(easyPoiMarkerProps)) {
                    //为空不做导入处理
                    continue;
                }
                //唛架校验
                Set<String> checkPartCodeList = markerPropArticleNoGroup.get(articleNo);
                //最终需要导入的数据
                List<EasyPoiMarkerProp> poiMarkerProps = getEasyPoiMarkerProps(articleNo, easyPoiMarkerProps, checkPartCodeList, orderSizeMap);
                //保存数据
                if (CollUtil.isNotEmpty(poiMarkerProps)) {
                    poiMarkerProps.forEach(f -> {
                        f.setStorey(0);
                    });
                    saveMarkerData(poiMarkerProps, null, instructCrop.getId(), articleNo, instructCrop.getModelId(), true);
                }
            }
        } catch (IOException e) {
            throw new ServiceException("导入文件发生异常");
        }
    }

    private List<EasyPoiMarkerProp> getEasyPoiMarkerProps(String articleNo, List<EasyPoiMarkerProp> easyPoiMarkerProps, Set<String> checkPartCodeList, Map<String, Long> orderSizeMap) {
        List<EasyPoiMarkerProp> poiMarkerProps = new ArrayList<>();
        //处理层数(唛架按照布种分组，list等于对应的床次数据)
        easyPoiMarkerProps.stream().collect(Collectors.groupingBy(EasyPoiMarkerProp::getPartCode, LinkedHashMap::new, Collectors.toList()))
                .forEach((partCode, list) -> {
                    if (CollUtil.isNotEmpty(checkPartCodeList) && checkPartCodeList.contains(partCode)) {
                        throw new ServiceException("货号:" + articleNo + ",部位代码" + partCode + "请勿重复导入");
                    }
                    //层数计算 orderSizeMap = 该裁剪指令单对应货号下面的订单数量
                    markerPropQueryStorey(poiMarkerProps, new HashMap<>(), orderSizeMap, null, list);
                });

        //最终解析需要处理的唛架，没有返回异常
        if (CollUtil.isEmpty(poiMarkerProps)) {
            throw new ServiceException("导入唛架,货号或者尺码匹配不到订单数据");
        }
        return poiMarkerProps;
    }

    private Map<String, Set<String>> getPropArticleNoGroup(InstructCrop instructCrop, List<String> articleNoList) {
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder()
                .productInstructCropId(instructCrop.getId())
                .eqStyleId(instructCrop.getModelId())
                .oldArticleNoList(articleNoList)
                .build());
        Map<String, Set<String>> markerPropArticleNoGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(markerProps)) {
            markerPropArticleNoGroup = markerProps.stream().collect(Collectors.groupingBy(MarkerProp::getArticleNo, Collectors.mapping(MarkerProp::getPartCode, Collectors.toSet())));
        }
        return markerPropArticleNoGroup;
    }

    private void checkSize(InstructCrop instructCrop, List<EasyPoiMarkerProp> propList) {
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(instructCrop.getModelId()).build());
        if (CollUtil.isEmpty(modelSizeList)) {
            throw new ServiceException("未找到该款式对应尺码信息");
        }
        List<String> sizeNameList = modelSizeList.stream().map(ModelSize::getDataSizeName).toList();
        //校验尺码 --->导入唛架(款尺码: XS X  L XL,唛架:XS  X  L XL  S,需要将S校验抛异常)
        List<String> badSize = propList.stream().flatMap(a -> a.getSizeMarkers().stream()).map(EasyPoiSizeMarker::getMeasures).distinct()
                .filter(item -> !sizeNameList.contains(item)).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(badSize)) {
            throw new ServiceException("未找到该款式对应:" + badSize + "尺码信息");
        }
    }

    /**
     * 获取所有订单数量列表
     *
     * @param articleNo
     * @param finalMarkerPropBedNumArticleNoGroupMap
     * @return
     */
    private void handleData(String batchId, String styleId, String articleNo, Map<String, List<MarkerProp>> finalMarkerPropArticleNoGroup, Map<String, List<MarkerPropBedNum>> finalMarkerPropBedNumArticleNoGroupMap, Map<String, List<OrderDetailsViewDto>> finalOrderDetailsArticleNoGroup, Boolean allArticleNoBoolean, List<EasyPoiMarkerProp> propList, Model model) {
        //唛架校验
        List<MarkerProp> markerPropList = finalMarkerPropArticleNoGroup.get(articleNo);
        List<String> checkPartCodeList = new ArrayList<>();
        if (CollUtil.isNotEmpty(markerPropList)) {
            checkPartCodeList = markerPropList.stream().map(MarkerProp::getPartCode).distinct().toList();
        }

        //计算当前所有已存在批次的数量列表
        Map<String, List<MarkerPropBedNum>> partCodeMap = getListMap(articleNo, finalMarkerPropBedNumArticleNoGroupMap);

        //订单尺码数量
        //计算所有订单数量列表
//                Map<String, Long> orderSizeMap = null;
        List<OrderDetailsViewDto> detailsViewDtos = finalOrderDetailsArticleNoGroup.get(articleNo);
        if (CollUtil.isEmpty(detailsViewDtos)) {
            //对应的订单没这个货号
            return;
        }
        Map<String, Long> orderSizeMap = detailsViewDtos.stream().collect(Collectors.toMap(OrderDetailsViewDto::getMeasures, OrderDetailsViewDto::getSumNumber));


        //分布种去计算层数
        Map<String, List<MarkerPropBedNum>> finalPartCodeMap = partCodeMap;
        List<String> finalCheckPartCodeList = checkPartCodeList;


        //对应货号需要保存的数据

        //过滤出来包含的数据
        List<EasyPoiMarkerProp> easyPoiMarkerProps = getMarkerPropList(articleNo, allArticleNoBoolean, propList, model);

        List<EasyPoiMarkerProp> poiMarkerProps = new ArrayList<>();
        easyPoiMarkerProps.stream().collect(Collectors.groupingBy(EasyPoiMarkerProp::getPartCode)).forEach((partCode, list) -> {

            if (CollUtil.isNotEmpty(finalCheckPartCodeList) && finalCheckPartCodeList.contains(partCode)) {
                throw new ServiceException("货号:" + articleNo + ",部位代码" + partCode + "请勿重复导入");
            }

            //记录混排已排数量
            markerPropQueryStorey(poiMarkerProps, finalPartCodeMap, orderSizeMap, detailsViewDtos, list);
        });
        if (CollUtil.isEmpty(poiMarkerProps) || poiMarkerProps.size() == 0) {
            throw new ServiceException("导入唛架,货号或者尺码匹配不到订单数据");
        }


        log.info("导入条数：" + poiMarkerProps.size() + ",导入货号:" + articleNo);
        if (CollUtil.isNotEmpty(poiMarkerProps) && poiMarkerProps.size() > 0) {
            for (EasyPoiMarkerProp easyPoiMarkerProp : poiMarkerProps) {
                log.info("data : " + easyPoiMarkerProp.toString());
            }

            saveMarkerData(poiMarkerProps, batchId, null, articleNo, styleId, null);

        }
    }

    /**
     * 获取所有订单数量列表
     *
     * @param file
     * @return
     * @throws IOException
     */
    private List<EasyPoiMarkerProp> getEasyPoiMarkerProps(MultipartFile file) throws IOException {
        //获取比特流
        byte[] bytes = file.getBytes();
        if (ArrayUtil.isEmpty(bytes)) {
            throw new ServiceException("文件为空，无法导入");
        }
        //将比特流重新写入文件输入流
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        CsvImportParams params = new CsvImportParams();
        params.setEncoding("GBK");
        params.setTitleRows(0);
        params.setHeadRows(1);
        List<EasyPoiMarkerProp> propList = CsvImportUtil.importCsv(byteArrayInputStream, EasyPoiMarkerProp.class, params);
        //通过关键字段删除空行
        propList = propList.stream().filter(i -> StrUtil.isNotBlank(i.getImageName())).toList();
        if (CollUtil.isEmpty(propList)) {
            byteArrayInputStream.reset();
            List<EasyPoiMarkerPropConver> converList = CsvImportUtil.importCsv(byteArrayInputStream, EasyPoiMarkerPropConver.class, params);
            propList = MarkerPropMapper.INSTANCE.converList2EasyList(converList);
            propList = propList.stream().filter(i -> StrUtil.isNotBlank(i.getImageName())).toList();
        }
        if (CollUtil.isEmpty(propList)) {
            throw new ServiceException("导入数据为空");
        }
        //校验数据
        checkData(propList);
        return propList;
    }

    /**
     * 新生成码
     *
     * @param markerPropModifyDto
     * @return
     */
    @Override
    public Boolean newMakeCodeGenerate(MarkerPropModifyDto markerPropModifyDto) {
        //货号
        String articleNo = markerPropModifyDto.getArticleNo();
        //唛架批次
        String batchId = markerPropModifyDto.getBatchId();
        //唛架id
        String markerPropId = markerPropModifyDto.getId();


        if (StrUtil.isBlank(articleNo) || StrUtil.isBlank(batchId) || StrUtil.isBlank(markerPropId)) {
            throw new ServiceException("货号、批次、唛架不能为空");
        }

        //唛架主数据
        MarkerProp prop = biz.queryById(markerPropId);

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(prop.getStyleId()).build());
        //主身布种
        String indexPartCode = articleNoIndexPartCode.getOrDefault(prop.getArticleNo(), PartCodeStatus.INDEX.getValue());

        if (prop.getPartCode().equals(indexPartCode)) {
            throw new ServiceException("当前货号:" + articleNo + "通码计算只能是非" + indexPartCode + "布种");
        }

        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().oldArticleNo(articleNo).styleId(prop.getStyleId()).partCode(prop.getPartCode()).eqBatchId(batchId).build());

        AtomicBoolean returnBoolean = new AtomicBoolean(true);
        //通码设置(套装标识区分的货号来算，这边用循环查询吧，一般没)
        markerProps.forEach(markerProp -> {
            //设置通码排版设置
            setMakeCodeGenerate(batchId, markerPropId, returnBoolean, markerProp);
        });

        return returnBoolean.get();
    }

    /**
     * 设置通码排版设置
     *
     * @param batchId
     * @param markerPropId
     * @param returnBoolean
     * @param markerProp
     */
    private void setMakeCodeGenerate(String batchId, String markerPropId, AtomicBoolean returnBoolean, MarkerProp markerProp) {
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);

        List<MarkerPropBed> markerPropBedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().eqPropId(markerPropId).build());

        List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().eqPropId(markerPropId).build());
        if (CollUtil.isEmpty(markerPropBedNums) || markerPropBedNums.size() == 1) {
            throw new ServiceException("重新计算通码,单排不需要重新计算通码");
        }
        Map<String, List<MarkerPropBedNum>> markerPropBedNumByBedIdGroup = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
        //校验当前唛架下面有没有存在单排   ，通码可以多个床次混排，不能有单排

        //筛出对应合并规则国家
        List<DataMergingRuleCountryViewDto> countryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
        //通码设置 --> 层数需要重新计算，来源与订单数据
        OrderQueryDto orderQueryDto = OrderQueryDto.builder().orderBatch(markerPropBatch.getBatchNo()).orderBatchName(markerPropBatch.getBatchName()).styleId(markerProp.getStyleId()).countryIdList(countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList()).build();
        List<Order> orderList = orderBiz.queryList(orderQueryDto);
        //查询最新的订单数据
        List<OrderDetails> orderDeList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().eqArticleNo(markerProp.getOldArticleNo()).styleId(markerProp.getStyleId()).orderIdList(orderList.stream().map(Order::getId).toList()).build());

        Map<String, Long> measureMapEntryGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(orderDeList)) {
            measureMapEntryGroup = orderDeList.stream().sorted(Comparator.comparing(OrderDetails::getMeasures)).collect(Collectors.groupingBy(OrderDetails::getMeasures, Collectors.summingLong(OrderDetails::getNumber)));
        }


        //重新更改通码床次数据
        Map<String, Long> finalMeasureMapEntryGroup = measureMapEntryGroup;

        for (MarkerPropBed markerPropBed : markerPropBedList) {
            Integer bedMarker = markerPropBed.getMarker();

            List<MarkerPropBedNum> propBedNumList = markerPropBedNumByBedIdGroup.get(markerPropBed.getId());
            if (propBedNumList == null) {
                continue;
            }

            //订单数量按照订单那边的来计算,通码排版层数 = 定点数相加 除以唛架数
            int qualitySum = propBedNumList.stream().mapToInt(m -> {
                Long aLong = finalMeasureMapEntryGroup.get(m.getMeasures());
                return aLong == null ? 0 : aLong.intValue();
            }).sum();


            int storey = new BigDecimal(qualitySum).divide(new BigDecimal(bedMarker), 0, RoundingMode.UP).intValue();

            markerPropBed.setStorey(storey);
        }


        //通码状态设置
        markerProp.setMakeCodeStatus(Boolean.TRUE);
        boolean b = biz.updateById(markerProp) && bedBiz.updateBatchById(markerPropBedList);
        if (!b) {
            returnBoolean.set(false);
        }
    }

    /**
     * 取消通码标志
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void cancelCodeGenerate(MarkerPropModifyDto modifyDto) {
        biz.update(new LambdaUpdateWrapper<MarkerProp>().set(MarkerProp::getMakeCodeStatus, Boolean.FALSE)
                .eq(MarkerProp::getId, modifyDto.getId()));
    }

    /**
     * 检查并推送计划
     *
     * @param param
     * @return
     */
    @Override
    public List<ObjectNode> checkAndPush(String param) {
        JSONObject object = JSONUtil.parseObj(param);
        String batchId = getJSONObjectKey(object.getStr("batchId"), "唛架批次必填");

        //通过唛架批次id获取对应的款式货号等信息
        //需求：增加逻辑关联：点击检查并推送计划后，工作指令单才能选择款号进行制作
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);

        //查询bom数据
        List<String> partCodeList = new ArrayList<>();
        Map<String, ModelBom> modelBomMap = new HashMap<>();
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(markerPropBatch.getStyleId()).build());
        if (CollUtil.isNotEmpty(modelBomList)) {
            modelBomMap = modelBomList.stream().collect(Collectors.toMap(ModelBom::getId, Function.identity()));
            partCodeList.addAll(modelBomList.stream().map(ModelBom::getPartCode).filter(StrUtil::isNotBlank).distinct().toList());
        }

        // 查询bom明细数据 获取货号对应的布种
        Map<String, List<String>> modelBomItemColourPartCodeGroup = getArticleNoPartCodeMap(markerPropBatch, modelBomMap);

        //查询全部唛架
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().batchId(batchId).styleId(markerPropBatch.getStyleId()).build());
        //唛架尺码订单数量统计
        Map<String, Map<String, Long>> propIdAndMeasureQualityMap = new HashMap<>();
        //货号唛架分组
        Map<String, List<MarkerProp>> articleNoMarkerProp = new HashMap<>();
        //唛架布种
        List<String> markerPartCodeList = new ArrayList<>();
        getMarkerPropData(markerProps, markerPartCodeList, articleNoMarkerProp, propIdAndMeasureQualityMap);
        
        Map<String, Map<String, Long>> articleNoAndMeasureMapEntryGroup = new HashMap<>();
        //筛出对应合并规则国家
        List<DataMergingRuleCountryViewDto> countryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
        //通码设置 --> 层数需要重新计算，来源与订单数据
        OrderQueryDto orderQueryDto = OrderQueryDto.builder().orderBatch(markerPropBatch.getBatchNo()).orderBatchName(markerPropBatch.getBatchName()).styleId(markerPropBatch.getStyleId()).countryIdList(countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList()).build();
        List<Order> orderList = orderBiz.queryList(orderQueryDto);
        List<ObjectNode> messageNode = addRticleNoAndMeasureMapEntryGroup(orderList, markerPropBatch, articleNoAndMeasureMapEntryGroup);
        if (messageNode != null) {
            return messageNode;
        }

        //校验返回
        List<ObjectNode> returnList = new ArrayList<>();
        //1、订单尺码存在数量但无唛架信息。
        verifyMeasure(articleNoAndMeasureMapEntryGroup, articleNoMarkerProp, returnList, propIdAndMeasureQualityMap);
        //2、订单BOM存在布种信息，但无唛架信息
        verifyPartCode(partCodeList, markerPartCodeList, returnList);
        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(markerPropBatch.getStyleId()).build());
        //遍历唛架，检查非通码数量，判断订单数是否大于唛架排单合计数
        traverseMarkerProp(markerProps, modelBomItemColourPartCodeGroup, returnList, articleNoAndMeasureMapEntryGroup, propIdAndMeasureQualityMap, articleNoIndexPartCode);
        if (CollUtil.isEmpty(returnList)) {
            ObjectNode objectNode = createObjectNode("", "检查无异常");
            returnList.add(objectNode);
        }
        //如果数据正常，返回成功，并推送到智行安踏  (暂时不推)
        return returnList;
    }

    /**
     * 订单BOM存在布种信息，但无唛架信息
     * @param partCodeList
     * @param markerPartCodeList
     * @param returnList
     */
    private void verifyPartCode(List<String> partCodeList, List<String> markerPartCodeList, List<ObjectNode> returnList) {
        partCodeList.forEach(partCode -> {
            if (!markerPartCodeList.contains(partCode)) {
                ObjectNode objectNode = createObjectNode("#1677FF", "bom布种:" + partCode + "在唛架中不存在");
                returnList.add(objectNode);
            }
        });
    }

    /**
     * 校验 订单尺码存在数量但无唛架信息
     * @param articleNoAndMeasureMapEntryGroup
     * @param articleNoMarkerProp
     * @param returnList
     * @param propIdAndMeasureQualityMap
     */
    private void verifyMeasure(Map<String, Map<String, Long>> articleNoAndMeasureMapEntryGroup, Map<String, List<MarkerProp>> articleNoMarkerProp, List<ObjectNode> returnList, Map<String, Map<String, Long>> propIdAndMeasureQualityMap) {
        articleNoAndMeasureMapEntryGroup.forEach((articleNo, measureMapEntryGroup) -> {
            //获取与订单对应货号的唛架
            List<MarkerProp> markerPropList = articleNoMarkerProp.get(articleNo);
            if (CollUtil.isEmpty(markerPropList)) {
                ObjectNode objectNode = createObjectNode("", "货号:" + articleNo + "订单有数据,唛架没数据");
                returnList.add(objectNode);
                return;
            }
            //订单下面的尺码
            Set<String> orderMeasureSet = measureMapEntryGroup.keySet();
            //遍历唛架获取尺码比较
            markerPropList.forEach(markerProp -> {
                //唛架尺码订单数量
                Map<String, Long> markerMeasureQualityMap = propIdAndMeasureQualityMap.get(markerProp.getId());
                //遍历尺码
                if (markerMeasureQualityMap != null) {
                    //遍历订单尺码
                    orderMeasureSet.forEach(measure -> {
                        if (!markerMeasureQualityMap.containsKey(measure)) {
                            ObjectNode objectNode = createObjectNode("#F5222D", "货号:" + articleNo + "尺码" + measure + "在唛架布种中" + markerProp.getPartCode() + "没有对应数据");
                            returnList.add(objectNode);
                        }
                    });
                }
            });

        });
    }

    /**
     * 遍历唛架，检查非通码数量，判断订单数是否大于唛架排单合计数
     * @param markerProps
     * @param modelBomItemColourPartCodeGroup
     * @param returnList
     * @param articleNoAndMeasureMapEntryGroup
     * @param propIdAndMeasureQualityMap
     * @param articleNoIndexPartCode
     */
    private void traverseMarkerProp(List<MarkerProp> markerProps, Map<String, List<String>> modelBomItemColourPartCodeGroup, List<ObjectNode> returnList, Map<String, Map<String, Long>> articleNoAndMeasureMapEntryGroup, Map<String, Map<String, Long>> propIdAndMeasureQualityMap, Map<String, String> articleNoIndexPartCode) {
        for (MarkerProp markerProp : markerProps) {
            // 对应货号下的bom布种
            if (modelBomItemColourPartCodeGroup.containsKey(markerProp.getArticleNo())) {
                List<String> bomPartCodeList = modelBomItemColourPartCodeGroup.get(markerProp.getArticleNo());
                if (!bomPartCodeList.contains(markerProp.getPartCode())) {
                    ObjectNode objectNode = createObjectNode("", "货号:" + markerProp.getArticleNo() + "布种:" + markerProp.getPartCode() + "唛架有数据，但BOM信息没有");
                    returnList.add(objectNode);
                }
            }
            //3、订单尺码不存在订单数量，但是有唛架配比
            Map<String, Long> measureMapEntryGroup = articleNoAndMeasureMapEntryGroup.get(markerProp.getArticleNo());
            if (CollUtil.isEmpty(measureMapEntryGroup)) {
                ObjectNode objectNode = createObjectNode("", "唛架货号:" + markerProp.getArticleNo() + "没有订单数据布种为:" + markerProp.getPartCode());
                returnList.add(objectNode);
                continue;
            }
            //唛架对应布种排单数量映射关系
            Map<String, Long> measureQualityMap = propIdAndMeasureQualityMap.get(markerProp.getId());
            measureQualityMap.keySet().forEach(measure -> {
                Long measureOrderNum = measureMapEntryGroup.get(measure);
                if (measureOrderNum == null) {
                    ObjectNode objectNode = createObjectNode("", "唛架货号:" + markerProp.getArticleNo() + "尺码:" + measure + "没有订单数据布种为:" + markerProp.getPartCode());
                    returnList.add(objectNode);
                }
            });

            //4、非A布种校验:货号/布种排版合计数小于订单数合计时预警，预警内容XX布种排单数小于预警数，请检查是否为通码排版
            //如果是已经是通码,布种为A,则返回不处理
            if (markerProp.getPartCode().equals(articleNoIndexPartCode.getOrDefault(markerProp.getArticleNo(), PartCodeStatus.INDEX.getValue())) || markerProp.getMakeCodeStatus()) {
                continue;
            }
            //唛架数量合计
            long markerPropMeasureQualitySum = measureQualityMap.values().stream().mapToLong(Long::longValue).sum();
            //订单尺码数量合计
            long orderMeasureQualitySum = measureQualityMap.keySet().stream().mapToLong(measure -> {
                Long measureQuality = measureMapEntryGroup.get(measure);
                return measureQuality == null ? 0 : measureQuality;
            }).sum();
            //如果唛架排单数量小于订单合计数量，返回提示语
            if (markerPropMeasureQualitySum < orderMeasureQualitySum) {
                ObjectNode objectNode = createObjectNode("#F5222D", markerProp.getArticleNo() + "货号" + markerProp.getPartCode() + "布种排单数小于预警数，请检查是否为通码排版");
                returnList.add(objectNode);
            }
        }
    }

    private List<ObjectNode> addRticleNoAndMeasureMapEntryGroup(List<Order> orderList, MarkerPropBatch markerPropBatch, Map<String, Map<String, Long>> articleNoAndMeasureMapEntryGroup) {
        if (CollUtil.isNotEmpty(orderList)) {
            //查询最新的订单数据
            List<OrderDetails> orderDeList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleId(markerPropBatch.getStyleId()).orderIdList(orderList.stream().map(Order::getId).toList()).build());
            if (CollUtil.isEmpty(orderDeList)) {
                ObjectNode objectNode = createObjectNode("", markerPropBatch.getBatchName() + ",当前批次没有订单数");
                return Collections.singletonList(objectNode);
            }
            //将订单分组 --> 货号分组  、  尺码分组  、 订单汇总 (这里涉及到了套餐标识货号，这里隔开区分)
            Map<String, Map<String, Long>> mapMap = orderDeList.stream().sorted(Comparator.comparing(OrderDetails::getMeasures)).map(m -> {
                return Arrays.stream(m.getArticleNoSuitJoint().split(",")).map(articleNo -> BeanUtil.copyProperties(m, OrderDetails.class).setArticleNo(articleNo).setArticleNoSuitJoint(articleNo)).toList();
            }).flatMap(Collection::stream).collect(Collectors.groupingBy(OrderDetails::getArticleNo, Collectors.groupingBy(OrderDetails::getMeasures, Collectors.summingLong(OrderDetails::getNumber))));
            articleNoAndMeasureMapEntryGroup.putAll(mapMap);
        }
        return null;
    }

    private void getMarkerPropData(List<MarkerProp> markerProps, List<String> markerPartCodeList, Map<String, List<MarkerProp>> articleNoMarkerProp,
                                   Map<String, Map<String, Long>> propIdAndMeasureQualityMap) {
        if (CollUtil.isNotEmpty(markerProps)) {
            markerPartCodeList.addAll(markerProps.stream().map(MarkerProp::getPartCode).filter(StrUtil::isNotBlank).distinct().toList());


            articleNoMarkerProp.putAll(markerProps.stream().collect(Collectors.groupingBy(MarkerProp::getArticleNo)));
            //查询唛架数据
            List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerProps.stream().map(MarkerProp::getId).toList()).build());
            if (CollUtil.isNotEmpty(markerPropBedNums)) {
                //唛架批次id和对应唛架已排件数映射
                propIdAndMeasureQualityMap.putAll(markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropId, Collectors.groupingBy(MarkerPropBedNum::getMeasures, Collectors.summingLong(MarkerPropBedNum::getQuality)))));
            }
        }
    }

    /**
     * 获取货号对应的布种
     * @param markerPropBatch
     * @param modelBomMap
     * @return
     */
    private Map<String, List<String>> getArticleNoPartCodeMap(MarkerPropBatch markerPropBatch, Map<String, ModelBom> modelBomMap) {
        Map<String, List<String>> modelBomItemColourPartCodeGroup = new HashMap<>();
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(markerPropBatch.getStyleId()).build());
        if (CollUtil.isNotEmpty(modelBomItems)) {
            Map<String, List<ModelBomItem>> modelBomItemColourArticleNoGroup = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getColourArticleNo));
            Map<String, ModelBom> finalModelBomMap = modelBomMap;
            modelBomItemColourArticleNoGroup.forEach((colourArticleNo, list) -> {
                Set<String> partCodeSet = new HashSet<>();
                for (ModelBomItem modelBomItem : list) {
                    if (finalModelBomMap.containsKey(modelBomItem.getModelBomId())) {
                        ModelBom modelBom = finalModelBomMap.get(modelBomItem.getModelBomId());
                        if (StrUtil.isNotBlank(modelBom.getPartCode())) {
                            partCodeSet.add(modelBom.getPartCode());
                        }
                    }
                }
                modelBomItemColourPartCodeGroup.put(colourArticleNo, partCodeSet.stream().toList());
            });
        }
        return modelBomItemColourPartCodeGroup;
    }

    /**
     * 创建返回对象
     *
     * @param v
     * @param v1
     * @return ObjectNode
     */
    private ObjectNode createObjectNode(String v, String v1) {
        ObjectNode objectNode = JsonUtils.createJson();
        objectNode.put("color", v);
        objectNode.put("value", v1);
        return objectNode;
    }

    /**
     * 推送唛架到计划部
     *
     * @param param
     * @return
     */
    @Override
    public Boolean pushPlan(String param) {
        JSONObject object = JSONUtil.parseObj(param);
        if (StrUtil.isBlank(object.getStr("batchId")) || !object.containsKey("returnList")) {
            throw new ServiceException("唛架批次必填、推送信息必填");
        }
        String batchId = object.getStr("batchId");
        //推送信息
        JSONArray returnListJson = object.getJSONArray("returnList");
        List<String> returnList = returnListJson.stream().map(Object::toString).toList();

        //计划部--部门员工
        AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().eqDeptCode("TGJJ").build());
        if (ObjectUtil.isNotEmpty(accountDept)) {
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().eqDeptId(accountDept.getId()).build());
            if (CollUtil.isEmpty(accountUserViewDtos)) {
                throw new ServiceException("计划部门内部无员工");
            }
            //推送员工
            List<String> noticeUser = accountUserViewDtos.stream().map(AccountUserViewDto::getId).toList();
            markerPropImportService.pushMessage(JSON.toJSONString(returnList), null, "唛架检查推送", noticeUser, Collections.singletonList(Channel.DING_TALK.getCode()));
        }

        //唛架批次推送状态更新
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        markerPropBatch.setUpdateTime(LocalDateTime.now());
        markerPropBatch.setCheckPushUser(LoginHelper.getUserId());
        markerPropBatch.setCheckPushStatus(Boolean.TRUE);
        markerPropBatchBiz.updateById(markerPropBatch);

        return true;
    }

    /**
     * 更新分拆状态
     *
     * @param markerPropModifyDto
     */
    @Override
    public void updateSeparateStatus(MarkerPropModifyDto markerPropModifyDto) {

        MarkerProp markerProp = biz.queryById(markerPropModifyDto.getId());
        Model model = modelBiz.queryById(markerProp.getStyleId());
        if (!model.getSuitFlag() || StrUtil.isBlank(markerProp.getSuit())) {
            throw new ServiceException("非套装不可设置分部件排版");
        }


        //相同的货号拆分都需要同步
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().oldArticleNo(markerProp.getOldArticleNo()).partCode(markerProp.getPartCode()).styleId(markerProp.getStyleId()).batchId(markerProp.getBatchId()).build());
        if (CollUtil.isEmpty(markerProps)) {
            throw new ServiceException("没有找到相同货号、布种、款式、批次的记录");
        }


        markerProps.forEach(f -> f.setSeparateStatus(markerPropModifyDto.getSeparateStatus()));

        biz.updateBatchById(markerProps);

        //如果设置为不需要分部件排版 (T1、T2..)需要以T1为准, T2、T3..唛架要和T1一致
        if (!markerPropModifyDto.getSeparateStatus() && markerProps.size() > 1) {

            //获取分部件的分件信息
            List<MarkerPropBed> propBedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerProps.stream().map(MarkerProp::getId).toList()).build());
            List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerProps.stream().map(MarkerProp::getId).toList()).build());

            //删除床次、删除床次唛架 （合并排版，需要把其他的货号版本唛架删除，再讲第一个的货号版本唛架赋值其他版本上面去）
            bedBiz.removeBatchByIds(propBedList.stream().filter(f -> !f.getPropId().equals(markerProp.getId())).toList());
            bedNumBiz.removeBatchByIds(markerPropBedNums.stream().filter(f -> !f.getPropId().equals(markerProp.getId())).toList());


            //过滤不分部件排版的T1 货号
            List<MarkerPropBed> markerPropBeds = propBedList.stream().filter(f -> f.getPropId().equals(markerProp.getId())).toList();
            List<MarkerPropBedNum> propBedNums = markerPropBedNums.stream().filter(f -> f.getPropId().equals(markerProp.getId())).toList();
            if (CollUtil.isNotEmpty(markerPropBeds) && CollUtil.isNotEmpty(propBedNums)) {

                ArrayList<MarkerPropBed> bedArrayList = new ArrayList<>();
                ArrayList<MarkerPropBedNum> bedNumArrayList = new ArrayList<>();


                Map<String, List<MarkerPropBedNum>> bedIdGroup = propBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
                //遍历其他的套装布种
                List<MarkerProp> markerPropList = markerProps.stream().filter(f -> !f.getId().equals(markerProp.getId())).toList();
                for (MarkerProp prop : markerPropList) {
                    markerPropBeds.forEach(bed -> {
                        List<MarkerPropBedNum> markerPropBedNumList = bedIdGroup.get(bed.getId());

                        MarkerPropBed markerPropBed = BeanUtil.copyProperties(bed, MarkerPropBed.class);
                        List<MarkerPropBedNum> propBedNumList = BeanUtil.copyToList(markerPropBedNumList, MarkerPropBedNum.class);

                        //床次 重新赋值
                        markerPropBed.setId(IdUtil.getSnowflakeNextIdStr());
                        markerPropBed.setPropId(prop.getId());
                        markerPropBed.setArticleNo(prop.getArticleNo());
                        markerPropBed.setSuit(prop.getSuit());

                        //床次唛架 重新赋值
                        propBedNumList.forEach(f -> {
                            f.setId(null);
                            f.setPropId(prop.getId());
                            f.setPropBedId(markerPropBed.getId());
                            f.setArticleNo(prop.getArticleNo());
                            f.setSuit(prop.getSuit());

                        });

                        bedArrayList.add(markerPropBed);
                        bedNumArrayList.addAll(propBedNumList);

                    });

                }

                //新增床次数据
                bedBiz.saveBatch(bedArrayList);
                bedNumBiz.saveBatch(bedNumArrayList);
            }

        }

    }


    /**
     * 手动推送消息
     *
     * @param param
     */
    @Override
    public void markerHandPushMessage(String param) {
        //解析数据
        JSONObject paramObject = JSONUtil.parseObj(param);
        boolean batchIdHas = paramObject.containsKey("batchId");
        boolean pusStatusHas = paramObject.containsKey("pushStatus");
        boolean memoHas = paramObject.containsKey("memo");
        if (!batchIdHas && !pusStatusHas && !memoHas) {
            throw new ServiceException("唛架批次为空、通知类型、备注为空");
        }

        MarkerPropBatch propBatch = markerPropBatchBiz.queryById(paramObject.getStr("batchId"));
        Model model = modelBiz.queryById(propBatch.getStyleId());

        //1 = 更新用量
        //2 = 更新唛架
        String topic = "";
        if (paramObject.getInt("pushStatus") == 1) {
            topic = "手动更新用量";
        } else {
            topic = "手动更新唛架";
        }

        String content = model.getModelCode() + "款" + topic + "," + paramObject.getStr("memo");
        markerPropImportService.pushMessage(content, List.of(RoleEnum.SGZY.getName(), RoleEnum.MJS.getName()), topic, new ArrayList<>(), Collections.singletonList(Channel.DING_TALK.getCode()));


    }


    /**
     * 只做更新
     *
     * @param file
     * @param batchId
     * @param styleId
     */
    @Override
    public void importUpdateMarker(MultipartFile file, String batchId, String styleId) {
        try {
            //获取比特流
            List<EasyPoiMarkerProp> propList = getEasyPoiMarkerProps(file);

            //过滤对应的货号数据信息
            List<String> articleNoAbbrJoinList = propList.stream()
                    .map(f -> StrUtil.isNotBlank(f.getArticleNoAbbrJoin()) ? f.getArticleNoAbbrJoin() : "")
                    .distinct()
                    .toList();

            Model model = modelBiz.queryById(styleId);

            //处理货号数据
            List<String> articleNoList = new ArrayList<>();
            Boolean allArticleNoBoolean = handleArticleNo(UpdateStatus.UPDATE.getValue(), batchId, styleId, articleNoAbbrJoinList, model, articleNoList);

            //获取已导入的部位  ----> 根据货号条件查询已经导入过的部位信息
            List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().eqBatchId(batchId).eqStyleId(styleId).oldArticleNoList(articleNoList).build());
            if (CollUtil.isEmpty(markerProps)) {
                throw new ServiceException("没有导入过唛架不能更新");
            }
            Map<String, List<MarkerProp>> markerPropOldArticleNoGroup = markerProps.stream().collect(Collectors.groupingBy(MarkerProp::getOldArticleNo));


            List<String> markerPropIdList = markerProps.stream().map(MarkerProp::getId).toList();
            List<MarkerPropBed> markerPropBedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropIdList).build());
            if (CollUtil.isEmpty(markerPropBedList)) {
                throw new ServiceException("没有床次信息");
            }
            Map<String, MarkerPropBed> markerPropBedMap = markerPropBedList.stream().collect(Collectors.toMap(MarkerPropBed::getId, Function.identity()));


            List<MarkerPropBedNum> markerPropBedNumList = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerPropIdList).build());
            if (CollUtil.isEmpty(markerPropBedNumList)) {
                throw new ServiceException("唛架配比床次尺码数量信息");
            }
            Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap = markerPropBedNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropId));


            //解析唛架长
//            disassemblyPoiDto(propList);
            updateDisassemblyPoiDto(propList);

            //消息通知
            HashMap<String, HashSet<String>> articleNoAndPartCodeListMap = new HashMap<>();

            // 获取当前款的 mes布种和escm布种键值对  key:货号 map:<mes布种，escm布种>
            Map<String, Map<String, String>> articleNoEscmPartCodeMap = getArticleNoEscmPartCodeMap(model);

            List<MarkerPropBed> markerPropBedBatchUpdate = new ArrayList<>();
            for (String articleNo : articleNoList) {

                //处理唛架新增信息
                handleMarkerImportAdd(articleNo, allArticleNoBoolean, propList, model, markerPropOldArticleNoGroup, articleNoEscmPartCodeMap, markerPropBedNumPropIdGroupMap, markerPropBedMap, markerPropBedBatchUpdate, articleNoAndPartCodeListMap);
            }


            if (CollUtil.isNotEmpty(markerPropBedBatchUpdate)) {
                //批量更新数据
                bedBiz.updateBatchById(markerPropBedBatchUpdate);
            }


            //用量更新：XX款XX货号XX布种用量已更新，请及时更新用量并重新生成领料单.接收人:销售订单创建人+角色为生管专员的员工+裁剪组长。  接收方式:智行安踏+邮件
            //接收消息
            String content = "唛架更新:" + model.getModelCode() + "款" + JSON.toJSONString(articleNoAndPartCodeListMap) + "布种用量已更新，请及时更新用量。";

            markerImportPush(batchId, styleId, content, List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName(), RoleEnum.MJS.getName()), "更新用量");

        } catch (IOException e) {
            throw new ServiceException("导入文件发生异常");
        }
    }

    private static void handleMarkerImportAdd(String articleNo, Boolean allArticleNoBoolean, List<EasyPoiMarkerProp> propList, Model model, Map<String, List<MarkerProp>> markerPropOldArticleNoGroup, Map<String, Map<String, String>> articleNoEscmPartCodeMap, Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap, Map<String, MarkerPropBed> markerPropBedMap, List<MarkerPropBed> markerPropBedBatchUpdate, HashMap<String, HashSet<String>> articleNoAndPartCodeListMap) {
        //过滤出来对应的货号信息的数据（判断是否是按照款号导入)
        List<EasyPoiMarkerProp> easyPoiMarkerProps = getMarkerPropList(articleNo, allArticleNoBoolean, propList, model);


        //将对应的布种分组组合到一起 当前货号的布种数据( ABC: List)
        Map<String, List<EasyPoiMarkerProp>> partCodeKeyGroup = easyPoiMarkerProps.stream().collect(Collectors.groupingBy(EasyPoiMarkerProp::getPartCodeKey));


        //已经保存过的数据
        List<MarkerProp> markerPropList = markerPropOldArticleNoGroup.get(articleNo);

        // 当前货号的布种对应关系 key:mes布种 map:escm布种 举例: A:A1
        Map<String, String> escmPartCodeMap = articleNoEscmPartCodeMap.getOrDefault(articleNo, new HashMap<>());

        if (CollUtil.isNotEmpty(markerPropList)) {
            for (MarkerProp markerProp : markerPropList) {

                //组装key值，看看是否需要更新
                String partCode = escmPartCodeMap.getOrDefault(markerProp.getPartCode(), markerProp.getPartCode());
                String partCodeMemo = StrUtil.isBlank(markerProp.getPartCodeMemo()) ? "" : markerProp.getPartCodeMemo();
                String partCodeKey = partCode + escmPartCodeMap.getOrDefault(partCodeMemo, partCodeMemo);

                List<EasyPoiMarkerProp> poiMarkerProps = partCodeKeyGroup.get(partCodeKey);

                //没有则不处理
                if (CollUtil.isEmpty(poiMarkerProps)) {
                    continue;
                }


                List<MarkerPropBedNum> propBedNumList = markerPropBedNumPropIdGroupMap.get(markerProp.getId());

                //将床次数量按照床次分组
                Map<String, List<MarkerPropBedNum>> markerPropBedNumpropBedGroupMap = propBedNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
                //反向处理map数据
                HashMap<String, String> measuresKeyAndBedIdMap = new HashMap<>(markerPropBedNumpropBedGroupMap.size());

                markerPropBedNumpropBedGroupMap.forEach((propBedId, markerPropBedNums) -> {
                    String measuresKey = markerPropBedNums.stream().map(MarkerPropBedNum::getMeasures).sorted().collect(Collectors.joining());
                    measuresKeyAndBedIdMap.put(measuresKey, propBedId);
                });


                for (EasyPoiMarkerProp poiMarkerProp : poiMarkerProps) {
                    if (measuresKeyAndBedIdMap.containsKey(poiMarkerProp.getMeasuresKey())) {
                        String bedId = measuresKeyAndBedIdMap.get(poiMarkerProp.getMeasuresKey());
                        MarkerPropBed propBed = markerPropBedMap.get(bedId);
                        if (ObjectUtil.isNotEmpty(propBed)) {
                            MarkerPropBed markerPropBed = MarkerPropBed.builder().build();

                            //id
                            markerPropBed.setId(bedId);
                            //唛架长度
                            markerPropBed.setMarkerLength(poiMarkerProp.getLength());
                            //用布量
                            markerPropBed.setClothUsage(poiMarkerProp.getLength().multiply(BigDecimal.valueOf(propBed.getStorey())));
                            //历史数据
                            markerPropBed.setHistoryMarkerLength(propBed.getMarkerLength());
                            markerPropBed.setHistoryClothUsage(propBed.getClothUsage());

                            //批量更新
                            markerPropBedBatchUpdate.add(markerPropBed);
                        }
                    }


//                    List<String> bedIdList = measuresToPropBedIds.get(poiMarkerProp.getMeasuresKey());
//                    for (String bedId : bedIdList) {
//                        MarkerPropBed propBed = markerPropBedMap.get(bedId);
//
//                        if (ObjectUtil.isNotEmpty(propBed)) {
//                            MarkerPropBed markerPropBed = MarkerPropBed.builder().build();
//
//                            //id
//                            markerPropBed.setId(bedId);
//                            //唛架长度
//                            markerPropBed.setMarkerLength(poiMarkerProp.getLength());
//                            //用布量
//                            markerPropBed.setClothUsage(poiMarkerProp.getLength().multiply(BigDecimal.valueOf(propBed.getStorey())));
//                            //历史数据
//                            markerPropBed.setHistoryMarkerLength(propBed.getMarkerLength());
//                            markerPropBed.setHistoryClothUsage(propBed.getClothUsage());
//
//                            //批量更新
//                            markerPropBedBatchUpdate.add(markerPropBed);
//                        }
//                    }
                }

                //更新用量(提示语)
                HashSet<String> partCodeList = articleNoAndPartCodeListMap.get(markerProp.getPartCode());
                if (partCodeList != null) {
                    partCodeList.add(partCodeKey);
                } else {
                    partCodeList = new HashSet<>();
                    partCodeList.add(partCodeKey);
                }
                articleNoAndPartCodeListMap.put(markerProp.getPartCode(), partCodeList);
            }
        }
    }

    /**
     * 获取mes布种和escm布种关系集合
     *
     * @param model
     * @return
     */
    private Map<String, Map<String, String>> getArticleNoEscmPartCodeMap(Model model) {
        Map<String, Map<String, String>> articleNoEscmPartCodeMap = new HashMap<>();

        // 获取货号bom关联表
        List<ModelBomItem> modelBomItemList = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(model.getId()).build());
        Map<String, List<ModelBomItem>> modelBomItemOldArticleNoGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBomItemList)) {
            modelBomItemOldArticleNoGroup = modelBomItemList.stream().collect(Collectors.groupingBy(ModelBomItem::getOldArticleNo));
        }

        // 获取bom
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(model.getId()).build());
        Map<String, ModelBom> modelBomMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBomList)) {
            modelBomMap = modelBomList.stream().collect(Collectors.toMap(ModelBom::getId, Function.identity(), (k, v) -> k));
        }

        // 循环获取 对应货号 对应mes布种对应的ESCM布种
        Map<String, ModelBom> finalModelBomMap = modelBomMap;
        modelBomItemOldArticleNoGroup.forEach((articleNo, bomItems) -> {
            Map<String, String> escmPartCodeMap = new HashMap<>();
            for (ModelBomItem bomItem : bomItems) {
                if (finalModelBomMap.containsKey(bomItem.getModelBomId())) {
                    ModelBom modelBom = finalModelBomMap.get(bomItem.getModelBomId());
                    if (StrUtil.isNotBlank(modelBom.getPartCode()) && StrUtil.isNotBlank(modelBom.getEscmPartCode())) {
                        escmPartCodeMap.put(modelBom.getPartCode(), modelBom.getEscmPartCode());
                    }
                }
            }
            articleNoEscmPartCodeMap.put(articleNo, escmPartCodeMap);
        });
        return articleNoEscmPartCodeMap;
    }

    @Override
    public void importReplaceMarker(MultipartFile file, String batchId, String styleId) {
        try {
            //获取比特流
            List<EasyPoiMarkerProp> propList = getEasyPoiMarkerProps(file);


            //过滤对应的货号数据信息
            List<String> articleNoAbbrJoinList = propList.stream()
                    .map(f -> StrUtil.isNotBlank(f.getArticleNoAbbrJoin()) ? f.getArticleNoAbbrJoin() : "")
                    .distinct()
                    .toList();

            Model model = modelBiz.queryById(styleId);

            //处理货号数据
            List<String> articleNoList = new ArrayList<>();
            Boolean allArticleNoBoolean = handleArticleNo(UpdateStatus.UPDATE.getValue(), batchId, styleId, articleNoAbbrJoinList, model, articleNoList);


            //根据唛架批次查询对应的国家订单数量 --> 查询批次关联的国家 与 订单的国家一一对应
            MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
            List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
            if (CollUtil.isEmpty(ruleCountryViewDtos)) {
                throw new ServiceException("找不到对应的国家信息");
            }
            List<String> countryIdList = ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();
            List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqStyleId(styleId).countryIdList(countryIdList).build());
            if (CollUtil.isEmpty(orders)) {
                throw new ServiceException("找不到对应的国家订单信息");
            }
            List<String> orderIdList = orders.stream().map(Order::getId).toList();

            //计算所有订单数量列表  ----> 根据货号查询对应的货号下面的订单数据
            List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsService.queryByModelIdAndColorList(styleId, articleNoList, orderIdList);
            Map<String, List<OrderDetailsViewDto>> orderDetailsArticleNoGroup = new HashMap<>();
            if (CollUtil.isNotEmpty(orderDetailsViewDtos)) {
                orderDetailsArticleNoGroup = orderDetailsViewDtos.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo));
            }


            //查询非A布种数据
            List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().eqBatchId(batchId).eqStyleId(styleId).oldArticleNoList(articleNoList).build());
            if (CollUtil.isEmpty(markerProps)) {
                throw new ServiceException("没有导入过唛架不能更新");
            }
            //唛架更新前,先默认把历史唛架更新状态更新为初始状态，不然历史数据存在会引起一系列的问题
            markerProps.forEach(f -> f.setMarkerUpdateStatus(Boolean.FALSE));
            biz.updateBatchById(markerProps);


            Map<String, List<MarkerProp>> markerPropOldArticleNoGroup = markerProps.stream().collect(Collectors.groupingBy(MarkerProp::getOldArticleNo));


            List<String> markerPropIdList = markerProps.stream().map(MarkerProp::getId).toList();
            List<MarkerPropBed> markerPropBedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropIdList).build());
            if (CollUtil.isEmpty(markerPropBedList)) {
                throw new ServiceException("没有床次信息");
            }

            List<MarkerPropBedNum> markerPropBedNumList = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerPropIdList).build());
            if (CollUtil.isEmpty(markerPropBedNumList)) {
                throw new ServiceException("唛架配比床次尺码数量信息");
            }
            Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap = markerPropBedNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropId));
            Map<String, List<MarkerPropBedNum>> articleNoMarkerPropBedNumPropIdGroupMap = markerPropBedNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getOldArticleNo));


            //查询主身布种
            Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(styleId).build());


            //解析唛架长
//            disassemblyPoiDto(propList);
            updateDisassemblyPoiDto(propList);

            //消息通知
            HashMap<String, HashSet<String>> articleNoAndPartCodeListMap = new HashMap<>();

            //A布种货号通知
            HashMap<String, HashSet<String>> indexArticleNoAndPartCodeListMap = new HashMap<>();


            // 获取当前款的 mes布种和escm布种键值对  key:货号 map:<mes布种，escm布种>
            Map<String, Map<String, String>> articleNoEscmPartCodeMap = getArticleNoEscmPartCodeMap(model);

            List<String> allDelMarkerPropBedNumIdList = new ArrayList<>();
            List<String> allDelPropBedIdList = new ArrayList<>();
            for (String articleNo : articleNoList) {

                handleData(styleId, articleNo, articleNoMarkerPropBedNumPropIdGroupMap, orderDetailsArticleNoGroup,
                        allArticleNoBoolean, propList, model, markerPropOldArticleNoGroup, markerPropBedNumPropIdGroupMap,
                        allDelMarkerPropBedNumIdList, allDelPropBedIdList, articleNoIndexPartCode, indexArticleNoAndPartCodeListMap,
                        articleNoAndPartCodeListMap, articleNoEscmPartCodeMap);
            }


            //删除新增唛架数据
            handleDeleteAndAddMarkerProp(batchId, styleId, allDelPropBedIdList, allDelMarkerPropBedNumIdList, articleNoAndPartCodeListMap, model, indexArticleNoAndPartCodeListMap);

        } catch (IOException e) {
            throw new ServiceException("导入文件发生异常");
        }
    }

    private void handleDeleteAndAddMarkerProp(String batchId, String styleId, List<String> allDelPropBedIdList, List<String> allDelMarkerPropBedNumIdList, HashMap<String, HashSet<String>> articleNoAndPartCodeListMap, Model model, HashMap<String, HashSet<String>> indexArticleNoAndPartCodeListMap) {
        //删除床次、床次尺码数据
        if (CollUtil.isNotEmpty(allDelPropBedIdList)) {
            bedBiz.removeBatchByIds(allDelPropBedIdList);
        }
        if (CollUtil.isNotEmpty(allDelMarkerPropBedNumIdList)) {
            bedNumBiz.removeBatchByIds(allDelMarkerPropBedNumIdList);
        }


        //用量更新：XX款XX货号XX布种用量已更新，请及时更新用量并重新生成领料单.接收人:销售订单创建人+角色为生管专员的员工+裁剪组长。  接收方式:智行安踏+邮件
        //款式
        //接收消息
        //非A布种唛架更新
        if (CollUtil.isNotEmpty(articleNoAndPartCodeListMap) && articleNoAndPartCodeListMap.size() > 0) {
            String content = model.getModelCode() + "款" + JSON.toJSONString(articleNoAndPartCodeListMap) + "布种唛架已更新，请及时更新工作指令单/裁剪计划信息。";
            markerImportPush(batchId, styleId, content, List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName(), RoleEnum.MJS.getName()), "更新唛架");
        }
        //A布种更新唛架提示
        if (CollUtil.isNotEmpty(indexArticleNoAndPartCodeListMap) && indexArticleNoAndPartCodeListMap.size() > 0) {
            String content = model.getModelCode() + "款" + JSON.toJSONString(indexArticleNoAndPartCodeListMap) + "布种唛架已更新，请确认是否删除工作指令单/裁剪计划信息，重新生成工作指令单/裁剪计划信息";
            markerImportPush(batchId, styleId, content, List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName(), RoleEnum.MJS.getName()), "更新唛架");
        }
    }

    /**
     * 初始化数据
     *
     * @param styleId
     * @param articleNo
     * @param articleNoMarkerPropBedNumPropIdGroupMap
     * @param orderDetailsArticleNoGroup
     * @param allArticleNoBoolean
     * @param propList
     * @param model
     * @param markerPropOldArticleNoGroup
     * @param markerPropBedNumPropIdGroupMap
     * @param allDelMarkerPropBedNumIdList
     * @param allDelPropBedIdList
     * @param articleNoIndexPartCode
     * @param indexArticleNoAndPartCodeListMap
     * @param articleNoAndPartCodeListMap
     * @return
     */
    private void handleData(String styleId, String articleNo, Map<String, List<MarkerPropBedNum>> articleNoMarkerPropBedNumPropIdGroupMap,
                            Map<String, List<OrderDetailsViewDto>> orderDetailsArticleNoGroup, Boolean allArticleNoBoolean,
                            List<EasyPoiMarkerProp> propList, Model model, Map<String, List<MarkerProp>> markerPropOldArticleNoGroup,
                            Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap, List<String> allDelMarkerPropBedNumIdList,
                            List<String> allDelPropBedIdList, Map<String, String> articleNoIndexPartCode, HashMap<String, HashSet<String>> indexArticleNoAndPartCodeListMap,
                            HashMap<String, HashSet<String>> articleNoAndPartCodeListMap, Map<String, Map<String, String>> articleNoEscmPartCodeMap) {
        //计算当前所有已存在批次的数量列表
        Map<String, List<MarkerPropBedNum>> partCodeMap = getListMap(articleNo, articleNoMarkerPropBedNumPropIdGroupMap);

        //订单尺码数量
        //计算所有订单数量列表
        Map<String, Long> orderSizeMap = new HashMap<>();
        List<OrderDetailsViewDto> detailsViewDtos = orderDetailsArticleNoGroup.get(articleNo);
        if (CollUtil.isNotEmpty(detailsViewDtos)) {
            orderSizeMap = detailsViewDtos.stream().collect(Collectors.toMap(OrderDetailsViewDto::getMeasures, OrderDetailsViewDto::getSumNumber));
        }

        // 当前货号的布种对应关系 key:mes布种 map:escm布种 举例: A:A1
        Map<String, String> escmPartCodeMap = articleNoEscmPartCodeMap.getOrDefault(articleNo, new HashMap<>());

        //过滤出来对应的货号信息的数据（判断是否是按照款号导入)
        List<EasyPoiMarkerProp> easyPoiMarkerProps = getMarkerPropList(articleNo, allArticleNoBoolean, propList, model);


        //将对应的布种分组组合到一起 当前货号的布种数据( ABC: List)
        Map<String, List<EasyPoiMarkerProp>> partCodeKeyGroup = easyPoiMarkerProps.stream().collect(Collectors.groupingBy(EasyPoiMarkerProp::getPartCodeKey));


        //已经保存过的数据
        List<MarkerProp> markerPropList = markerPropOldArticleNoGroup.get(articleNo);

        if (CollUtil.isNotEmpty(markerPropList)) {
            for (MarkerProp markerProp : markerPropList) {

                //组装key值，看看是否需要更新
                String partCode = escmPartCodeMap.getOrDefault(markerProp.getPartCode(), markerProp.getPartCode());
                String partCodeMemo = StrUtil.isBlank(markerProp.getPartCodeMemo()) ? "" : markerProp.getPartCodeMemo();
                String partCodeKey = escmPartCodeMap.getOrDefault(partCode, partCode) + escmPartCodeMap.getOrDefault(partCodeMemo, partCodeMemo);

                List<EasyPoiMarkerProp> poiMarkerProps = partCodeKeyGroup.get(partCodeKey);

                //没有则不处理
                if (CollUtil.isEmpty(poiMarkerProps)) {
                    continue;
                }
                List<EasyPoiMarkerProp> poiMarkerPropList = new ArrayList<>();

                //唛架层数查询
                markerPropQueryStorey(poiMarkerPropList, partCodeMap, orderSizeMap, detailsViewDtos, poiMarkerProps);
                if (CollUtil.isEmpty(poiMarkerProps) || poiMarkerProps.size() == 0) {
                    throw new ServiceException("导入唛架,货号或者尺码匹配不到订单数据,布种:" + markerProp.getPartCode() + ",货号" + markerProp.getArticleNo());
                }

                List<MarkerPropBedNum> propBedNumList = markerPropBedNumPropIdGroupMap.get(markerProp.getId());
                if (CollUtil.isEmpty(propBedNumList)) {
                    continue;
                }
                //删除原有的床次和床次明细
                List<String> delMarkerPropBedNumIdList = propBedNumList.stream().map(MarkerPropBedNum::getId).toList();
                allDelMarkerPropBedNumIdList.addAll(delMarkerPropBedNumIdList);
                List<String> delPropBedIdList = propBedNumList.stream().map(MarkerPropBedNum::getPropBedId).toList();
                allDelPropBedIdList.addAll(delPropBedIdList);


                //新增最新唛架数据
                String propId = markerProp.getId();
                int i = 1;
                for (EasyPoiMarkerProp easyPoiMarkerProp : poiMarkerPropList) {

                    // 由于在唛架解析的时候保留了ESCM布种 然后在保存的时候 还是按照原来的逻辑 保留MES布种  比如;A1  拆分成 A
                    String beforePartCode = easyPoiMarkerProp.getPartCode().replaceAll("\\d", "");
                    easyPoiMarkerProp.setPartCode(beforePartCode);

                    MarkerPropBedAddDto tmpAddDto = new MarkerPropBedAddDto();
                    tmpAddDto.setStyleId(styleId);
                    tmpAddDto.setArticleNo(markerProp.getArticleNo());
                    tmpAddDto.setOldArticleNo(markerProp.getOldArticleNo());
                    tmpAddDto.setSuit(markerProp.getSuit());
                    tmpAddDto.setPropId(propId);
                    tmpAddDto.setPartCode(easyPoiMarkerProp.getPartCode());
                    tmpAddDto.setBedCode(i);
                    tmpAddDto.setStorey(easyPoiMarkerProp.getStorey());
                    tmpAddDto.setMarker(easyPoiMarkerProp.getSizeSum());
                    tmpAddDto.setMarkerLength(easyPoiMarkerProp.getLength());
                    tmpAddDto.setHistoryMarkerLength(easyPoiMarkerProp.getLength());

                    tmpAddDto.setMarkerUpdateStatus(Boolean.FALSE);

                    //用布量
                    BigDecimal clothUsage = easyPoiMarkerProp.getLength().multiply(BigDecimal.valueOf(easyPoiMarkerProp.getStorey()));
                    tmpAddDto.setClothUsage(clothUsage);
                    tmpAddDto.setHistoryClothUsage(clothUsage);

                    String bedId = bedBiz.add(tmpAddDto);
                    if (CollUtil.isNotEmpty(easyPoiMarkerProp.getSizeMarkers())) {
                        List<MarkerPropBedNumAddDto> numAddDtoList = getMarkerPropBedNumAddDtos(styleId, markerProp, easyPoiMarkerProp, propId, bedId, i);
                        bedNumBiz.batchAdd(numAddDtoList);
                    }
                    i++;
                }

                //表示唛架更新过数据
                markerProp.setMarkerUpdateStatus(Boolean.TRUE);
                biz.updateById(markerProp);


                if (markerProp.getPartCode().equals(articleNoIndexPartCode.getOrDefault(markerProp.getArticleNo(), PartCodeStatus.INDEX.getValue()))) {
                    HashSet<String> partCodeList = indexArticleNoAndPartCodeListMap.get(markerProp.getArticleNo());
                    if (partCodeList != null) {
                        partCodeList.add(partCodeKey);
                    } else {
                        partCodeList = new HashSet<>();
                        partCodeList.add(partCodeKey);
                    }
                    indexArticleNoAndPartCodeListMap.put(markerProp.getArticleNo(), partCodeList);

                } else {
                    //更新用量(提示语)
                    HashSet<String> partCodeList = articleNoAndPartCodeListMap.get(markerProp.getPartCode());
                    if (partCodeList != null) {
                        partCodeList.add(partCodeKey);
                    } else {
                        partCodeList = new HashSet<>();
                        partCodeList.add(partCodeKey);
                    }
                    articleNoAndPartCodeListMap.put(markerProp.getArticleNo(), partCodeList);
                }

            }
        }
    }

    /**
     * 获取导入的唛架数据
     *
     * @param articleNo
     * @param allArticleNoBoolean
     * @param propList
     * @param model
     */
    private static List<EasyPoiMarkerProp> getMarkerPropList(String articleNo, Boolean allArticleNoBoolean, List<EasyPoiMarkerProp> propList, Model model) {
        List<EasyPoiMarkerProp> easyPoiMarkerProps = new ArrayList<>();
        if (allArticleNoBoolean) {
            easyPoiMarkerProps = propList;
        } else {
            easyPoiMarkerProps = propList.stream().filter(f -> {
                //校验是否有包含这个货号数据
                String articleNoAbbrJoin = f.getArticleNoAbbrJoin();
                if (StrUtil.isBlank(articleNoAbbrJoin)) {
                    return false;
                }
                List<String> articleNoListCheck = Arrays.stream(articleNoAbbrJoin.split(",")).map(m -> model.getModelCode() + m.replace(" ", "")).toList();
                //如果没有包含这个货号则返回不处理数据
                return articleNoListCheck.contains(articleNo);
            }).toList();
        }
        return easyPoiMarkerProps;
    }

    /**
     * 获取导入的MarkerPropBedNum数据
     *
     * @param articleNo
     * @param articleNoMarkerPropBedNumPropIdGroupMap
     */
    private static Map<String, List<MarkerPropBedNum>> getListMap(String articleNo, Map<String, List<MarkerPropBedNum>> articleNoMarkerPropBedNumPropIdGroupMap) {
        Map<String, List<MarkerPropBedNum>> partCodeMap = new HashMap<>();
        List<MarkerPropBedNum> markerPropBedNums = articleNoMarkerPropBedNumPropIdGroupMap.get(articleNo);
        if (CollUtil.isNotEmpty(markerPropBedNums)) {
            partCodeMap = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPartCode));
        }
        return partCodeMap;
    }

    /**
     * 获取MarkerPropBedNum数据
     *
     * @param styleId
     * @param markerProp
     * @param easyPoiMarkerProp
     * @param propId
     * @param bedId
     * @param i
     */
    private static List<MarkerPropBedNumAddDto> getMarkerPropBedNumAddDtos(String styleId, MarkerProp markerProp, EasyPoiMarkerProp easyPoiMarkerProp, String propId, String bedId, int i) {
        List<MarkerPropBedNumAddDto> numAddDtoList = new ArrayList<>();
        for (EasyPoiSizeMarker sizeMarker : easyPoiMarkerProp.getSizeMarkers()) {
            MarkerPropBedNumAddDto numAddDto = new MarkerPropBedNumAddDto();
            numAddDto.setStyleId(styleId);
            numAddDto.setArticleNo(markerProp.getArticleNo());
            numAddDto.setOldArticleNo(markerProp.getOldArticleNo());
            numAddDto.setSuit(markerProp.getSuit());
            numAddDto.setPropId(propId);
            numAddDto.setPropBedId(bedId);
            numAddDto.setPartCode(easyPoiMarkerProp.getPartCode());
            numAddDto.setBedCode(i);
            numAddDto.setMeasures(sizeMarker.getMeasures());
            numAddDto.setSizeMaker(sizeMarker.getMarkerPropNum());
            numAddDto.setQuality(new BigDecimal(sizeMarker.getMarkerPropNum()).multiply(new BigDecimal(easyPoiMarkerProp.getStorey())).longValue());
            numAddDtoList.add(numAddDto);
        }
        return numAddDtoList;
    }

    /**
     * 唛架层数查询
     *
     * @param poiMarkerPropList 需要新增保存的唛架数据
     * @param partCodeMap       批次对应下的唛架床次数据
     * @param orderSizeMap      订单尺码数量
     * @param detailsViewDtos   不使用了，
     * @param poiMarkerProps    分组出来的床次数据
     */
    private void markerPropQueryStorey(List<EasyPoiMarkerProp> poiMarkerPropList, Map<String, List<MarkerPropBedNum>> partCodeMap, Map<String, Long> orderSizeMap, List<OrderDetailsViewDto> detailsViewDtos, List<EasyPoiMarkerProp> poiMarkerProps) {
        //记录混排已排数量
        Map<String, Integer> pointMaxNum = new HashMap<>();
        //所有床次中先拿出混排床次去进行遍历，在拿出单排床次去进行遍历

        if (CollUtil.isNotEmpty(poiMarkerProps)) {

            //混排处理
            List<EasyPoiMarkerProp> easyPoiMarkerPropList = poiMarkerProps.stream().filter(i -> CollUtil.isNotEmpty(i.getSizeMarkers()) && i.getSizeMarkers().size() > 1).toList();
            if (CollUtil.isNotEmpty(easyPoiMarkerPropList)) {
                for (EasyPoiMarkerProp prop : easyPoiMarkerPropList) {
                    //这里copy一份保持拿到的是总的订单数据，不然 混排遍历之后，数量不准
                    HashMap<String, Long> copyOrderSizeMap = new HashMap<>();
                    BeanUtil.copyProperties(orderSizeMap, copyOrderSizeMap);
                    //处理单排数据
                    handleData(poiMarkerPropList, partCodeMap, copyOrderSizeMap, prop, pointMaxNum);
                }
            }

            //单排处理
            List<EasyPoiMarkerProp> easyPoiMarkerProps = poiMarkerProps.stream().filter(i -> CollUtil.isNotEmpty(i.getSizeMarkers()) && i.getSizeMarkers().size() == 1).toList();
            if (CollUtil.isNotEmpty(easyPoiMarkerProps)) {
                for (EasyPoiMarkerProp prop : easyPoiMarkerProps) {

                    String measures = prop.getSizeMarkers().get(0).getMeasures();
                    BigDecimal sizeSum = new BigDecimal(prop.getSizeSum());
                    //订单总数
                    Long orderSum = 0L;
                    if (CollUtil.isNotEmpty(orderSizeMap) && orderSizeMap.get(measures) != null) {
                        orderSum = orderSizeMap.get(measures);
                        //没有这个尺码订单数据 --> 直接返回不处理
                        if (orderSum == null) {
                            continue;
                        }
                    }
                    //已排数
                    Long batchSum = 0L;
                    if (CollUtil.isNotEmpty(partCodeMap)) {
                        List<MarkerPropBedNum> partCodeList = partCodeMap.get(prop.getPartCode());
                        if (CollUtil.isNotEmpty(partCodeList)) {
                            batchSum = partCodeList.stream().filter(i -> measures.equals(i.getMeasures())).mapToLong(MarkerPropBedNum::getQuality).sum();
                        }
                    }
                    //混排已排数
                    Long alreadySum = 0L;
                    if (CollUtil.isNotEmpty(pointMaxNum)) {
                        alreadySum = Long.valueOf(pointMaxNum.getOrDefault(measures, 0));
                    }
                    BigDecimal currentSum = new BigDecimal(orderSum - batchSum - alreadySum);
                    prop.setStorey(currentSum.divide(sizeSum, RoundingMode.CEILING).intValue());
                    poiMarkerPropList.add(prop);
                }
            }

        }
    }

    /**
     * 处理数据
     *
     * @param poiMarkerPropList
     * @param partCodeMap
     * @param orderSizeMap
     * @param prop
     * @param pointMaxNum
     */
    private static void handleData(List<EasyPoiMarkerProp> poiMarkerPropList, Map<String, List<MarkerPropBedNum>> partCodeMap, Map<String, Long> orderSizeMap, EasyPoiMarkerProp prop, Map<String, Integer> pointMaxNum) {
        //1. 确定尺码列表
        List<String> sizeList = prop.getSizeMarkers().stream().map(EasyPoiSizeMarker::getMeasures).toList();
        //所有尺码马克配比的键值对
        Map<String, Integer> markerPropMap = prop.getSizeMarkers().stream().collect(Collectors.toMap(EasyPoiSizeMarker::getMeasures, EasyPoiSizeMarker::getMarkerPropNum));
        //2.订单总数
        Map<String, Long> orderNumber = getOrderNumber(orderSizeMap, pointMaxNum, sizeList);
        //没有这个尺码订单数据 --> 直接返回不处理
        if (CollUtil.isEmpty(orderNumber)) {
            return;
        }
        //通过尺码拿到马克配比(历史已排数据)
        Map<String, List<MarkerPropBedNum>> batchMap = getBatchMap(partCodeMap, prop, sizeList);

        //做减得到所有的订单数
        if (CollUtil.isNotEmpty(batchMap)) {
            batchMap.forEach((measure, bedNumList) -> {
                if (CollUtil.isNotEmpty(orderNumber)) {
                    Long orderSum = orderNumber.get(measure);
                    if (orderSum == null) {
                        throw new ServiceException(measure + ":尺码没有订单数量");
                    }
                    orderNumber.put(measure, orderSum - bedNumList.stream().mapToLong(MarkerPropBedNum::getQuality).sum());
                }
            });
        }


        //确定订单数少的尺码(混排中先算数据较小的)
        //获取处理过的订单总数
        String pointKey = null;
        if (CollUtil.isNotEmpty(orderNumber)) {
            List<Map.Entry<String, Long>> tmpList = new ArrayList<>(orderNumber.entrySet());
            tmpList.sort(Comparator.comparingLong(Map.Entry::getValue));
            pointKey = tmpList.get(0).getKey();
        }

        //计算层数
        if (StrUtil.isNotBlank(pointKey) && CollUtil.isNotEmpty(orderNumber)) {
            //剩余
            BigDecimal currentNum = new BigDecimal(orderNumber.get(pointKey));
            Integer markerPropNum = 0;
            if (CollUtil.isNotEmpty(markerPropMap)) {
                markerPropNum = markerPropMap.get(pointKey);
            }
            if (markerPropNum != 0) {
                prop.setStorey(currentNum.divide(new BigDecimal(markerPropNum), RoundingMode.CEILING).intValue());
            }
            //计算已排
            for (Map.Entry<String, Long> sizeEntry : orderNumber.entrySet()) {
                if (!sizeEntry.getKey().equals(pointKey) && CollUtil.isNotEmpty(markerPropMap)) {
                    pointMaxNum.merge(sizeEntry.getKey(), markerPropMap.get(sizeEntry.getKey()) * prop.getStorey(), Integer::sum);
                }
            }
        }
        poiMarkerPropList.add(prop);
    }

    private static Map<String, List<MarkerPropBedNum>> getBatchMap(Map<String, List<MarkerPropBedNum>> partCodeMap, EasyPoiMarkerProp prop, List<String> sizeList) {
        Map<String, List<MarkerPropBedNum>> batchMap = new HashMap<>();
        if (CollUtil.isNotEmpty(partCodeMap)) {
            List<MarkerPropBedNum> batchPropNumList = partCodeMap.get(prop.getPartCode());
            if (CollUtil.isNotEmpty(batchPropNumList)) {
                Map<String, List<MarkerPropBedNum>> listMap = batchPropNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getArticleNo));
                batchPropNumList = listMap.entrySet().iterator().next().getValue();
                batchMap = batchPropNumList.stream().filter(i -> sizeList.contains(i.getMeasures())).collect(Collectors.groupingBy(MarkerPropBedNum::getMeasures));
            }
        }
        return batchMap;
    }

    private static Map<String, Long> getOrderNumber(Map<String, Long> orderSizeMap, Map<String, Integer> pointMaxNum, List<String> sizeList) {
        Map<String, Long> orderNumber;
        if (CollUtil.isNotEmpty(orderSizeMap)) {
            orderNumber = new HashMap<>();
            orderSizeMap.forEach((measures, sumNumber) -> {
                if (sizeList.contains(measures)) {
                    //混排已经排过的尺码数据，第一次进来是空的，后面进来是有数据的
                    Integer pointMax = pointMaxNum.get(measures);
                    if (pointMax != null) {
                        //减去混排已排过的数据
                        sumNumber = sumNumber - pointMax;
                    }
                    orderNumber.put(measures, sumNumber);
                }
            });
        } else {
            orderNumber = null;
        }
        return orderNumber;
    }

    /**
     * 如果articleNoAbbrJoinList为空，则取所有款式货号，如果articleNoAbbrJoinList不为空，则取表中的货号
     *
     * @param operateStatus         运行状态
     * @param batchId               批次id
     * @param styleId               样式id
     * @param articleNoAbbrJoinList 文章无缩写加入列表
     * @param model                 模型
     * @param articleNoList         文章无列表
     * @return {@link Boolean }
     */
    private Boolean handleArticleNo(Integer operateStatus, String batchId, String styleId, List<String> articleNoAbbrJoinList, Model model, List<String> articleNoList) {
        //货号列表

        Boolean allArticleNoBoolean = false;
        if (CollUtil.isEmpty(articleNoAbbrJoinList) || (articleNoAbbrJoinList.size() == 1 && StrUtil.isBlank(articleNoAbbrJoinList.get(0)))) {
            allArticleNoBoolean = getaBoolean(operateStatus, batchId, styleId, articleNoList);
        } else {
            allArticleNoBoolean = getaBoolean(styleId, articleNoAbbrJoinList, model, articleNoList);

        }
        List<String> returnArticleNoList = articleNoList.stream().distinct().toList();
        articleNoList.clear();
        articleNoList.addAll(returnArticleNoList);


        return allArticleNoBoolean;
    }

    /**
     * 获取所有货号
     *
     * @param operateStatus
     * @param batchId
     * @param styleId
     * @param articleNoList
     * @return
     */
    private Boolean getaBoolean(Integer operateStatus, String batchId, String styleId, List<String> articleNoList) {
        Boolean allArticleNoBoolean;
        //先校验是否已经弄过货号  ---> 如果是按照款式导入,应该删除对应的部种信息
        //更新唛架不做校验,新增才会做校验
        if (operateStatus.equals(UpdateStatus.ADD.getValue())) {
            List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().eqStyleId(styleId).batchId(batchId).build());
            if (CollUtil.isNotEmpty(markerProps)) {
                List<String> noList = markerProps.stream().map(MarkerProp::getArticleNo).distinct().toList();
                throw new ServiceException("按照款式导入时,当前款式已经导入过单独的货号,可先删除货号,货号:" + JSON.toJSONString(noList));
            }
        }

        //搜索全部的货号--->没有货号查询全部的货号
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(styleId).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new ServiceException("当前款式没有货号");
        }

        for (ModelColourGroup modelColourGroup : modelColourGroups) {
            articleNoList.add(modelColourGroup.getOldArticleNo());
        }
        allArticleNoBoolean = true;
        return allArticleNoBoolean;
    }

    /**
     * 获取所有货号
     *
     * @param styleId
     * @param articleNoAbbrJoinList
     * @param model
     * @param articleNoList
     * @return
     */
    private Boolean getaBoolean(String styleId, List<String> articleNoAbbrJoinList, Model model, List<String> articleNoList) {
        Boolean allArticleNoBoolean;
        List<String> blankArticleNo = articleNoAbbrJoinList.stream().filter(StrUtil::isBlank).toList();
        if (CollUtil.isNotEmpty(blankArticleNo)) {
            throw new ServiceException("已填过货号的表格不能存在编号为空的数据");
        }

        List<String> articleNos = new ArrayList<>();
        for (String articleNoAbbrJoin : articleNoAbbrJoinList) {


            String[] articleNoAbbrList = articleNoAbbrJoin.split(",");
            for (String articleNoAbbr : articleNoAbbrList) {
                if (StrUtil.isNotBlank(articleNoAbbr)) {
                    String replaceArticleNoAbb = articleNoAbbr.replace(" ", "");
                    articleNos.add(model.getModelCode() + replaceArticleNoAbb);
                }
            }
        }

        //过滤出对应的货号
        List<String> articleCheckList = articleNos.stream().distinct().toList();
        articleNoList.addAll(articleCheckList);

        if (CollUtil.isEmpty(articleNoList)) {
            throw new ServiceException("按照规范填写货号拼接," + JSON.toJSONString(articleNoAbbrJoinList));
        }
        //校验填写货号是否存在款式
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(styleId).oldArticleNoList(articleNoList).build());
        if (CollUtil.isEmpty(modelColourGroups) || modelColourGroups.stream().map(ModelColourGroup::getOldArticleNo).distinct().toList().size() != articleNoList.size()) {
            throw new ServiceException("生成货号在款式下面不存在:" + JSON.toJSONString(articleNoList));
        }

        allArticleNoBoolean = false;
        return allArticleNoBoolean;
    }

    /**
     * 检查数据
     *
     * @param propList 道具列表
     */
    private void checkData(List<EasyPoiMarkerProp> propList) {
        if (CollUtil.isNotEmpty(propList)) {
            for (EasyPoiMarkerProp prop : propList) {
                if (StrUtil.isBlank(prop.getImageName())) {
                    throw new CheckedException("排版图名称存在空值");
                }
                if (prop.getLength() == null) {
                    throw new CheckedException("长度存在空值");
                }
                if (StrUtil.isBlank(prop.getSizeNumber())) {
                    throw new CheckedException("已定位尺码数存在空值");
                }
                if (prop.getSizeSum() == null) {
                    throw new CheckedException("尺码总数存在空值");
                }
            }
        }
    }

    /**
     * 删除马克配比
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteMarkerProp(String id) {

        MarkerProp markerProp = biz.queryById(id);
        //处理删除唛架信息
        return handleDeleteMarkerProp(id, markerProp);
    }

    /**
     * 处理删除唛架信息
     *
     * @param id
     * @param markerProp
     * @return
     */
    private boolean handleDeleteMarkerProp(String id, MarkerProp markerProp) {
        //按照套装标识删除数据（兼容套装标识）
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().productInstructCropId(markerProp.getProductInstructCropId()).styleId(markerProp.getStyleId()).partCode(markerProp.getPartCode()).oldArticleNo(markerProp.getOldArticleNo()).build());

        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerProps.stream().map(MarkerProp::getId).toList()).build());
        if (CollUtil.isNotEmpty(markerPropBeds)) {
            bedBiz.remove(new LambdaQueryWrapper<MarkerPropBed>().eq(MarkerPropBed::getPropId, id));
        }
        List<MarkerPropBedNum> bedNumList = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerProps.stream().map(MarkerProp::getId).toList()).build());
        if (CollUtil.isNotEmpty(bedNumList)) {
            bedNumBiz.remove(new LambdaQueryWrapper<MarkerPropBedNum>().eq(MarkerPropBedNum::getPropId, id));
        }
        return biz.removeBatchByIds(markerProps);
    }


    /**
     * 删除布种信息(同安)
     *
     * @param id
     * @return
     */
    public Boolean taNewDeleteMarkerProp(String id) {

        MarkerProp markerProp = biz.queryById(id);
        if (markerProp == null) {
            throw new ServiceException("查询不到唛架信息,请检查主键来源");
        }

        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().cropPushStatus(Boolean.TRUE).propId(id).build());
        if (CollUtil.isNotEmpty(markerPropBeds)) {
            throw new ServiceException("已下发不可删除数据");
        }

//        if (ProductInstructCropStatus.COMPLETE_PUSH.getValue().equals(markerProp.getCropDetailStatus())) {
//            throw new ServiceException("已下发不可删除数据");
//        }
        //处理删除唛架信息
        return handleDeleteMarkerProp(id, markerProp);
    }


    /**
     * 解析并更新马克配比数据
     *
     * @param param 参数
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateMarkerProp(String param) {
        return resolveParam(param);
    }


    /**
     * 同安新接口-更新 MARKER_PROP
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean taNewUpdateMarkerProp(String param) {
        JSONObject rootObj = JSONUtil.parseObj(param);
        //获取货号
        String articleNo = getJSONObjectKey(rootObj.getStr("articleNo"), "货号不能为空:articleNo");
        //获取裁剪指令单id
        String productInstructCropId = getJSONObjectKey(rootObj.getStr("productInstructCropId"), "裁剪指令单主键不能未空:productInstructCropId");
        //查询指令单
        InstructCrop instructCrop = instructCropBiz.queryById(productInstructCropId);
        if (instructCrop == null) {
            throw new ServiceException("查询不到裁剪指令单主数据");
        }
        //获取尺码基表中的所有数据当匹配项
        List<String> sizeStrList = getSizeList(instructCrop);
        //因为唛架主表中的关键数据只有一个部位，更新是基于部位之下做更新的，所以，这里不会对主表进行更新。主表数据直接拿出来即可
        Map<String, List<MarkerProp>> propMap = getPropMap(MarkerPropQueryDto.builder()
                .oldArticleNo(articleNo)
                .productInstructCropId(productInstructCropId).build());

        //获取当前货号下的唛架详情
        JSONObject tmpRoot = rootObj.getJSONObject("markerTable");
        JSONObject headerRoot = getJsonObject(tmpRoot);
        //获取部件代码
        String partCode = headerRoot.getStr("partCode");

        //获取计量单位
        String unit = headerRoot.getStr("unit");
        //克重
        String weight = headerRoot.getStr("weight");
        //幅宽
        String width = headerRoot.getStr("width");

        //获取排版合计(计算排版数量是否大于裁剪订单数量)
        //先注释了，后续如果不允许多裁这几注释放开，暂时注释代码不要删除
//        JSONArray footer = tmpRoot.getJSONArray("footer");
//        if (CollUtil.isNotEmpty(footer)){
//            //获取排版合计(校验裁剪数量是否大于订单数量)
//            JSONObject tmpObj = footer.getJSONObject(0);
//            sizeStrList.forEach(size -> {
//                JSONObject jsonObject = tmpObj.getJSONObject(size);
//                if (jsonObject.containsKey("yp") && jsonObject.containsKey("order")){
//                    if (jsonObject.getInt("yp") > jsonObject.getInt("order")){
//                        throw new ServiceException("尺码:"+size+",数量已排有超出");
//                    }
//                }
//            });
//        }


        List<MarkerProp> markerPropList = propMap.get(partCode.split("/")[0]);
        if (markerPropList == null) {
            throw new ServiceException("唛架更新失败");
        }
        //更新唛架，更新他的状态
        biz.updateBatchById(markerPropList);


        JSONObject rootTable = tmpRoot.getJSONObject("table");
        //获取当前所有尺码 --> 尺码使用款式尺码即可

        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropList.stream().map(MarkerProp::getId).toList()).build());
        List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerPropList.stream().map(MarkerProp::getId).toList()).build());

        //查询历史数据
        //床次 --> 裁剪id+唛架id+床次id
        Map<String, List<MarkerPropBed>> markerPropBedGroupMap = getPropBedGroupMap(markerPropBeds);
        //床次明细  --> 唛架id+床次--> 分组明细
        Map<String, List<MarkerPropBedNum>> bedNumIdGroup = getBedNumIdGroup(markerPropBedNums);
        //查询历史已保存过的床次数据(床次规则)
//        List<InstructCrop> instructCrops = instructCropBiz.queryList(InstructCropQueryDto.builder().productionOrderId(instructCrop.getProductionOrderId()).build());


        //新增床次
        List<MarkerPropBedAddDto> addMarkerPropBedDtoList = new ArrayList<>();
        //更新床次
        List<MarkerPropBed> updateMarkerPropBedList = new ArrayList<>();
        //删除床次
        List<String> deleteBedIdList = new ArrayList<>();
        //新增床次明细
        List<MarkerPropBedNumAddDto> addBedNumList = new ArrayList<>();
        //删除床次明细
        List<String> deleteBedNumIdList = new ArrayList<>();

        //遍历唛架
        for (MarkerProp markerProp : markerPropList) {

            //这里其实在里面遍历调别的方法就行了，因为 markerPropList 只有一个，为了防止代码重复以及复杂
            List<Integer> allBedCodeList = markerPropBedNumService.getAllBedCode(markerProp);
            long bedCode = allBedCodeList.size() + 1;
            AtomicLong bedCodeRule = new AtomicLong(bedCode);

            //校验重复床次
            handleRepeatBedCode(markerProp, bedCodeRule, addMarkerPropBedDtoList, allBedCodeList);

            dataProcessing(markerProp, markerPropBedGroupMap, deleteBedIdList, rootTable, unit, weight, updateMarkerPropBedList,
                    bedNumIdGroup, deleteBedNumIdList, sizeStrList, addBedNumList, bedCodeRule, addMarkerPropBedDtoList,allBedCodeList);

        }

        // 统一数据保存
        unifiedDataStorage(deleteBedIdList, deleteBedNumIdList, addMarkerPropBedDtoList, updateMarkerPropBedList, addBedNumList);

        return true;
    }

    private void unifiedDataStorage(List<String> deleteBedIdList, List<String> deleteBedNumIdList, List<MarkerPropBedAddDto> addMarkerPropBedDtoList, List<MarkerPropBed> updateMarkerPropBedList, List<MarkerPropBedNumAddDto> addBedNumList) {
        //删除床次
        if (CollUtil.isNotEmpty(deleteBedIdList)) {
            //校验删除的床次明细是否已下发
            List<MarkerPropBed> markerPropBeds1 = bedBiz.queryList(MarkerPropBedQueryDto.builder().cropPushStatus(Boolean.TRUE).idList(deleteBedIdList).build());
            bedBiz.removeBatchByIds(deleteBedIdList);

        }
        //删除床次明细
        if (CollUtil.isNotEmpty(deleteBedNumIdList)) {
            bedNumBiz.removeBatchByIds(deleteBedNumIdList);
        }

        //新增床次
        if (CollUtil.isNotEmpty(addMarkerPropBedDtoList)) {
            bedBiz.batchAdd(addMarkerPropBedDtoList);

//            //更新唛架布种状态
//            List<MarkerProp> updateMarkerPropStatusList = propIdList.stream().map(propId -> MarkerProp.builder().id(propId).cropDetailStatus(ProductInstructCropStatus.WAIT_PUSH.getValue()).build()).toList();
//            biz.updateBatchById(updateMarkerPropStatusList);
//
            List<String> propIdList = addMarkerPropBedDtoList.stream().map(MarkerPropBedAddDto::getPropId).distinct().toList();
            List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(propIdList).build());
            List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().idList(propIdList).build());

            //如果是已下发新增床次，更改为待下发状态
            markerProps.forEach(markerProp -> {
                if (markerProp.getCropDetailStatus().equals(ProductInstructCropStatus.COMPLETE_PUSH.getValue())){
                    biz.updateById(MarkerProp.builder().id(markerProp.getId()).cropDetailStatus(ProductInstructCropStatus.PART_PUSH.getValue()).build());
                }
            });
//
//            UpdateWrapper<MarkerProp> propUpdateWrapper = new UpdateWrapper<>();
//            propUpdateWrapper.set("crop_detail_status", ProductInstructCropStatus.WAIT_PUSH.getValue());
//            propUpdateWrapper.in("id", propIdList);
//            propUpdateWrapper.ne("crop_detail_status", ProductInstructCropStatus.WAIT_MARKER.getValue());
//            biz.update(propUpdateWrapper);
        }
        //更新床次
        if (CollUtil.isNotEmpty(updateMarkerPropBedList)) {
            bedBiz.updateBatchById(updateMarkerPropBedList);
        }

        //新增床次明细
        if (CollUtil.isNotEmpty(addBedNumList)) {
            bedNumBiz.batchAdd(addBedNumList);
        }
    }

    /**
     * 同安更新保存唛架优化 核心逻辑处理
     * @param markerProp 唛架
     * @param markerPropBedGroupMap 床次
     * @param deleteBedIdList 床次删除
     * @param rootTable 根表
     * @param unit 单位
     * @param weight 克重
     * @param updateMarkerPropBedList 床次更新
     * @param bedNumIdGroup 床次
     * @param deleteBedNumIdList 床次明细删除
     * @param sizeStrList 尺码
     * @param addBedNumList 床次明细新增
     * @param bedCodeRule 床次规则
     * @param addMarkerPropBedDtoList 唛架床次新增
     */
    private static void dataProcessing(MarkerProp markerProp, Map<String, List<MarkerPropBed>> markerPropBedGroupMap,
                                       List<String> deleteBedIdList, JSONObject rootTable, String unit, String weight, 
                                       List<MarkerPropBed> updateMarkerPropBedList, Map<String, List<MarkerPropBedNum>> bedNumIdGroup,
                                       List<String> deleteBedNumIdList, List<String> sizeStrList, List<MarkerPropBedNumAddDto> addBedNumList,
                                       AtomicLong bedCodeRule, List<MarkerPropBedAddDto> addMarkerPropBedDtoList,
                                       List<Integer> allBedCodeList) {
        //获取床次数据(下面判断是否删除)
        List<MarkerPropBed> markerPropBedList = markerPropBedGroupMap.get(markerProp.getId());
        if (CollUtil.isNotEmpty(markerPropBedList)) {
            deleteBedIdList.addAll(markerPropBedList.stream().map(MarkerPropBed::getId).toList());
        }
        //获取数据源
        JSONArray dataSource = rootTable.getJSONArray("dataSource");
        if (CollUtil.isEmpty(dataSource)) {
            //过滤是否有待拉布的床次数据，如有全部删除
            if (CollUtil.isNotEmpty(markerPropBedList)) {
                boolean anyMatch = markerPropBedList.stream().anyMatch(MarkerPropBed::getCropPushStatus);
                if (anyMatch) {
                    throw new ServiceException("有已下发裁剪的不可删除床次");
                }
            }
            return;
        }


        //更新数据处理
        Map<String, MarkerPropBed> markerPropBedMap;
        if (CollUtil.isNotEmpty(markerPropBedList)) {
            markerPropBedMap = markerPropBedList.stream().collect(Collectors.toMap(MarkerPropBed::getId, Function.identity()));
        } else {
            markerPropBedMap = new HashMap<>();
        }

        //遍历数据源
        for (int j = 0; j < dataSource.size(); j++) {
            //获取数据源(床次维度)
            JSONObject tmpObj = dataSource.getJSONObject(j);
            //判断是更新 或者  新增  或者是删除
            if (tmpObj.containsKey("bedId")) {
                String bedId = tmpObj.getStr("bedId");
                //需要删除的数据过滤更新的id
                deleteBedIdList.remove(bedId);

                //更新处理
                MarkerPropBed markerPropBed = markerPropBedMap.get(bedId);
                //如果床次已下发，不进行修改
                if (markerPropBed.getCropPushStatus()) {
                    continue;
                }

                markerPropBed.setStorey(tmpObj.getInt("storey"));
                markerPropBed.setMarker(tmpObj.getInt("marker"));
                markerPropBed.setMarkerPropLength(new BigDecimal(tmpObj.getStr("markerPropLength")));
                if (tmpObj.getStr("actualWidth") != null || StrUtil.isNotBlank(tmpObj.getStr("actualWidth"))) {
                    markerPropBed.setActualWidth(new BigDecimal(tmpObj.getStr("actualWidth")));
                }

//                    markerPropBed.setClothUsage(new BigDecimal(tmpObj.getStr("clothUsage")));

                //用布量计算
                BigDecimal clothUsage = getClothUsageBigDecimal(markerPropBed, unit, weight,markerProp.getCropLoss());
                markerPropBed.setClothUsage(clothUsage);

                //床次货号设置
                markerPropBed.setArticleNo(markerProp.getArticleNo());
                if (tmpObj.getStr("articleNoList") != null || StrUtil.isNotBlank(tmpObj.getStr("articleNoList"))) {
                    List<String> articleNoList = tmpObj.getBeanList("articleNoList", String.class);
                    markerPropBed.setArticleNo(String.join("/", articleNoList));
                }

                updateMarkerPropBedList.add(markerPropBed);

                //获取该床次下所有的床次明细数据
                List<MarkerPropBedNum> markerPropBedNumList = bedNumIdGroup.get(bedId);
                if (CollUtil.isNotEmpty(markerPropBedNumList)) {
                    //需要删除的数据
                    deleteBedNumIdList.addAll(markerPropBedNumList.stream().map(MarkerPropBedNum::getId).toList());
                }
                //新增裁剪
                List<MarkerPropBedNumAddDto> propBedNumAddDtos = getMarkerPropBedNumAddDtoList(markerProp, sizeStrList, tmpObj, bedId, markerPropBed);
                addBedNumList.addAll(propBedNumAddDtos);
            } else {
                //新增

                //校验重复床次
                handleRepeatBedCode(markerProp, bedCodeRule, addMarkerPropBedDtoList, allBedCodeList);

                //插入床次信息
                MarkerPropBedAddDto bedAddDto = getMarkerPropBedAddDto(markerProp, bedCodeRule, tmpObj, unit, weight);
                addMarkerPropBedDtoList.add(bedAddDto);
                //插入床次数值信息
                List<MarkerPropBedNumAddDto> bedNumList = getMarkerPropBedNumAddDtoList(markerProp, sizeStrList, tmpObj, bedAddDto);
                //新增床次明细
                if (CollUtil.isNotEmpty(bedNumList)) {
                    addBedNumList.addAll(bedNumList);
                }
            }
        }
    }

    /**
     * 校验重复床次
     * @param markerProp
     * @param bedCodeRule
     * @param addMarkerPropBedDtoList
     * @param allBedCodeList
     */
    private static void handleRepeatBedCode(MarkerProp markerProp, AtomicLong bedCodeRule, List<MarkerPropBedAddDto> addMarkerPropBedDtoList, List<Integer> allBedCodeList) {
        //床次自增(判断是否有重叠的床次(裁剪任务拆分床次 允许手填，这里就得校验去重))
        while (allBedCodeList.contains((int) bedCodeRule.get())){
            bedCodeRule.getAndIncrement();
//                bedCode = allBedCodeList.size() + 1;

            //废弃数据,防止床次手动填写导致床次计算规则出现问题
            addMarkerPropBedDtoList.add(MarkerPropBedAddDto.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .productInstructCropId(markerProp.getProductInstructCropId())
                    .delFlag(Boolean.TRUE)
                    .bedCode(0)
                    .propId(markerProp.getId())
                    .styleId(markerProp.getStyleId())
                    .partCode(markerProp.getPartCode())
                    .selectPartCode(markerProp.getSelectPartCode())
                    .build());
        }
    }

    private static List<MarkerPropBedNumAddDto> getMarkerPropBedNumAddDtoList(MarkerProp markerProp, List<String> sizeStrList, JSONObject tmpObj, MarkerPropBedAddDto bedAddDto) {
        List<MarkerPropBedNumAddDto> bedNumList = new ArrayList<>();
        for (String size : sizeStrList) {
            String key = size;
            //如果分部件排版，这边需要拼接套装标识
            if (markerProp.getSeparateStatus()) {
                key = size + (StrUtil.isNotBlank(markerProp.getSuit()) ? markerProp.getSuit() : "");
            }
            if (tmpObj.containsKey(key) && StrUtil.isNotBlank(String.valueOf(tmpObj.get(key))) && isNumber(String.valueOf(tmpObj.get(key)))) {
                MarkerPropBedNumAddDto bedNumAddDto = new MarkerPropBedNumAddDto();
                bedNumAddDto.setProductInstructCropId(markerProp.getProductInstructCropId());
                bedNumAddDto.setStyleId(markerProp.getStyleId());
                bedNumAddDto.setArticleNo(markerProp.getArticleNo());
                bedNumAddDto.setOldArticleNo(markerProp.getOldArticleNo());
                bedNumAddDto.setSuit(markerProp.getSuit());
                bedNumAddDto.setPropId(markerProp.getId());
                bedNumAddDto.setPropBedId(bedAddDto.getId());
                bedNumAddDto.setPartCode(markerProp.getPartCode());
                bedNumAddDto.setBedCode(bedAddDto.getBedCode());
                bedNumAddDto.setMeasures(size);
                bedNumAddDto.setSizeMaker(tmpObj.getInt(key));
                BigDecimal quality = new BigDecimal(String.valueOf(tmpObj.getInt(key))).multiply(new BigDecimal(bedAddDto.getStorey()));
                bedNumAddDto.setQuality(quality.longValue());
                bedNumList.add(bedNumAddDto);
            }

        }
        return bedNumList;
    }

    private static MarkerPropBedAddDto getMarkerPropBedAddDto(MarkerProp markerProp, AtomicLong bedCodeRule, JSONObject tmpObj, String unit, String weight) {
        MarkerPropBedAddDto bedAddDto = new MarkerPropBedAddDto();
        bedAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        bedAddDto.setProductInstructCropId(markerProp.getProductInstructCropId());
        bedAddDto.setStyleId(markerProp.getStyleId());
        bedAddDto.setArticleNo(markerProp.getArticleNo());
        bedAddDto.setOldArticleNo(markerProp.getOldArticleNo());
        bedAddDto.setSuit(markerProp.getSuit());
        bedAddDto.setPropId(markerProp.getId());
        bedAddDto.setPartCode(markerProp.getPartCode());
        bedAddDto.setSelectPartCode(markerProp.getSelectPartCode());
        

        bedAddDto.setBedCode((int) bedCodeRule.getAndIncrement());
        if (tmpObj.getInt("storey") == null || tmpObj.getInt("storey") == 0) {
            throw new ServiceException("床次" + bedAddDto.getBedCode() + "的层数不能为空或者为0");
        }
        Integer storey = tmpObj.getInt("storey");
        bedAddDto.setStorey(storey);
        Integer marker = tmpObj.getInt("marker");
        bedAddDto.setMarker(marker);
        bedAddDto.setMarkerPropLength(new BigDecimal(tmpObj.getStr("markerPropLength")));
        if (tmpObj.getStr("actualWidth") != null || StrUtil.isNotBlank(tmpObj.getStr("actualWidth"))) {
            bedAddDto.setActualWidth(new BigDecimal(tmpObj.getStr("actualWidth")));
        }


        //用布量计算
        MarkerPropBed markerPropBed = BeanUtil.copyProperties(bedAddDto, MarkerPropBed.class);
        BigDecimal clothUsage = getClothUsageBigDecimal(markerPropBed, unit, weight,markerProp.getCropLoss());
        bedAddDto.setClothUsage(clothUsage);
        return bedAddDto;
    }

    private static List<MarkerPropBedNumAddDto> getMarkerPropBedNumAddDtoList(MarkerProp markerProp, List<String> sizeStrList, JSONObject tmpObj, String bedId, MarkerPropBed markerPropBed) {
        List<MarkerPropBedNumAddDto> propBedNumAddDtos = new ArrayList<>();
        //更新床次明细
        for (String size : sizeStrList) {
            //历史床次
            if (tmpObj.containsKey(size) && StrUtil.isNotBlank(String.valueOf(tmpObj.get(size))) && isNumber(String.valueOf(tmpObj.get(size)))) {
                MarkerPropBedNumAddDto bedNumAddDto = new MarkerPropBedNumAddDto();
                bedNumAddDto.setStyleId(markerProp.getStyleId());
                bedNumAddDto.setProductInstructCropId(markerProp.getProductInstructCropId());
                bedNumAddDto.setArticleNo(markerProp.getArticleNo());
                bedNumAddDto.setOldArticleNo(markerProp.getOldArticleNo());
                bedNumAddDto.setSuit(markerProp.getSuit());
                bedNumAddDto.setPropId(markerProp.getId());
                bedNumAddDto.setPropBedId(bedId);
                bedNumAddDto.setPartCode(markerProp.getPartCode());
                bedNumAddDto.setBedCode(markerPropBed.getBedCode());
                bedNumAddDto.setMeasures(size);
                bedNumAddDto.setSizeMaker(tmpObj.getInt(size));
                BigDecimal quality = new BigDecimal(String.valueOf(tmpObj.getInt(size))).multiply(new BigDecimal(markerPropBed.getStorey()));
                bedNumAddDto.setQuality(quality.longValue());
                propBedNumAddDtos.add(bedNumAddDto);
            }
        }
        return propBedNumAddDtos;
    }

    private static Map<String, List<MarkerPropBedNum>> getBedNumIdGroup(List<MarkerPropBedNum> markerPropBedNums) {
        Map<String, List<MarkerPropBedNum>> bedNumIdGroup;
        if (CollUtil.isNotEmpty(markerPropBedNums)) {
            //明细id分组
            bedNumIdGroup = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
        } else {
            bedNumIdGroup = new HashMap<>();
        }
        return bedNumIdGroup;
    }

    private static Map<String, List<MarkerPropBed>> getPropBedGroupMap(List<MarkerPropBed> markerPropBeds) {
        Map<String, List<MarkerPropBed>> markerPropBedGroupMap;
        if (CollUtil.isNotEmpty(markerPropBeds)) {
            markerPropBedGroupMap = markerPropBeds.stream().collect(Collectors.groupingBy(MarkerPropBed::getPropId));
        } else {
            markerPropBedGroupMap = new HashMap<>();
        }
        return markerPropBedGroupMap;
    }

    private static JSONObject getJsonObject(JSONObject tmpRoot) {
        JSONObject headerRoot = tmpRoot.getJSONObject("header");
        if (headerRoot == null) {
            throw new ServiceException("唛架数据异常，没有表头数据，请查验");
        }
        return headerRoot;
    }

    private Map<String, List<MarkerProp>> getPropMap(MarkerPropQueryDto articleNo) {
        List<MarkerProp> markerProps = biz.queryList(articleNo);
        Map<String, List<MarkerProp>> propMap = new HashMap<>();
        if (CollUtil.isNotEmpty(markerProps)) {
            propMap = markerProps.stream().collect(Collectors.groupingBy(MarkerProp::getPartCode));
        }
        return propMap;
    }

    private List<String> getSizeList(InstructCrop instructCrop) {
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(instructCrop.getModelId()).build());
        List<String> sizeStrList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelSizes)) {
            sizeStrList = modelSizes.stream().map(ModelSize::getDataSizeName).toList();
        }
        return sizeStrList;
    }

    private static String getJSONObjectKey(String rootObj, String message) {
        if (StrUtil.isBlank(rootObj)) {
            throw new ServiceException(message);
        }
        return rootObj;
    }

    private static BigDecimal getClothUsageBigDecimal(MarkerPropBed markerPropBed, String unit, String weight,BigDecimal cropLoss) {
        BigDecimal clothUsage = new BigDecimal(markerPropBed.getStorey()).multiply(markerPropBed.getMarkerPropLength());

        if (cropLoss != null && cropLoss.compareTo(BigDecimal.ZERO) != 0){
            clothUsage = clothUsage.multiply(cropLoss);
        }

        if (StrUtil.isNotBlank(unit)) {
            if ("M".equals(unit)) {
                //(马克长*层数)
//                            clothUsage = new BigDecimal(markerPropBed.getStorey()).multiply(markerPropBed.getMarkerPropLength());
            } else if ("Y".equals(unit)) {
                clothUsage = clothUsage.divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);
            } else if ("KG".equals(unit)) {
                //(马克长 * 层数 * 实际幅宽 * 克重 / 1000)
                //幅宽
                if (markerPropBed.getActualWidth() != null) {
                    clothUsage = clothUsage.multiply(markerPropBed.getActualWidth());
                }
                //克重
                if (StrUtil.isNotBlank(weight)) {
//                    clothUsage = clothUsage.multiply(new BigDecimal(weight).divide(new BigDecimal("1000")));
                    clothUsage = clothUsage.multiply(new BigDecimal(weight));
                }
            }
        }
        return clothUsage;
    }

    /**
     * 查询唛架动态表格接口
     *
     * @param markerPropQueryDto 标记道具查询dto
     * @return {@link Object}
     */
    @Override
    public Object queryDynamicMarkerProp(MarkerPropQueryDto markerPropQueryDto) {
        CropPlanTimes cropPlanTimes = cropPlanTimesBiz.queryById(markerPropQueryDto.getCropPlanTimesId());
        //1.生成数据
        //1.1 获取主表
        List<MarkerPropBed> bedList = new ArrayList<>();
        List<MarkerPropBedNum> bedNumList = new ArrayList<>();
        List<CropPlanTimesDetail> timesDetailList = new ArrayList<>();
        List<String> sizeList = new ArrayList<>();
        boolean initFlag = true;
        if (StrUtil.isNotEmpty(markerPropQueryDto.getBatchId())) {
            initFlag = false;
            MarkerProp markerProp = biz.queryByModel(MarkerPropQueryDto.builder()
                    .eqBatchId(markerPropQueryDto.getBatchId())
                    .eqStyleId(cropPlanTimes.getModelId())
                    .eqArticleNo(cropPlanTimes.getArticleNo())
                    .partCode(cropPlanTimes.getPartCode()).build());
            //1.2 获取主表以及附加的子表信息
            bedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().eqPropId(markerProp.getId()).build());
            bedNumList = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().eqPropId(markerProp.getId()).build());
            //1.3裁剪单数据
            timesDetailList = cropPlanTimesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder()
                    .eqCropPlanId(cropPlanTimes.getCropPlanId())
                    .eqPartCode(cropPlanTimes.getPartCode())
                    .eqArticleNo(cropPlanTimes.getArticleNo())
                    .markerBatchId(markerPropQueryDto.getBatchId())
                    .build());
            //1.4款式下所有尺码
            sizeList = commonLogic.getSizeList(cropPlanTimes.getModelId());
        }

        //2.拼装数据
        return mixDynamicTable(bedList, bedNumList, timesDetailList, sizeList, initFlag);
    }

    /**
     * 列表查询实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link MarkerPropViewDto}>
     */
    @Override
    public List<MarkerPropViewDto> queryList(MarkerPropQueryDto queryDto) {

        List<MarkerProp> markerProps = biz.queryList(queryDto);
        if (CollUtil.isEmpty(markerProps)) {
            return null;
        }
        List<MarkerPropViewDto> viewDtoList = MarkerPropMapper.INSTANCE.entityList2ViewDtoList(markerProps);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 校验导入的唛架
     *
     * @param file    文件
     * @param batchId 批次id
     * @param styleId 样式id
     */
    @Override
    public List<String> checkImportMarker(MultipartFile file, String batchId, String styleId) {
        List<EasyPoiMarkerProp> propList = new ArrayList<>();
        try {
            propList = getEasyPoiMarkerProps(file);
        } catch (IOException e) {
            throw new CheckedException("导入文件失败");
        }
        if (CollUtil.isEmpty(propList)) {
            throw new CheckedException("导入文件异常");
        }

        // 校验尺码 --> 只需要款式下面的尺码就好
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(styleId).build());
        if (CollUtil.isEmpty(modelSizeList)) {
            throw new ServiceException("未找到该款式对应尺码信息");
        }
        List<String> sizeNameList = modelSizeList.stream().map(ModelSize::getDataSizeName).toList();

        //根据唛架批次查询对应的国家订单数量 --> 查询批次关联的国家 与 订单的国家一一对应
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
        if (CollUtil.isEmpty(ruleCountryViewDtos)) {
            throw new ServiceException("找不到对应的国家信息");
        }
        List<String> countryIdList = ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqStyleId(styleId).countryIdList(countryIdList).build());
        if (CollUtil.isEmpty(orders)) {
            throw new ServiceException("找不到对应的国家订单信息");
        }
        List<String> orderIdList = orders.stream().map(Order::getId).toList();

        //计算所有订单数量列表  ----> 根据货号查询对应的货号下面的订单数据
        List<OrderDetailsViewDto> orderDetailsViewDtoList = orderDetailsService.queryList(OrderDetailsQueryDto.builder().eqStyleId(styleId).orderIdList(orderIdList).build());
        Map<String, List<OrderDetailsViewDto>> orderDetailsArticleNoGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(orderDetailsViewDtoList)) {
            orderDetailsArticleNoGroup = orderDetailsViewDtoList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo));
        }
        //获取所有的货号
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(styleId).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new CheckedException("当前款无货号信息");
        }
        List<String> oldArticleNoList = modelColourGroups.stream().map(ModelColourGroup::getOldArticleNo).distinct().toList();


        Map<String, List<MarkerPropBedNum>> markerPropBedNumArticleNoGroupMap = getBedNumArticleNoGroupMap(batchId, styleId, oldArticleNoList);

        //二次解析数据
        disassemblyPoiDto(propList);
        //如果订单编号为空，则默认为款的所有货号
        for (EasyPoiMarkerProp easyPoiMarkerProp : propList) {
            if (CollUtil.isEmpty(easyPoiMarkerProp.getArticleNoList())) {
                easyPoiMarkerProp.setArticleNoList(oldArticleNoList);
            }
        }

        //校验尺码 --->导入唛架
        List<String> badSize = propList.stream().flatMap(a -> a.getSizeMarkers().stream()).map(EasyPoiSizeMarker::getMeasures).distinct()
                .filter(item -> !sizeNameList.contains(item)).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(badSize)) {
            throw new ServiceException("未找到该款式对应:" + badSize + "尺码信息");
        }


        //对解析的数据进行筛选，只保留bom中存在部位的数据
        List<ModelBomViewDto> bomViewDtoList = modelBomBiz.selectByArticleNoList(styleId, oldArticleNoList);
        if (CollUtil.isEmpty(bomViewDtoList)) {
            throw new CheckedException("当前导入的款式下，bom为空");
        }
        Map<String, List<String>> partCodeMap = bomViewDtoList.stream().collect(Collectors.groupingBy(ModelBomViewDto::getArticleNo, Collectors.mapping(ModelBomViewDto::getPartCode, Collectors.toList())));

        //忽略掉不在系统内基础数据的部位代码的数据
        List<String> allEscmPartCode = bomViewDtoList.stream().map(ModelBomViewDto::getEscmPartCode).filter(StrUtil::isNotBlank).distinct().toList();
        propList = propList.stream().filter(i -> allEscmPartCode.contains(i.getPartCode())).toList();

        //校验部位代码是否重复
        long beforeCount = propList.stream().map(EasyPoiMarkerProp::getPartCode).filter(StrUtil::isNotBlank).distinct().count();
        long afterCount = propList.stream().filter(i -> StrUtil.isNotBlank(i.getPartCode())).map(i -> i.getPartCode().replaceAll("\\d", "")).distinct().count();
        if (afterCount != beforeCount) {
            throw new CheckedException("当前款式的BOM下MES部位代码存在重复");
        }
        //获得货号与对应的数据
        Map<String, List<EasyPoiMarkerProp>> importArticleNoMap = propList.stream()
                .flatMap(i -> i.getArticleNoList().stream().map(j -> new AbstractMap.SimpleEntry<>(j, i)))
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue,
                                Collectors.toList())));
        List<String> errorMsg = new ArrayList<>();
        if (CollUtil.isNotEmpty(importArticleNoMap)) {
            handleData(orderDetailsArticleNoGroup, markerPropBedNumArticleNoGroupMap, importArticleNoMap, partCodeMap, errorMsg);
        }

        return CollUtil.isEmpty(errorMsg) ? Collections.singletonList("校验正常") : errorMsg;
    }

    private Map<String, List<MarkerPropBedNum>> getBedNumArticleNoGroupMap(String batchId, String styleId, List<String> oldArticleNoList) {
        //获取已导入的部位  ----> 根据货号条件查询已经导入过的部位信息
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().eqBatchId(batchId)
                .eqStyleId(styleId).oldArticleNoList(oldArticleNoList).build());

        Map<String, List<MarkerPropBedNum>> markerPropBedNumArticleNoGroupMap = new HashMap<>();
        if (CollUtil.isNotEmpty(markerProps)) {
            List<String> markerPropIdList = markerProps.stream().map(MarkerProp::getId).toList();
            //计算当前所有已存在批次的数量列表
            List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerPropIdList).oldArticleNoList(oldArticleNoList).build());
            if (CollUtil.isNotEmpty(markerPropBedNums)) {
                markerPropBedNumArticleNoGroupMap = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getOldArticleNo));
            }
        }
        return markerPropBedNumArticleNoGroupMap;
    }

    private static void handleData(Map<String, List<OrderDetailsViewDto>> orderDetailsArticleNoGroup, Map<String, List<MarkerPropBedNum>> markerPropBedNumArticleNoGroupMap, Map<String, List<EasyPoiMarkerProp>> importArticleNoMap, Map<String, List<String>> partCodeMap, List<String> errorMsg) {
        Map<String, List<OrderDetailsViewDto>> finalOrderDetailsArticleNoGroup = orderDetailsArticleNoGroup;
        Map<String, List<MarkerPropBedNum>> finalMarkerPropBedNumArticleNoGroupMap = markerPropBedNumArticleNoGroupMap;
        importArticleNoMap.forEach((articleNo, tmpArticleNoList) -> {
            //根据货号得到导入的部位
            List<String> importPartCode = tmpArticleNoList.stream().map(EasyPoiMarkerProp::getPartCode).toList();
            //获取款式中已有的部件代码
            if (CollUtil.isNotEmpty(partCodeMap) && partCodeMap.containsKey(articleNo)) {
                List<String> tmpModelPartCodeList = partCodeMap.get(articleNo);
                List<String> list = tmpModelPartCodeList.stream().filter(i -> StrUtil.isNotBlank(i) && !importPartCode.contains(i)).toList();
                if (CollUtil.isNotEmpty(list)) {
                    errorMsg.add("货号: " + articleNo + "的部位:" + list.stream().filter(StrUtil::isNotBlank).toList() + " 没有导入唛架");
                }
            }
            //获取这个货号下所有的尺码
            List<String> allMeasureSize = tmpArticleNoList.stream()
                    .flatMap(i -> i.getSizeMarkers().stream())
                    .map(EasyPoiSizeMarker::getMeasures).distinct().toList();
            //根据货号得到当前导入的尺码
            Map<String, Long> tmpAllMeasureMap = new HashMap<>();
            Map<String, Long> tmpAlreadyMeasureMap = new HashMap<>();
            if (CollUtil.isNotEmpty(finalOrderDetailsArticleNoGroup) && finalOrderDetailsArticleNoGroup.containsKey(articleNo)) {
                List<OrderDetailsViewDto> tmpOrderDetail = finalOrderDetailsArticleNoGroup.get(articleNo);
                tmpAllMeasureMap = tmpOrderDetail.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures, Collectors.summingLong(OrderDetailsViewDto::getNumber)));
            }

            if (CollUtil.isNotEmpty(finalMarkerPropBedNumArticleNoGroupMap) && finalMarkerPropBedNumArticleNoGroupMap.containsKey(articleNo)) {
                List<MarkerPropBedNum> tmpMarkerPropBedNum = finalMarkerPropBedNumArticleNoGroupMap.get(articleNo);
                Map.Entry<String, List<MarkerPropBedNum>> listEntry = tmpMarkerPropBedNum.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPartCode)).entrySet().iterator().next();
                tmpAlreadyMeasureMap = listEntry.getValue().stream().collect(Collectors.groupingBy(MarkerPropBedNum::getMeasures, Collectors.summingLong(MarkerPropBedNum::getQuality)));
            }
            if (CollUtil.isNotEmpty(tmpAllMeasureMap)) {
                Map<String, Long> finalTmpAlreadyMeasureMap = tmpAlreadyMeasureMap;
                //获取当前唛架所有的尺码
                Set<String> resultKeys = new HashSet<>();
                if (CollUtil.isNotEmpty(finalTmpAlreadyMeasureMap)) {
                    resultKeys = tmpAllMeasureMap.entrySet().stream()
                            .filter(entry -> !finalTmpAlreadyMeasureMap.containsKey(entry.getKey()) ||
                                    !Objects.equals(finalTmpAlreadyMeasureMap.get(entry.getKey()), entry.getValue()))
                            .map(Map.Entry::getKey).collect(Collectors.toSet());
                } else {
                    resultKeys = tmpAllMeasureMap.keySet();
                }
                //获取没有导入的尺码并返回错误信息
                List<String> notImportMeasure = resultKeys.stream().filter(i -> !allMeasureSize.contains(i)).toList();
                if (CollUtil.isNotEmpty(notImportMeasure)) {
                    errorMsg.add("货号:" + articleNo + " 尺码:" + StrUtil.join(",", notImportMeasure) + " 没有导入唛架");
                }
            }
        });
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<MarkerPropViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {


            List<String> articleNoList = viewDtoList.stream().map(MarkerPropViewDto::getArticleNo).collect(Collectors.toList());
//            String styleId = viewDtoList.stream().findFirst().get().getStyleId();
            MarkerPropViewDto propViewDto = viewDtoList.stream().findFirst().orElse(null);
            if (propViewDto == null) {
                return;
            }
            String styleId = propViewDto.getStyleId();
            ModelColourGroupQueryDto groupQueryDto = ModelColourGroupQueryDto
                    .builder()
                    .eqModelId(styleId)
                    .colourArticleNoList(articleNoList)
                    .build();
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(groupQueryDto);
            Map<String, String> articleNoAndColorMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));


            List<String> idList = viewDtoList.stream().map(MarkerPropViewDto::getId).toList();
            Map<String, List<MarkerPropBedViewDto>> bedMap = new HashMap<>();
            if (CollUtil.isNotEmpty(idList)) {
                List<MarkerPropBed> bedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(idList).build());
                if (CollUtil.isNotEmpty(bedList)) {
                    List<MarkerPropBedNum> bedNumList = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(idList).build());
                    List<MarkerPropBedViewDto> bedViewDtoList = MarkerPropBedMapper.INSTANCE.entityList2ViewDtoList(bedList);
                    List<MarkerPropBedNumViewDto> propBedNumViewDtoList = MarkerPropBedNumMapper.INSTANCE.entityList2ViewDtoList(bedNumList);
                    Map<String, List<MarkerPropBedNumViewDto>> bedNumMap = new HashMap<>();
                    if (CollUtil.isNotEmpty(bedNumList)) {
                        bedNumMap = propBedNumViewDtoList.stream().collect(Collectors.groupingBy(MarkerPropBedNumViewDto::getPropBedId));
                    }
                    for (MarkerPropBedViewDto markerPropBed : bedViewDtoList) {
                        if (CollUtil.isNotEmpty(bedNumMap)) {
                            List<MarkerPropBedNumViewDto> tmpBedNumList = bedNumMap.get(markerPropBed.getId());
                            if (CollUtil.isNotEmpty(tmpBedNumList)) {
                                markerPropBed.setBedNumList(tmpBedNumList);
                            }
                        }
                    }
                    bedMap = bedViewDtoList.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId));
                }
            }

            for (MarkerPropViewDto markerPropViewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(bedMap)) {
                    List<MarkerPropBedViewDto> bedViewDtoList = bedMap.get(markerPropViewDto.getId());
                    if (CollUtil.isNotEmpty(bedViewDtoList)) {
                        markerPropViewDto.setBedList(bedViewDtoList);
                    }
                }

                if (CollUtil.isNotEmpty(articleNoAndColorMap)) {
                    String colourDetails = articleNoAndColorMap.get(markerPropViewDto.getArticleNo());
                    markerPropViewDto.setColourDetails(colourDetails);
                }
            }
        }
    }

    /**
     * 混合动态表
     * 拼装唛架动态表格
     *
     * @param bedList         床位单
     * @param bedNumList      床位编号列表
     * @param timesDetailList 时间列表
     * @param sizeList        尺寸列表
     * @return {@link Object}
     */
    private Object mixDynamicTable(List<MarkerPropBed> bedList, List<MarkerPropBedNum> bedNumList, List<CropPlanTimesDetail> timesDetailList, List<String> sizeList, Boolean initFlag) {
        JSONObject rootObj = JSONUtil.createObj();

        //查询条件赋值
        JSONArray searchConfig = JSONUtil.createArray();
        JSONObject tmpSearch = new JSONObject();
        tmpSearch.set("title", "批次");
        tmpSearch.set("dataIndex", "batchId");
        tmpSearch.set("valueType", "select");
        JSONObject fieldProps = JSONUtil.createObj();
        fieldProps.set("url", "/product/markerPropBatch/querySelect");
        fieldProps.set("paramsKey", "styleId");
        tmpSearch.set("fieldProps", fieldProps);
        searchConfig.add(tmpSearch);
        rootObj.set("searchConfig", searchConfig);
        JSONObject tableConfig = JSONUtil.createObj();

        JSONArray columns = JSONUtil.createArray();
        columns.set(this.mixColumnObj("床次", "bedCode"));
        if (CollUtil.isNotEmpty(sizeList)) {
            for (String size : sizeList) {
                columns.set(this.mixColumnObj(size, size));
            }
        }
        columns.set(this.mixColumnObj("件份", "marker"));
        columns.set(this.mixColumnObj("唛架长/M", "markerLength"));
        columns.set(this.mixColumnObj("唛架层数", "storey"));
        columns.set(this.mixColumnObj("已排层数", "arrangedStorey"));
        columns.set(this.mixColumnObj("剩余层数", "residueStorey"));
        columns.set(this.mixColumnObjHasInput("本次层数", "currentStorey", "number"));
        tableConfig.set("columns", columns);


        //处理列表数据
        //1、对床次进行排序
        JSONArray dataSource = JSONUtil.createArray();
        if (!initFlag) {
            bedList.stream().sorted(Comparator.comparing(MarkerPropBed::getBedCode));
            //床次详情做成键值对
            Map<String, List<MarkerPropBedNum>> bedMap = new HashMap<>();
            if (CollUtil.isNotEmpty(bedNumList)) {
                bedMap = bedNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
            }
            //裁次键值对
            Map<Integer, List<CropPlanTimesDetail>> timesDetailMap = new HashMap<>();
            if (CollUtil.isNotEmpty(timesDetailList)) {
                timesDetailMap = timesDetailList.stream().collect(Collectors.groupingBy(CropPlanTimesDetail::getMarkerBedNum));
            }

            for (MarkerPropBed markerPropBed : bedList) {
                JSONObject tmpObj = JSONUtil.createObj();
                tmpObj.set("bedCode", markerPropBed.getBedCode());
                if (CollUtil.isNotEmpty(bedMap)) {
                    List<MarkerPropBedNum> tmpBedNumList = bedMap.get(markerPropBed.getId());
                    if (CollUtil.isNotEmpty(tmpBedNumList)) {
                        for (MarkerPropBedNum markerPropBedNum : tmpBedNumList) {
                            tmpObj.set(markerPropBedNum.getMeasures(), markerPropBedNum.getSizeMaker());
                        }
                    }
                }
                tmpObj.set("marker", markerPropBed.getMarker());
                tmpObj.set("markerLength", markerPropBed.getMarkerLength());
                tmpObj.set("storey", markerPropBed.getStorey());
                Integer sum = 0;
                if (CollUtil.isNotEmpty(timesDetailMap)) {
                    List<CropPlanTimesDetail> detailList = timesDetailMap.get(markerPropBed.getBedCode());
                    if (CollUtil.isNotEmpty(detailList)) {
                        sum = detailList.stream().mapToInt(i -> i.getCurrentStorey() * i.getImageNum()).sum();
                    }
                }
                tmpObj.set("arrangedStorey", sum);
                tmpObj.set("residueStorey", markerPropBed.getStorey() - sum);
                tmpObj.set("currentStorey", 0);
                dataSource.add(tmpObj);
            }
        }
        tableConfig.set("dataSource", dataSource);
        tableConfig.set("isShowRowSelection", Boolean.TRUE);
        tableConfig.set("isHideOperation", Boolean.TRUE);
        tableConfig.set("rowKey", "bedCode");
        rootObj.set("tableConfig", tableConfig);
        return rootObj;
    }


    private Boolean resolveParam(String param) {
        JSONObject rootObj = JSONUtil.parseObj(param);
        //获取货号
        String articleNo = rootObj.getStr("articleNo");
        //获取批次号
        String batchId = rootObj.getStr("batchId");
        //获取尺码基表中的所有数据当匹配项
        List<DataSizeViewDto> sizeViewList = dataSizeClient.querySizeList(DataSizeQueryDto.builder().build());
        List<String> sizeStrList = new ArrayList<>();
        if (CollUtil.isNotEmpty(sizeViewList)) {
            sizeStrList = sizeViewList.stream().map(DataSizeViewDto::getName).toList();
        }
        //因为唛架主表中的关键数据只有一个部位，更新是基于部位之下做更新的，所以，这里不会对主表进行更新。主表数据直接拿出来即可
        Map<String, List<MarkerProp>> propMap = getPropMap(MarkerPropQueryDto.builder()
                .oldArticleNo(articleNo)
                .batchId(batchId).build());

        //获取当前货号下的唛架详情
        JSONObject tmpRoot = rootObj.getJSONObject("markerTable");
        JSONObject headerRoot = getJsonObject(tmpRoot);
        //获取部件代码
        String partCode = headerRoot.getStr("partCode");


        if (CollUtil.isNotEmpty(propMap)) {
            handleData(propMap, partCode, tmpRoot, sizeStrList);
        }
        return true;
    }

    private void handleData(Map<String, List<MarkerProp>> propMap, String partCode, JSONObject tmpRoot, List<String> sizeStrList) {
        List<MarkerProp> markerPropList = propMap.get(partCode);
        if (markerPropList == null) {
            throw new ServiceException("唛架更新失败");
        }
        markerPropList.forEach(markerProp -> markerProp.setMarkerUpdateStatus(Boolean.TRUE));
        //更新唛架，更新他的状态
        biz.updateBatchById(markerPropList);


        JSONObject rootTable = tmpRoot.getJSONObject("table");

        //获取当前所有尺码
        JSONArray columns = rootTable.getJSONArray("columns");

        List<String> currentSizeStrList = new ArrayList<>();
        //获取当前尺码表头数据
        //获取第一条数据校验判断
        if (markerPropList.get(0).getSeparateStatus() && StrUtil.isNotBlank(markerPropList.get(0).getSuit())) {

            for (MarkerProp prop : markerPropList) {
                for (int j = 0; j < columns.size(); j++) {
                    JSONObject tmpColumnObj = columns.getJSONObject(j);
                    String dataIndex = tmpColumnObj.getStr("dataIndex");
                    if (CollUtil.isNotEmpty(sizeStrList)) {
                        //将套装标识去除掉   T1、T2
                        String replace = dataIndex.replace(prop.getSuit(), "");
                        if (sizeStrList.contains(replace)) {
                            currentSizeStrList.add(replace);
                        }
                    }
                }
            }

            //分版排版设置，这里要去重，不然会重复插入数据
            currentSizeStrList = currentSizeStrList.stream().distinct().toList();
        } else {
            for (int j = 0; j < columns.size(); j++) {
                JSONObject tmpColumnObj = columns.getJSONObject(j);
                String dataIndex = tmpColumnObj.getStr("dataIndex");
                if (CollUtil.isNotEmpty(sizeStrList)) {

                    if (sizeStrList.contains(dataIndex)) {
                        currentSizeStrList.add(dataIndex);
                    }
                }
            }
        }

        //批量先删后查
        bedBiz.remove(new QueryWrapper<MarkerPropBed>().lambda().in(MarkerPropBed::getPropId, markerPropList.stream().map(MarkerProp::getId).toList()));
        bedNumBiz.remove(new QueryWrapper<MarkerPropBedNum>().lambda().in(MarkerPropBedNum::getPropId, markerPropList.stream().map(MarkerProp::getId).toList()));

        //遍历获取当前所有数据
        for (MarkerProp markerProp : markerPropList) {
            JSONArray dataSource = rootTable.getJSONArray("dataSource");
            if (CollUtil.isNotEmpty(dataSource)) {
                handleDataSource(markerProp, dataSource, currentSizeStrList);
            }
        }
    }

    private void handleDataSource(MarkerProp markerProp, JSONArray dataSource, List<String> currentSizeStrList) {
        for (int j = 0; j < dataSource.size(); j++) {
            JSONObject tmpObj = dataSource.getJSONObject(j);
            //插入床次信息
            MarkerPropBedAddDto bedAddDto = new MarkerPropBedAddDto();
            bedAddDto.setStyleId(markerProp.getStyleId());
            bedAddDto.setArticleNo(markerProp.getArticleNo());
            bedAddDto.setOldArticleNo(markerProp.getOldArticleNo());
            bedAddDto.setSuit(markerProp.getSuit());
            bedAddDto.setPropId(markerProp.getId());
            bedAddDto.setPartCode(markerProp.getPartCode());
            bedAddDto.setBedCode(getBedCode(tmpObj.getStr("bedCode")));
            if (tmpObj.getInt("storey") == null || tmpObj.getInt("storey") == 0) {
                throw new ServiceException("床次" + bedAddDto.getBedCode() + "的层数不能为空或者为0");
            }
            bedAddDto.setStorey(tmpObj.getInt("storey"));
            bedAddDto.setMarker(tmpObj.getInt("marker"));
            bedAddDto.setMarkerLength(new BigDecimal(tmpObj.getStr("markerLength")));
            bedAddDto.setClothUsage(new BigDecimal(tmpObj.getStr("clothUsage")));
            String bedId = bedBiz.add(bedAddDto);
            //插入床次数值信息
            List<MarkerPropBedNumAddDto> bedNumList = new ArrayList<>();

            for (String size : currentSizeStrList) {
                String key = size;
                //如果分部件排版，这边需要拼接套装标识
                if (markerProp.getSeparateStatus()) {
                    key = size + (StrUtil.isNotBlank(markerProp.getSuit()) ? markerProp.getSuit() : "");
                }
                if (tmpObj.containsKey(key) && StrUtil.isNotBlank(String.valueOf(tmpObj.get(key))) && isNumber(String.valueOf(tmpObj.get(key)))) {
                    MarkerPropBedNumAddDto bedNumAddDto = new MarkerPropBedNumAddDto();
                    bedNumAddDto.setStyleId(markerProp.getStyleId());
                    bedNumAddDto.setArticleNo(markerProp.getArticleNo());
                    bedNumAddDto.setOldArticleNo(markerProp.getOldArticleNo());
                    bedNumAddDto.setSuit(markerProp.getSuit());
                    bedNumAddDto.setPropId(markerProp.getId());
                    bedNumAddDto.setPropBedId(bedId);
                    bedNumAddDto.setPartCode(markerProp.getPartCode());
                    bedNumAddDto.setBedCode(bedAddDto.getBedCode());
                    bedNumAddDto.setMeasures(size);
                    bedNumAddDto.setSizeMaker(tmpObj.getInt(key));
                    BigDecimal quality = new BigDecimal(String.valueOf(tmpObj.getInt(key))).multiply(new BigDecimal(bedAddDto.getStorey()));
                    bedNumAddDto.setQuality(quality.longValue());
                    bedNumList.add(bedNumAddDto);
                }

            }
            if (CollUtil.isNotEmpty(bedNumList)) {
                bedNumBiz.batchAdd(bedNumList);
            }
        }
    }


    /**
     * 获取床次
     *
     * @param bedCode 常见
     * @return {@link Integer}
     */
    private Integer getBedCode(String bedCode) {
        if (StrUtil.isBlank(bedCode)) {
            return null;
        }
        return Integer.valueOf(bedCode.substring(1, bedCode.length() - 1));
    }


    /**
     * 保存马克配比的所有数据
     *
     * @param propList  道具列表
     * @param batchId   批次id
     * @param articleNo 文章编号
     */
    private void saveMarkerData(List<EasyPoiMarkerProp> propList, String batchId, String productInstructCropId, String articleNo, String styleId, Boolean bedCodeIncrease) {
        if (CollUtil.isNotEmpty(propList)) {


            //先根据部位代码分组
            Map<String, List<EasyPoiMarkerProp>> partCodeMap = propList.stream().collect(Collectors.groupingBy(EasyPoiMarkerProp::getPartCode, LinkedHashMap::new, Collectors.toList()));


            //查询对应货号下面的套装货号出来
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(styleId).oldArticleNo(articleNo).build());

            //解析查询对应的布种，所匹配的套装货号是什么，有的布种只对应其中一个套装
            List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(styleId).build());
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(modelBoms.stream().map(ModelBom::getId).toList()).oldArticleNo(articleNo).build());
            Map<String, List<ModelBomItem>> modelBomItemGroupMap = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));


            Map<String, List<ModelBom>> partCodeAndBom = modelBoms.stream().collect(Collectors.groupingBy(ModelBom::getPartCode));

            HashMap<String, List<ModelColourGroup>> partCodeAndColourListMap = new HashMap<>();
            //遍历，过滤出对应的布种对应具体套装货号
            partCodeAndBom.forEach((partCode, bomList) -> {
                //bom的套装是 一个bom对应T1\T2两个套装的
                List<String> suitList = bomList.stream()
                        .map(modelBom -> modelBomItemGroupMap.get(modelBom.getId()))
                        .filter(Objects::nonNull)
                        .flatMap(Collection::stream)
                        .map(ModelBomItem::getSuit)
                        .filter(StrUtil::isNotBlank)
                        .toList();


                if (CollUtil.isNotEmpty(suitList) && !suitList.isEmpty()) {
                    List<ModelColourGroup> colourGroups = modelColourGroups.stream().filter(modelColourGroup -> suitList.contains(modelColourGroup.getSuit())).toList();
                    partCodeAndColourListMap.put(partCode, colourGroups);
                } else {
                    partCodeAndColourListMap.put(partCode, modelColourGroups);
                }

            });


            //todo 损耗默认先为1.01 ,后面按照产品确认是什么 （马克长 = 唛架长 * 损耗）
            BigDecimal generalLoss = new BigDecimal("1.01");

            //遍历分别插入值
            partCodeMap.forEach((partCode, partCodeList) -> {

                List<ModelColourGroup> modelColourGroupList = partCodeAndColourListMap.get(partCode);
                if (modelColourGroupList == null) {
                    return;
                }



                //按照套装标识拆分货号数据，组装多个套装唛架
                modelColourGroupList.forEach(modelColourGroup -> {
                    MarkerPropAddDto propAddDto = new MarkerPropAddDto();
                    propAddDto.setStyleId(styleId);
                    //唛架批次
                    propAddDto.setBatchId(batchId);
                    //裁剪指令单(有裁剪指令单的时候，就没有批次id)
                    propAddDto.setProductInstructCropId(productInstructCropId);
                    propAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                    propAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
                    propAddDto.setSuit(modelColourGroup.getSuit());
                    propAddDto.setPartCode(partCode);
                    propAddDto.setMarkerUpdateStatus(Boolean.FALSE);
                    if (StrUtil.isNotBlank(productInstructCropId)) {
                        propAddDto.setCropDetailStatus(ProductInstructCropStatus.WAIT_MARKER.getValue());
                    }

                    if (CollUtil.isNotEmpty(partCodeList)) {
                        propAddDto.setPartCodeMemo(partCodeList.get(0).getPartCodeMemo());
                    }

                    String selectPartCode = propAddDto.getPartCode();
                    if (StrUtil.isNotBlank(propAddDto.getPartCodeMemo())) {
                        selectPartCode = selectPartCode + "/" + propAddDto.getPartCodeMemo();
                    }
                    propAddDto.setSelectPartCode(selectPartCode);

                    String propId = getJSONObjectKey(biz.add(propAddDto), "导入数据异常");


                    //如果是裁剪指令单导入的，这里导入可能会调多次，没办法，暂时只能这样处理了
                    AtomicInteger bedCodeAtomic = new AtomicInteger(0);
                    List<Integer> allBedCodeList = new ArrayList<>();
                    if (bedCodeIncrease != null && bedCodeIncrease){
                        //如果
                        MarkerProp markerProp = BeanUtil.copyProperties(propAddDto, MarkerProp.class);
                        allBedCodeList = markerPropBedNumService.getAllBedCode(markerProp);
                        bedCodeAtomic.set(allBedCodeList.size() + 1);
                    }

//                    MarkerProp markerProp = markerPropBiz.queryById(markerPropBed.getPropId());
//                    AtomicLong bedCodeRule = new AtomicLong(0);
//                    if (bedCodeIncrease != null && bedCodeIncrease){
//                        long bedCode = bedBiz.totalCount(MarkerPropBedQueryDto.builder().styleId(propAddDto.getStyleId())
//                                .suit(propAddDto.getSuit())
//                                .partCode(propAddDto.getPartCode())
//                                .selectPartCode(propAddDto.getSelectPartCode())
//                                .build()) + 1;
//                        bedCodeRule.set(bedCode);
//                    }


                    int i = 1;
                    for (EasyPoiMarkerProp easyPoiMarkerProp : partCodeList) {

                        MarkerPropBedAddDto tmpAddDto = new MarkerPropBedAddDto();
                        tmpAddDto.setStyleId(styleId);
                        tmpAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                        tmpAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
                        tmpAddDto.setProductInstructCropId(productInstructCropId);
                        tmpAddDto.setSuit(modelColourGroup.getSuit());
                        tmpAddDto.setPropId(propId);
                        tmpAddDto.setPartCode(easyPoiMarkerProp.getPartCode());
                        tmpAddDto.setSelectPartCode(propAddDto.getSelectPartCode());
                        tmpAddDto.setBedCode(i);
                        tmpAddDto.setStorey(easyPoiMarkerProp.getStorey());
                        tmpAddDto.setMarker(easyPoiMarkerProp.getSizeSum());

                        tmpAddDto.setMarkerLength(easyPoiMarkerProp.getLength());
                        tmpAddDto.setHistoryMarkerLength(easyPoiMarkerProp.getLength());
                        tmpAddDto.setMarkerUpdateStatus(Boolean.FALSE);
                        //用布量
                        BigDecimal clothUsage = easyPoiMarkerProp.getLength().multiply(BigDecimal.valueOf(easyPoiMarkerProp.getStorey()));
                        tmpAddDto.setClothUsage(clothUsage);
                        tmpAddDto.setHistoryClothUsage(clothUsage);

                        //裁剪指令单的床次生成规则是按照所有床次递增增长的(下面导入唛架特殊处理)
                        if (bedCodeIncrease != null && bedCodeIncrease && productInstructCropId != null) {



                            tmpAddDto.setMarkerLength(null);
                            tmpAddDto.setHistoryMarkerLength(null);

                            //获取最大床次
                            handlMarkerGetBedCode(allBedCodeList, bedCodeAtomic, propAddDto, propId);

                            //床次、马克长度
                            tmpAddDto.setBedCode(bedCodeAtomic.getAndIncrement());
                            //马克长 (唛架长 * 1.01)
                            tmpAddDto.setMarkerPropLength(easyPoiMarkerProp.getLength().multiply(generalLoss));
                            //用布量(马克长度 * 层数)
                            BigDecimal cropClothUsage = tmpAddDto.getMarkerPropLength().multiply(BigDecimal.valueOf(easyPoiMarkerProp.getStorey()));
                            tmpAddDto.setClothUsage(cropClothUsage);
                            tmpAddDto.setHistoryClothUsage(cropClothUsage);
                            //实际幅宽
                            //tmpAddDto.setActualWidth();
                        }

                        String bedId = bedBiz.add(tmpAddDto);
                        if (CollUtil.isNotEmpty(easyPoiMarkerProp.getSizeMarkers())) {
                            List<MarkerPropBedNumAddDto> numAddDtoList = new ArrayList<>();
                            for (EasyPoiSizeMarker sizeMarker : easyPoiMarkerProp.getSizeMarkers()) {
                                MarkerPropBedNumAddDto numAddDto = new MarkerPropBedNumAddDto();
                                numAddDto.setStyleId(styleId);
                                numAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                                numAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
                                numAddDto.setProductInstructCropId(productInstructCropId);
                                numAddDto.setSuit(modelColourGroup.getSuit());
                                numAddDto.setPropId(propId);
                                numAddDto.setPropBedId(bedId);
                                numAddDto.setPartCode(easyPoiMarkerProp.getPartCode());
                                numAddDto.setBedCode(tmpAddDto.getBedCode());
                                numAddDto.setMeasures(sizeMarker.getMeasures());
                                numAddDto.setSizeMaker(sizeMarker.getMarkerPropNum());
                                numAddDto.setQuality(new BigDecimal(sizeMarker.getMarkerPropNum()).multiply(new BigDecimal(easyPoiMarkerProp.getStorey())).longValue());
                                numAddDtoList.add(numAddDto);
                            }
                            bedNumBiz.batchAdd(numAddDtoList);
                        }
                        i++;
                    }
                });
            });
        }
    }

    /**
     * 添加并获取最大床次
     * @param allBedCodeList
     * @param bedCodeAtomic
     * @param propAddDto
     * @param propId
     */
    private void handlMarkerGetBedCode(List<Integer> allBedCodeList, AtomicInteger bedCodeAtomic, MarkerPropAddDto propAddDto, String propId) {
        while (allBedCodeList.contains(bedCodeAtomic.get())){
            //如果床次重复,则自增床次
            bedCodeAtomic.getAndIncrement();
            //废弃数据,防止床次手动填写导致床次计算规则出现问题
            bedBiz.add(MarkerPropBedAddDto.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .productInstructCropId(propAddDto.getProductInstructCropId())
                    .delFlag(Boolean.TRUE)
                    .bedCode(0)
                    .propId(propId)
                    .styleId(propAddDto.getStyleId())
                    .partCode(propAddDto.getPartCode())
                    .selectPartCode(propAddDto.getSelectPartCode())
                    .build());
        }
    }


    /**
     * 拆解导入的列表
     *
     * @param propList 道具列表
     */
    private void disassemblyPoiDto(List<EasyPoiMarkerProp> propList) {
        if (CollUtil.isNotEmpty(propList)) {
            for (EasyPoiMarkerProp prop : propList) {

                //通过排版图名称拆分出部件代码，部件代码备注
                if (StrUtil.isNotBlank(prop.getImageName())) {
                    if (prop.getImageName().contains("货")) {
                        //如：562535701货A1-XS-XL
                        String[] split = prop.getImageName().split("货");
                        prop.setModelCode(split[0]);

                        //再继续拆分 A1-XS-XL
                        String splitPartCodeStr = split[1].replaceAll("\\d", "").replace(" ", "");
                        //输出 A-XS-XL
                        String[] partCodeSplit = splitPartCodeStr.split("-");
                        //布种数据
                        String beforePartCode = partCodeSplit[0];
                        prop.setPartCode(beforePartCode);
                        //更新需要的key值
                        prop.setPartCodeKey(beforePartCode);
                        //针对,AB类型的部位代码进行特殊化处理
                        if (StrUtil.isNotBlank(beforePartCode)) {
                            if (beforePartCode.length() > 1) {
                                String partCode = beforePartCode.substring(beforePartCode.indexOf(beforePartCode.charAt(0)), beforePartCode.indexOf(beforePartCode.charAt(1)));
                                String partCodeMemo = beforePartCode.substring(1);

                                prop.setPartCode(partCode);
                                prop.setPartCodeMemo(partCodeMemo);
                            }

                        } else {
                            throw new ServiceException("没有布种");
                        }


                    } else if (prop.getImageName().contains("-")) {
                        //如:452430207-A-主2XL
                        String[] split = prop.getImageName().split("-");
                        prop.setModelCode(split[0]);
                        String beforePartCode = split[1].replaceAll("\\d", "");

                        prop.setPartCode(beforePartCode);

                        //更新需要的key值
                        prop.setPartCodeKey(beforePartCode);
                        //针对,AB类型的部位代码进行特殊化处理
                        if (StrUtil.isNotBlank(beforePartCode)) {
                            if (beforePartCode.length() > 1) {
                                String partCode = beforePartCode.substring(beforePartCode.indexOf(beforePartCode.charAt(0)), beforePartCode.indexOf(beforePartCode.charAt(1)));
                                String partCodeMemo = beforePartCode.substring(1);

                                prop.setPartCode(partCode);
                                prop.setPartCodeMemo(partCodeMemo);
                            }

                        } else {
                            throw new ServiceException("没有布种");
                        }

                    }
                }

                //拆分订单编号，获得货号列表
                splitOrderNo(prop);
            }
        }
    }

    /**
     * 拆分订单编号，获得货号列表
     *
     * @param prop
     */
    private static void splitOrderNo(EasyPoiMarkerProp prop) {
        if (StrUtil.isNotBlank(prop.getArticleNoAbbrJoin())) {
            List<String> articleNoList = new ArrayList<>();
            if (prop.getArticleNoAbbrJoin().contains(",")) {
                String[] articleNoSplit = prop.getArticleNoAbbrJoin().split(",");
                for (String articleNo : articleNoSplit) {
                    articleNoList.add(StrUtil.trim(StrUtil.trim(prop.getModelCode()) + StrUtil.trim(articleNo)));
                }
            } else {
                articleNoList.add(StrUtil.trim(StrUtil.trim(prop.getModelCode()) + StrUtil.trim(prop.getArticleNoAbbrJoin())));
            }
            prop.setArticleNoList(articleNoList);
        }

        //通过已定位尺码数拆分出尺码以及马克配比
        if (StrUtil.isNotBlank(prop.getSizeNumber())) {
            List<EasyPoiSizeMarker> sizeMarkerList = new ArrayList<>();
            if (prop.getSizeNumber().contains(",")) {
                String[] sizeSplit = prop.getSizeNumber().split(",");
                for (String size : sizeSplit) {
                    EasyPoiSizeMarker tmpSizeMarker = new EasyPoiSizeMarker();
                    String[] tmpSplit = size.split("/");
                    tmpSizeMarker.setMeasures(tmpSplit[0]);
                    tmpSizeMarker.setMarkerPropNum(Integer.parseInt(tmpSplit[1]));
                    sizeMarkerList.add(tmpSizeMarker);
                }
            } else {
                EasyPoiSizeMarker tmpSizeMarker = new EasyPoiSizeMarker();
                String[] split = prop.getSizeNumber().split("/");
                tmpSizeMarker.setMeasures(split[0]);
                tmpSizeMarker.setMarkerPropNum(Integer.parseInt(split[1]));
                sizeMarkerList.add(tmpSizeMarker);
            }
            prop.setSizeMarkers(sizeMarkerList);

            //更新需要的key值
            String measuresKey = sizeMarkerList.stream().map(EasyPoiSizeMarker::getMeasures).sorted().collect(Collectors.joining());
            prop.setMeasuresKey(measuresKey);
        }
        if (prop.getLength() != null) {
            prop.setLength(prop.getLength().divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP));
        }
    }


    /**
     * 更新用量 更新唛架 文件解析
     * 更新用量,更新唛架 导入文件存在 A，A1  但是不会导入货号区分标识 只能用ESCM布种进行匹配 这里要保留ESCM布种
     *
     * @param propList
     */
    private void updateDisassemblyPoiDto(List<EasyPoiMarkerProp> propList) {
        if (CollUtil.isEmpty(propList)) {
            return;
        }
        for (EasyPoiMarkerProp prop : propList) {
            //通过排版图名称拆分出部件代码，部件代码备注
            if (StrUtil.isBlank(prop.getImageName())) {
                continue;
            }
            if (prop.getImageName().contains("货")) {
                //如：562535701货A1-XS-XL
                handleData(prop);
            } else if (prop.getImageName().contains("-")) {
                //如:452430207-A-主2XL
                handleData2(prop);
            }
            //拆分订单编号，获得货号列表
            splitOrderNo(prop);
        }
    }

    private static void handleData2(EasyPoiMarkerProp prop) {
        //如:452430207-A-主2XL
        String[] split = prop.getImageName().split("-");
        prop.setModelCode(split[0]);
        String beforePartCode = split[1];
        prop.setPartCode(beforePartCode);
        //更新需要的key值
        prop.setPartCodeKey(beforePartCode);
        //针对,AB类型的部位代码进行特殊化处理  但是要过滤掉 ESCM布种代码 比如A1，C2 这种 这个不属于合裁
        if (StrUtil.isNotBlank(beforePartCode)) {
            if (beforePartCode.length() > 1 && beforePartCode.length() < 3 &&
                    !Character.isDigit(beforePartCode.charAt(beforePartCode.length() - 1))) {
                String partCode = beforePartCode.substring(beforePartCode.indexOf(beforePartCode.charAt(0)), beforePartCode.indexOf(beforePartCode.charAt(1)));
                String partCodeMemo = beforePartCode.substring(1);

                prop.setPartCode(partCode);
                prop.setPartCodeMemo(partCodeMemo);
            }
            // 针对 A1B1,BA1类型合裁的部位代码进行特殊处理
            if (beforePartCode.length() > 2) {
                List<String> partCodeList = splitPartCode(beforePartCode);
                prop.setPartCode(partCodeList.get(0));
                prop.setPartCodeMemo(partCodeList.get(1));
            }
        } else {
            throw new ServiceException("没有布种");
        }
    }

    private static void handleData(EasyPoiMarkerProp prop) {
        //如：562535701货A1-XS-XL
        String[] split = prop.getImageName().split("货");
        prop.setModelCode(split[0]);
        // 输出 A1-XS-XL
        String[] partCodeSplit = split[1].split("-");
        //布种数据
        String beforePartCode = partCodeSplit[0];
        prop.setPartCode(beforePartCode);
        //更新需要的key值
        prop.setPartCodeKey(beforePartCode);
        //针对,AB类型的部位代码进行特殊化处理 20250915更改备注：但是要过滤掉ESCM布种代码比如A1,C2后面是数字的这种 这个不属于合裁
        if (StrUtil.isNotBlank(beforePartCode)) {
            if (beforePartCode.length() > 1 && beforePartCode.length() < 3 && !Character.isDigit(beforePartCode.charAt(beforePartCode.length() - 1))) {
                String partCode = beforePartCode.substring(beforePartCode.indexOf(beforePartCode.charAt(0)), beforePartCode.indexOf(beforePartCode.charAt(1)));
                String partCodeMemo = beforePartCode.substring(1);

                prop.setPartCode(partCode);
                prop.setPartCodeMemo(partCodeMemo);
            }
            // 针对 A1B1类型的部位代码进行特殊处理
            if (beforePartCode.length() > 2) {
                List<String> partCodeList = splitPartCode(beforePartCode);
                prop.setPartCode(partCodeList.get(0));
                prop.setPartCodeMemo(partCodeList.get(1));
            }

        } else {
            throw new ServiceException("没有布种");
        }
    }


    /**
     * 针对ESCM特殊合裁导入的布种 单独处理 A1B1、C2A1、A1B、CB2 这样的字符串拆分成字母+数字的组合
     *
     * @param partCode 输入的字符串
     * @return 拆分后的列表
     */
    public static List<String> splitPartCode(String partCode) {
        // 正则表达式匹配字母+数字或字母的组合
        Pattern pattern = Pattern.compile("([A-Za-z]\\d*|[A-Za-z]+\\d+)");
        Matcher matcher = pattern.matcher(partCode);

        List<String> parts = new ArrayList<>();
        while (matcher.find()) {
            parts.add(matcher.group(1));
        }

        return parts;
    }

    /**
     * 拼装表头对象
     *
     * @param title     标题
     * @param dataIndex 数据索引
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnObj(String title, String dataIndex) {
        return mixColumnObjHasInput(title, dataIndex, null);
    }

    /**
     * 拼装表头对象，存在输入框，并确认输入框类型
     *
     * @param title     标题
     * @param dataIndex 数据索引
     * @param valueType 值类型
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnObjHasInput(String title, String dataIndex, String valueType) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("title", title);
        tmpObj.set("dataIndex", dataIndex);
        if (StrUtil.isNotBlank(valueType)) {
            tmpObj.set("valueType", valueType);
        }
        return tmpObj;
    }

    /**
     * 判断是否为数字
     *
     * @param str str
     * @return boolean
     */
    public static boolean isNumber(String str) {
        return str.matches("-?\\d+(\\.\\d+)?");
    }


    /**
     * 推送消息
     *
     * @param batchId
     * @param styleId
     * @param content
     * @param roleList
     * @param topic
     */
    private void markerImportPush(String batchId, String styleId, String content, List<String> roleList, String topic) {
        //根据唛架批次查询对应的国家订单数量 --> 查询批次关联的国家 与 订单的国家一一对应
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
        List<String> countryIdList = ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqStyleId(styleId).countryIdList(countryIdList).build());
        //订单创建人员
        List<String> creatorList = orders.stream().map(Order::getCreator).distinct().toList();
        //接收消息
        markerPropImportService.pushMessage(content, roleList, topic, creatorList, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
    }


    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }


    /**
     * 更新唛架状态
     *
     * @param markerPropModifyDto 更新dto
     */
    @Override
    public Boolean updateMarkerStatus(MarkerPropModifyDto markerPropModifyDto) {
        // 查询唛架配比主表
        MarkerProp markerProp = biz.queryById(markerPropModifyDto.getId());
        if (Optional.ofNullable(markerProp).isEmpty()) {
            throw new ServiceException("查询不到唛架配比数据");
        }
        return biz.update(MarkerPropModifyDto.builder().id(markerPropModifyDto.getId()).markerUpdateStatus(markerPropModifyDto.getMarkerUpdateStatus()).build());

    }

    /**
     * 已有唛架复制查询 分页
     *
     * @param queryMarkerPropDto 查询标记prop-dto
     * @return {@link PageInfo }<{@link MarkerPropViewDto }>
     * @author lifuhao
     * @date 2025/05/27 14:45:48
     */
    @Override
    public PageInfo<MarkerPropViewDto> queryCopyMarkerPropPage(MarkerPropQueryDto queryMarkerPropDto) {
        if (StrUtil.isNotBlank(queryMarkerPropDto.getModelCode()) || StrUtil.isNotBlank(queryMarkerPropDto.getQuarterDictionaryDetailCode())) {
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder()
                    .modelCode(queryMarkerPropDto.getModelCode())
                    .quarterDictionaryDetailCode(queryMarkerPropDto.getQuarterDictionaryDetailCode()).build());
            if (CollUtil.isNotEmpty(models)) {
                List<String> modelIdList = models.stream().map(Model::getId).toList();
                queryMarkerPropDto.setStyleIdList(modelIdList);
                queryMarkerPropDto.setModelCode(null);
                queryMarkerPropDto.setQuarterDictionaryDetailCode(null);
            }
        }

        queryMarkerPropDto.setSelectColumns(Arrays.asList("style_id", "batch_id", "article_no", "GROUP_CONCAT(DISTINCT id SEPARATOR ',') AS id"));
        queryMarkerPropDto.setGroupByColumns(Arrays.asList("style_id", "batch_id", "article_no"));
        PageInfo<MarkerPropViewDto> markerPropViewDtoPageInfo = biz.queryMarkerPropPage(queryMarkerPropDto);
        if (markerPropViewDtoPageInfo == null) {
            return null;
        }
        List<MarkerPropViewDto> markerPropViewDtoList = markerPropViewDtoPageInfo.getList();
        List<String> styleIdList = markerPropViewDtoList.stream().map(MarkerPropViewDto::getStyleId).distinct().toList();
        List<String> batchIdList = markerPropViewDtoList.stream().map(MarkerPropViewDto::getBatchId).distinct().toList();

        Map<String, Model> modelMap = new HashMap<>();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(styleIdList).build());
        if (CollUtil.isNotEmpty(models)) {
            modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }

        Map<String, List<ModelColourGroup>> modelColourGroupMap = new HashMap<>();
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(styleIdList).build());
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            if (CollUtil.isNotEmpty(modelColourGroups)) {
                modelColourGroupMap = modelColourGroups.stream().collect(Collectors.groupingBy(s -> s.getModelId() + s.getColourArticleNo()));
            }
        }

        Map<String, List<DataMergingRuleCountryViewDto>> ruleCountryMap = new HashMap<>();
        List<DataMergingRuleCountryViewDto> dataMergingRuleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().build());
        if (CollUtil.isNotEmpty(dataMergingRuleCountryViewDtos)) {
            ruleCountryMap = dataMergingRuleCountryViewDtos.stream().collect(Collectors.groupingBy(DataMergingRuleCountryViewDto::getMergingRuleBrandId));
        }

        Map<String, MarkerPropBatch> markerPropBatchMap = new HashMap<>();
        List<MarkerPropBatch> markerPropBatches = markerPropBatchBiz.queryList(MarkerPropBatchQueryDto.builder().idList(batchIdList).build());
        if (CollUtil.isNotEmpty(markerPropBatches)) {
            markerPropBatchMap = markerPropBatches.stream().collect(Collectors.toMap(MarkerPropBatch::getId, Function.identity()));
        }

        // 处理显示数据
        for (MarkerPropViewDto markerPropViewDto : markerPropViewDtoList) {

            if (modelMap.containsKey(markerPropViewDto.getStyleId())) {
                Model model = modelMap.get(markerPropViewDto.getStyleId());
                markerPropViewDto.setStyleClassifyName(model.getStyleClassifyName());
                markerPropViewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                markerPropViewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                markerPropViewDto.setModelCode(model.getModelCode());
            }
            String key = markerPropViewDto.getStyleId() + markerPropViewDto.getArticleNo();
            if (modelColourGroupMap.containsKey(key)) {
                markerPropViewDto.setColourDetails(modelColourGroupMap.get(key).get(0).getColourDetails());
            }

            if (markerPropBatchMap.containsKey(markerPropViewDto.getBatchId())) {
                MarkerPropBatch markerPropBatch = markerPropBatchMap.get(markerPropViewDto.getBatchId());
                markerPropViewDto.setBatchName(markerPropBatch.getBatchName());
                if (ruleCountryMap.containsKey(markerPropBatch.getMergingRuleBrandId())) {
                    markerPropViewDto.setCountryName(ruleCountryMap.get(markerPropBatch.getMergingRuleBrandId()).get(0).getCountryName());
                }
            }

        }
        return markerPropViewDtoPageInfo;
    }

    /**
     * 复制唛架提交
     *
     * @param queryMarkerPropDto 查询标记prop-dto
     * @return boolean
     * @author lifuhao
     * @date 2025/05/27 14:56:10
     */
    @Override
    public boolean copyMarkerPropSubmit(MarkerPropQueryDto queryMarkerPropDto) {

        // 源款唛架配比主表
        List<MarkerProp> markerProps = new ArrayList<>();

        // 校验参数
        verifyParameters(queryMarkerPropDto, markerProps);

        // 开始复制
        List<MarkerPropAddDto> addMarkePropList = new ArrayList<>();
        List<MarkerPropBedAddDto> addMarkePropBedList = new ArrayList<>();
        List<MarkerPropBedNumAddDto> addMarkePropBedNumList = new ArrayList<>();
        copyMarkerPropDto(queryMarkerPropDto, markerProps, addMarkePropList, addMarkePropBedList, addMarkePropBedNumList);

        if (CollUtil.isNotEmpty(addMarkePropList)) {
            biz.batchAdd(addMarkePropList);
        }
        if (CollUtil.isNotEmpty(addMarkePropBedList)) {
            bedBiz.batchAdd(addMarkePropBedList);
        }
        if (CollUtil.isNotEmpty(addMarkePropBedNumList)) {
            bedNumBiz.batchAdd(addMarkePropBedNumList);
        }
        return Boolean.TRUE;
    }


    /**
     * 确认唛架（布种）
     *
     * @param modifyDto 裁剪指令单参数
     * @return
     */
    @Override
    public Boolean confirmMarkerPartCode(MarkerPropModifyDto modifyDto) {
        //校验参数
        if (StrUtil.isBlank(modifyDto.getId())) {
            throw new ServiceException("唛架主键不能为空:id");
        }
        //查询历史校验
        MarkerProp markerProp = biz.queryById(modifyDto.getId());
        if (markerProp == null) {
            throw new ServiceException("传的主键查询不到该唛架数据");
        }
        if (!ProductInstructCropStatus.WAIT_MARKER.getValue().equals(markerProp.getCropDetailStatus())) {
            throw new ServiceException("当前状态不是待裁剪不可下发裁剪");
        }
        boolean updateFlg = biz.updateById(MarkerProp.builder().id(modifyDto.getId()).cropDetailStatus(ProductInstructCropStatus.WAIT_PUSH.getValue()).build());

        //更新裁剪指令单为待下发
        updateInstructCropWaitPush(markerProp.getProductInstructCropId());

        return updateFlg;
    }


    /**
     * 确认唛架（布号）
     *
     * @param modifyDto 裁剪指令单参数
     * @return
     */
    @Override
    public Boolean confirmMarkerArticleNo(MarkerPropModifyDto modifyDto) {
        //校验参数
        if (StrUtil.isBlank(modifyDto.getArticleNo()) || StrUtil.isBlank(modifyDto.getProductInstructCropId())) {
            throw new ServiceException("货号货裁剪指令单主键不能为空:productInstructCropId,articleNo");
        }

        //查询该货号指令单下的全部唛架
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().cropDetailStatus(ProductInstructCropStatus.WAIT_MARKER.getValue()).productInstructCropId(modifyDto.getProductInstructCropId()).articleNo(modifyDto.getArticleNo()).build());
        if (markerProps == null || markerProps.isEmpty()) {
            throw new ServiceException("唛架为空查询不到需要下发的数据,不需要确认唛架");
        }

        //查询有床次的数据
        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerProps.stream().map(MarkerProp::getId).toList()).build());
        if (CollUtil.isEmpty(markerPropBeds)) {
            throw new ServiceException("没有床次数据,不需要确认唛架");
        }
        //修改需确认唛架的状态
        List<String> propIdList = markerPropBeds.stream().map(m -> m.getPropId()).distinct().toList();
        List<MarkerProp> updateMarkerPropList = propIdList.stream().map(m -> MarkerProp.builder().id(m).cropDetailStatus(ProductInstructCropStatus.WAIT_PUSH.getValue()).build()).toList();
        boolean updateBatchByIdFlg = biz.updateBatchById(updateMarkerPropList);
        //修改指令单状态
        updateInstructCropWaitPush(modifyDto.getProductInstructCropId());

        return updateBatchByIdFlg;
    }


    /**
     * 更新裁剪指令单为待下发
     *
     * @param productInstructCropId
     */
    private void updateInstructCropWaitPush(String productInstructCropId) {
        //不是待唛架的数据(不需要过滤   为空就不正常)
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().productInstructCropId(productInstructCropId).build());
        long notWaitMarkerCount = markerProps.stream().filter(f -> !ProductInstructCropStatus.WAIT_MARKER.getValue().equals(f.getCropDetailStatus())).count();
        long count = markerProps.size();
        if (notWaitMarkerCount == count) {
            //更改主裁剪指令单数据
            instructCropBiz.updateById(InstructCrop.builder().id(productInstructCropId).cropStatus(ProductInstructCropStatus.WAIT_PUSH.getValue()).build());
        }
    }


    /**
     * 推送任务（布种）
     *
     * @param modifyDto 裁剪指令单参数
     * @return
     */
    @Override
    public Boolean pushTaskMarkerPartCode(MarkerPropModifyDto modifyDto) {

        //校验参数
        String markerId = modifyDto.getId();
        if (StrUtil.isBlank(markerId) || CollUtil.isEmpty(modifyDto.getBedIdList())) {
            throw new ServiceException("唛架主键,床次主键不能为空:id、bedIdList");
        }

        //查询唛架主数据
        MarkerProp markerProp = biz.queryById(markerId);
        if (markerProp == null) {
            throw new ServiceException("传的主键查询不到该唛架数据");
        }
//        if (!ProductInstructCropStatus.WAIT_PUSH.getValue().equals(markerProp.getCropDetailStatus())) {
//            throw new ServiceException("当前状态不是待下发不可下发裁剪任务");
//        }
        if (ProductInstructCropStatus.WAIT_MARKER.getValue().equals(markerProp.getCropDetailStatus())) {
            throw new ServiceException("当前状态是待唛架不可下发裁剪任务");
        }

        //查询裁剪指令单数据
        InstructCrop instructCrop = instructCropBiz.queryById(markerProp.getProductInstructCropId());

        //查询该布种下是否有数据
        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().cropPushStatus(Boolean.FALSE).idList(modifyDto.getBedIdList()).build());
        if (CollUtil.isEmpty(markerPropBeds) || markerPropBeds.size() != modifyDto.getBedIdList().size()) {
            throw new ServiceException("查询不到床次或当前勾选有已下发裁剪床次");
        }

        //过滤需要下发的布种唛架
        List<String> partCodeList = List.of(markerProp.getPartCode());
        //需要下发的布种
        Map<String, String> partCodeAndUnitMap = new HashMap<>(1);
        partCodeAndUnitMap.put(markerProp.getPartCode(), markerProp.getUnit());

        //校验推送下发唛架布种的单位是否存在
        checkPushMarkerUnit(markerProp.getArticleNo(), partCodeList, instructCrop, partCodeAndUnitMap);


        //校验床次层数为空不能下发
        boolean anyMatch = markerPropBeds.stream().anyMatch(f -> f.getStorey() == null || f.getStorey() == 0);
        if (anyMatch) {
            throw new ServiceException("下发的床次层数包含0");
        }

        List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propBedIdList(modifyDto.getBedIdList()).build());
        if (CollUtil.isEmpty(markerPropBedNums)) {
            throw new ServiceException("查询不到唛架不可下发任务");
        }
        Map<String, List<MarkerPropBed>> bedGroup = markerPropBeds.stream().collect(Collectors.groupingBy(MarkerPropBed::getPropId));
        Map<String, List<MarkerPropBedNum>> bedNumGroup = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));

        //查询货号颜色，比对赋值
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(instructCrop.getModelId()).build());
        Map<String, String> colourAndDetailsMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));



        //推送实例类
        List<InstructFormMarkerPropAddDto> markerPropAddDtos = new ArrayList<>();
        List<InstructFormBedAddDto> bedAddDtos = new ArrayList<>();
        List<InstructFormBedNumAddDto> bedNumAddDtoList = new ArrayList<>();


        //合裁需要特殊处理
        //查询 bom对应的物料信息比对
//        HashMap<String, String> materialColorMap = new HashMap<>();
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(markerProp.getStyleId(), List.of(markerProp.getPartCode()));
        HashMap<String, HashMap<String, String>> colorMapHashMap = modelBomService.getMapHashMap(ModelBomQueryDto.builder()
                .modelId(markerProp.getStyleId())
                .articleNoList(Arrays.stream(markerProp.getArticleNo().split("/")).toList())
//                .articleNoList(List.of(markerProp.getOldArticleNo()))
                .modelBomInstructCondition(modelIdPartCodeGroup).build());
        //合裁货号特殊逻辑
        String articleNoOne = markerProp.getArticleNo().split("/")[0];
        //物料对应的货号布种数据
        HashMap<String, String> materialColorMap = colorMapHashMap.getOrDefault(instructCrop.getModelId() + "-" + markerProp.getPartCode() + "-" + articleNoOne, new HashMap<String, String>());
        List<String> itemColorList = new ArrayList<>();
        Arrays.stream(markerProp.getArticleNo().split("/")).forEach(articleNo -> {
            HashMap<String, String> colorMap = colorMapHashMap.getOrDefault(instructCrop.getModelId() + "-" + markerProp.getPartCode() + "-" + articleNo, new HashMap<String, String>());
            String itemColour = colorMap.get("itemColour");
            itemColorList.add(itemColour);
        });
        String itemColour = itemColorList.stream().distinct().collect(Collectors.joining("/"));
        materialColorMap.put("itemColour", itemColour);

        //批量处理新增裁剪任务单
        Boolean handleBoolean = batchHandleInstructFormMarkerProp(instructCrop, markerProp, markerPropAddDtos, bedGroup, bedAddDtos, bedNumGroup, bedNumAddDtoList, colourAndDetailsMap, materialColorMap);
        if (!handleBoolean) {
            throw new ServiceException("推送裁剪任务失败");
        }

        //批量新增裁剪任务单
        InstructFormMarkerPropAddDto formMarkerPropAddDto = InstructFormMarkerPropAddDto.builder()
                .markerPropAddDtoList(markerPropAddDtos)
                .bedAddDtoList(bedAddDtos)
                .bedNumAddDtoList(bedNumAddDtoList)
                .build();
        Boolean batchAddFlg = instructFormMarkerPropClient.batchAddByModel(formMarkerPropAddDto);

        //修改唛架下发状态
//        boolean updateFlg = biz.updateById(MarkerProp.builder().id(modifyDto.getId()).cropDetailStatus(ProductInstructCropStatus.COMPLETE_PUSH.getValue()).build());

        List<MarkerPropBed> markerPropBedList = modifyDto.getBedIdList().stream().map(bedId -> MarkerPropBed.builder().id(bedId).cropPushStatus(Boolean.TRUE).build()).toList();
        boolean updateBedFlg = bedBiz.updateBatchById(markerPropBedList);


        List<MarkerPropBed> allPropBedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().propId(markerId).build());
        long cropPushCount = allPropBedList.stream().filter(f -> f.getCropPushStatus().equals(Boolean.TRUE)).count();
        if (cropPushCount == allPropBedList.size()){
            biz.updateById(MarkerProp.builder().id(markerId).cropDetailStatus(ProductInstructCropStatus.COMPLETE_PUSH.getValue()).build());
        }else {
            biz.updateById(MarkerProp.builder().id(markerId).cropDetailStatus(ProductInstructCropStatus.PART_PUSH.getValue()).build());
        }


        //修改裁剪指令单为全部下发
        updateInstructCropCompletePush(instructCrop.getId());

        return updateBedFlg;
    }

    /**
     * 校验推送下发唛架布种的单位是否存在
     * @param articleNo
     * @param partCodeList
     * @param instructCrop
     * @param partCodeAndUnitMap
     */
    private void checkPushMarkerUnit(String articleNo, List<String> partCodeList, InstructCrop instructCrop, Map<String, String> partCodeAndUnitMap) {
        ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder()
                .articleNo(articleNo)
                .partCodeList(partCodeList)
                .modelId(instructCrop.getModelId())
                .productInstructCropId(instructCrop.getId())
                .build();
        List<ModelBomViewDto> bomViewDtoList = modelBomService.queryBomPartCodeList(bomQueryDto);
        List<String> filterNotUnitPartCode = bomViewDtoList.stream()
                .map(m -> m.setUnit(StrUtil.isBlank(m.getUnit()) ? partCodeAndUnitMap.get(m.getPartCode()) : m.getUnit()))
                .filter(m -> StrUtil.isBlank(m.getUnit()))
                .map(ModelBomViewDto::getPartCode)
                .toList();
        if (CollUtil.isNotEmpty(filterNotUnitPartCode)){
            throw new ServiceException("下发布种中,有不存在单位:"+filterNotUnitPartCode);
        }
    }

    /**
     * 推送任务（布号）
     *
     * @param modifyDto 裁剪指令单参数
     * @return
     */
    @Override
    public Boolean pushTaskMarkerArticleNo(MarkerPropModifyDto modifyDto) {

        //校验参数
        if (StrUtil.isBlank(modifyDto.getArticleNo())
                || StrUtil.isBlank(modifyDto.getProductInstructCropId())) {
            throw new ServiceException("货号货裁剪指令单主键不能为空:productInstructCropId,articleNo");
        }

        //查询裁剪指令单表
        InstructCrop instructCrop = instructCropBiz.queryById(modifyDto.getProductInstructCropId());
        if (instructCrop == null) {
            throw new ServiceException("指令单主键查询裁剪指令单失效:productInstructCropId");
        }
        //查询唛架主表(按照裁剪指令单id+货号查询)--> 仅查询待下发的数据
        List<MarkerProp> markerProps = biz.queryList(MarkerPropQueryDto.builder().neCropDetailStatus(ProductInstructCropStatus.WAIT_MARKER.getValue()).productInstructCropId(modifyDto.getProductInstructCropId()).articleNo(modifyDto.getArticleNo()).build());
        //查询床次
        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().articleNo(modifyDto.getArticleNo()).cropPushStatus(Boolean.FALSE).productInstructCropId(modifyDto.getProductInstructCropId()).build());
        if (CollUtil.isEmpty(markerPropBeds)) {
            throw new ServiceException("查询不到该货号下待下发的床次");
        }

        //校验床次层数为空不能下发
        boolean anyMatch = markerPropBeds.stream().anyMatch(f -> f.getStorey() == null || f.getStorey() == 0);
        if (anyMatch) {
            throw new ServiceException("下发的床次层数包含0");
        }

        //查询床次明细
        List<String> bedIdList = markerPropBeds.stream().map(MarkerPropBed::getId).toList();
        List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propBedIdList(bedIdList).build());
        if (CollUtil.isEmpty(markerProps)
                || CollUtil.isEmpty(markerPropBeds)
                || CollUtil.isEmpty(markerPropBedNums)) {
            throw new ServiceException("查询不到待下发的唛架,床次,床次明细数据");
        }

        //过滤需要下发的布种唛架
        List<String> propIdList = markerPropBeds.stream().map(MarkerPropBed::getPropId).distinct().toList();
        //需要下发的布种
        List<String> partCodeList = markerProps.stream().filter(f -> propIdList.contains(f.getId())).map(MarkerProp::getPartCode).toList();
        Map<String, String> partCodeAndUnitMap = markerProps.stream().collect(Collectors.toMap(MarkerProp::getPartCode, m -> StringUtils.defaultString(m.getUnit()), (k1, k2) -> k1));

        //校验推送下发唛架布种的单位是否存在
        checkPushMarkerUnit(modifyDto.getArticleNo(), partCodeList, instructCrop, partCodeAndUnitMap);


        //分组处理
        Map<String, List<MarkerPropBed>> bedGroup = markerPropBeds.stream().collect(Collectors.groupingBy(MarkerPropBed::getPropId));
        Map<String, List<MarkerPropBedNum>> bedNumGroup = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));

        //查询货号颜色，比对赋值
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(instructCrop.getModelId()).build());
        Map<String, String> colourAndDetailsMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));


        //查询 bom对应的物料信息比对
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        modelIdPartCodeGroup.put(instructCrop.getModelId(), markerProps.stream().map(MarkerProp::getPartCode).distinct().toList());
        HashMap<String, HashMap<String, String>> colorMapHashMap = modelBomService.getMapHashMap(ModelBomQueryDto.builder()
                .modelId(instructCrop.getModelId())
                .articleNoList(Arrays.stream(modifyDto.getArticleNo().split("/")).toList())
                .modelBomInstructCondition(modelIdPartCodeGroup).build());

        //遍历处理裁剪任务数据
        //推送实例类
        List<InstructFormMarkerPropAddDto> markerPropAddDtos = new ArrayList<>();
        List<InstructFormBedAddDto> bedAddDtos = new ArrayList<>();
        List<InstructFormBedNumAddDto> bedNumAddDtoList = new ArrayList<>();
        markerProps.forEach(markerProp -> {


            //合裁货号特殊逻辑
            String articleNoOne = markerProp.getArticleNo().split("/")[0];
            //物料对应的货号布种数据
            HashMap<String, String> materialColorMap = colorMapHashMap.getOrDefault(instructCrop.getModelId() + "-" + markerProp.getPartCode() + "-" + articleNoOne, new HashMap<String, String>());
            List<String> itemColorList = new ArrayList<>();
            Arrays.stream(markerProp.getArticleNo().split("/")).forEach(articleNo -> {
                HashMap<String, String> colorMap = colorMapHashMap.getOrDefault(instructCrop.getModelId() + "-" + markerProp.getPartCode() + "-" + articleNo, new HashMap<String, String>());
                String itemColour = colorMap.get("itemColour");
                itemColorList.add(itemColour);
            });
            String itemColour = itemColorList.stream().distinct().collect(Collectors.joining("/"));
            materialColorMap.put("itemColour", itemColour);

            //批量处理新增裁剪任务单
            Boolean handleBoolean = batchHandleInstructFormMarkerProp(instructCrop, markerProp, markerPropAddDtos, bedGroup, bedAddDtos, bedNumGroup, bedNumAddDtoList, colourAndDetailsMap, materialColorMap);
        });
        //批量新增裁剪任务单
        InstructFormMarkerPropAddDto formMarkerPropAddDto = InstructFormMarkerPropAddDto.builder()
                .markerPropAddDtoList(markerPropAddDtos)
                .bedAddDtoList(bedAddDtos)
                .bedNumAddDtoList(bedNumAddDtoList)
                .build();
        Boolean batchAddFlg = instructFormMarkerPropClient.batchAddByModel(formMarkerPropAddDto);
        //修改唛架状态
        List<MarkerProp> updateMarkerStatus = markerProps.stream()
                .map(markerProp -> MarkerProp.builder().id(markerProp.getId()).cropDetailStatus(ProductInstructCropStatus.COMPLETE_PUSH.getValue()).build())
                .toList();
        boolean updateBatchByIdFlg = biz.updateBatchById(updateMarkerStatus);

        //修改床次任务下发
//        List<MarkerPropBed> markerPropBedList = modifyDto.getBedIdList().stream().map(bedId -> MarkerPropBed.builder().id(bedId).cropPushStatus(Boolean.TRUE).build()).toList();
        List<MarkerPropBed> markerPropBedList = bedIdList.stream().map(bedId -> MarkerPropBed.builder().id(bedId).cropPushStatus(Boolean.TRUE).build()).toList();

        boolean updateBedFlg = bedBiz.updateBatchById(markerPropBedList);
        //修改裁剪指令单为全部下发
        updateInstructCropCompletePush(instructCrop.getId());

        return updateBedFlg;
    }

    /**
     * 修改唛架损耗
     * @param propModifyDto
     * @return
     */
    @Override
    public Boolean updateCropLoss(MarkerPropModifyDto propModifyDto) {

        MarkerProp markerProp = biz.getById(propModifyDto.getId());

        BigDecimal oldCropLoss = markerProp.getCropLoss() == null ? BigDecimal.ZERO : markerProp.getCropLoss();
        BigDecimal newCropLoss = propModifyDto.getCropLoss() == null ? BigDecimal.ZERO : propModifyDto.getCropLoss();
        if (oldCropLoss.compareTo(newCropLoss) == 0){
            return biz.updateById(markerProp);
        }

        //修改损耗之后，重新计算床次用布量
        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().cropPushStatus(Boolean.FALSE).propId(markerProp.getId()).build());
        if (CollUtil.isNotEmpty(markerPropBeds)){

            //查询单位\查询克重
            List<ModelBomViewDto> modelBomPartCodeList = modelBomService.queryBomPartCodeList(ModelBomQueryDto.builder().articleNo(markerProp.getArticleNo()).modelId(markerProp.getStyleId()).build());
            Map<String, ModelBomViewDto> bomMap = modelBomPartCodeList.stream().collect(Collectors.toMap(ModelBomViewDto::getPartCode, Function.identity(), (k1, k2) -> k2));


            ModelBomViewDto modelBomViewDto = bomMap.get(markerProp.getPartCode());
            //单位
            String unit = modelBomViewDto.getUnit();
            if (StrUtil.isNotBlank(markerProp.getUnit())){
                unit = markerProp.getUnit();
            }
            //克重
            String weight = modelBomViewDto.getWeight();

            String finalUnit = unit;
            markerPropBeds.forEach(markerPropBed -> {
                //用布量计算
                BigDecimal clothUsage = getClothUsageBigDecimal(markerPropBed, finalUnit, weight,propModifyDto.getCropLoss());
                bedBiz.updateById(MarkerPropBed.builder().id(markerPropBed.getId()).clothUsage(clothUsage).build());
            });
        }


        return biz.update(propModifyDto);
    }


    private void copyMarkerPropDto(MarkerPropQueryDto queryMarkerPropDto, List<MarkerProp> markerProps, List<MarkerPropAddDto> addMarkePropList, List<MarkerPropBedAddDto> addMarkePropBedList, List<MarkerPropBedNumAddDto> addMarkePropBedNumList) {
        List<String> markerIdList = Arrays.asList(queryMarkerPropDto.getId().split(","));
        Map<String, List<MarkerPropBed>> markerPropBedMap = new HashMap<>();
        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerIdList).build());
        if (CollUtil.isNotEmpty(markerPropBeds)) {
            markerPropBedMap = markerPropBeds.stream().collect(Collectors.groupingBy(MarkerPropBed::getPropId));
        }
        Map<String, List<MarkerPropBedNum>> markerPropBedNumMap = new HashMap<>();
        List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerIdList).build());
        if (CollUtil.isNotEmpty(markerPropBedNums)) {
            markerPropBedNumMap = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
        }
        // 源款唛架配比主表
        for (MarkerProp markerProp : markerProps) {
            MarkerPropAddDto markerPropCopy = getMarkerPropAddDto(queryMarkerPropDto, markerProp);
            addMarkePropList.add(markerPropCopy);

            // 源款唛架配比床次表
            if (markerPropBedMap.containsKey(markerProp.getId())) {
                List<MarkerPropBed> markerPropBedList = markerPropBedMap.get(markerProp.getId());
                for (MarkerPropBed markerPropBed : markerPropBedList) {
                    MarkerPropBedAddDto markerPropBedCopy = new MarkerPropBedAddDto();
                    BeanUtils.copyProperties(markerPropBed, markerPropBedCopy);
                    markerPropBedCopy.setStyleId(markerPropCopy.getStyleId());
                    markerPropBedCopy.setArticleNo(markerPropCopy.getArticleNo());
                    markerPropBedCopy.setOldArticleNo(markerPropCopy.getOldArticleNo());
                    markerPropBedCopy.setPropId(markerPropCopy.getId());
                    markerPropBedCopy.setCreator(null);
                    markerPropBedCopy.setCreateName(null);
                    markerPropBedCopy.setUpdater(null);
                    markerPropBedCopy.setUpdateName(null);
                    markerPropBedCopy.setUpdateTime(null);
                    markerPropBedCopy.setId(IdUtil.getSnowflakeNextIdStr());
                    addMarkePropBedList.add(markerPropBedCopy);

                    // 源款唛架配比床次尺码表
                    if (markerPropBedNumMap.containsKey(markerPropBed.getId())) {
                        List<MarkerPropBedNum> markerPropBedNumList = markerPropBedNumMap.get(markerPropBed.getId());
                        for (MarkerPropBedNum markerPropBedNum : markerPropBedNumList) {
                            MarkerPropBedNumAddDto markerPropBedNumCopy = new MarkerPropBedNumAddDto();
                            BeanUtils.copyProperties(markerPropBedNum, markerPropBedNumCopy);
                            markerPropBedNumCopy.setStyleId(markerPropBedCopy.getStyleId());
                            markerPropBedNumCopy.setArticleNo(markerPropBedCopy.getArticleNo());
                            markerPropBedNumCopy.setOldArticleNo(markerPropBedCopy.getOldArticleNo());
                            markerPropBedNumCopy.setPropId(markerPropBedCopy.getPropId());
                            markerPropBedNumCopy.setPropBedId(markerPropBedCopy.getId());
                            markerPropBedNumCopy.setCreator(null);
                            markerPropBedNumCopy.setCreateName(null);
                            markerPropBedNumCopy.setUpdater(null);
                            markerPropBedNumCopy.setUpdateName(null);
                            markerPropBedNumCopy.setUpdateTime(null);
                            addMarkePropBedNumList.add(markerPropBedNumCopy);
                        }
                    }
                }
            }
        }
    }

    private static MarkerPropAddDto getMarkerPropAddDto(MarkerPropQueryDto queryMarkerPropDto, MarkerProp markerProp) {
        MarkerPropAddDto markerPropCopy = new MarkerPropAddDto();
        markerPropCopy.setStyleId(queryMarkerPropDto.getTargetStyleId());
        markerPropCopy.setArticleNo(queryMarkerPropDto.getTargetArticleNo());
        markerPropCopy.setOldArticleNo(queryMarkerPropDto.getTargetArticleNo());
        markerPropCopy.setBatchId(queryMarkerPropDto.getTargetBatchId());
        markerPropCopy.setSuit(markerProp.getSuit());
        markerPropCopy.setPartCode(markerProp.getPartCode());
        markerPropCopy.setPartCodeMemo(markerProp.getPartCodeMemo());
        markerPropCopy.setMakeCodeStatus(markerProp.getMakeCodeStatus());
        markerPropCopy.setMarkerUpdateStatus(markerProp.getMarkerUpdateStatus());
        markerPropCopy.setSeparateStatus(markerProp.getSeparateStatus());
        markerPropCopy.setId(IdUtil.getSnowflakeNextIdStr());
        return markerPropCopy;
    }

    /**
     * 验证参数
     *
     * @param queryMarkerPropDto 查询标记prop-dto
     * @author lifuhao
     * @date 2025/05/28 14:28:16
     */
    private void verifyParameters(MarkerPropQueryDto queryMarkerPropDto, List<MarkerProp> markerProps) {
        //校验查询唛架条件
        checkQueryDto(queryMarkerPropDto);


        // 当前款式和目标款一致 表示是当前款式唛架复制  当前款号下不同国家不同批次
        if (queryMarkerPropDto.getStyleId().equals(queryMarkerPropDto.getTargetStyleId())) {
            // 校验不能是同一个国家的批次
//            List<String> ruleBrandIdList = markerPropBatches.stream().map(MarkerPropBatch::getMergingRuleBrandId).distinct().toList();
//            if (ruleBrandIdList.size() == 1 || queryMarkerPropDto.getBatchId().equals(queryMarkerPropDto.getTargetBatchId())){
            if (queryMarkerPropDto.getBatchId().equals(queryMarkerPropDto.getTargetBatchId())) {
                throw new CheckedException("相同款复制 必须是不同批次的");
            }
        }

        Map<String, List<ModelBom>> modelBomMap = new HashMap<>();
        // 源款和目标款id
        List<String> modelIdList = Arrays.asList(queryMarkerPropDto.getStyleId(), queryMarkerPropDto.getTargetStyleId());
        // 查询bom数据
        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelBoms)) {
            modelBomMap = modelBoms.stream().collect(Collectors.groupingBy(ModelBom::getModelId));
        }
        // 查询款式尺码数据
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, List<ModelSize>> modelSizeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelSizes)) {
            modelSizeMap = modelSizes.stream().collect(Collectors.groupingBy(ModelSize::getModelId));
        }
        // 源款的尺码
        List<String> sourceSizeNamelist = modelSizeMap.get(queryMarkerPropDto.getStyleId()).stream().map(ModelSize::getDataSizeName).distinct().toList();
        // 目标款的尺码
        List<String> targetSizeNamelist = modelSizeMap.get(queryMarkerPropDto.getTargetStyleId()).stream().map(ModelSize::getDataSizeName).distinct().toList();
        if (sourceSizeNamelist.size() != targetSizeNamelist.size()) {
            throw new CheckedException("源款唛架配比床次尺码与目标款不匹配，禁止复制");
        }

        // 源款数据查询
        List<String> markerIdList = Arrays.asList(queryMarkerPropDto.getId().split(","));
        List<MarkerProp> markerPropsList = biz.queryList(MarkerPropQueryDto.builder().idList(markerIdList).build());
        if (CollUtil.isEmpty(markerPropsList)) {
            throw new CheckedException("源唛架配比数据查询为空");
        }
        markerProps.addAll(markerPropsList);

        // 源款的布种
        List<String> sourcePartCodeList = markerProps.stream().filter(s -> StrUtil.isNotBlank(s.getPartCode())).map(MarkerProp::getPartCode).distinct().toList();
        // 目标款的布种
        List<String> partCodeList;
        if (modelBomMap.containsKey(queryMarkerPropDto.getTargetStyleId())) {
            partCodeList = modelBomMap.get(queryMarkerPropDto.getTargetStyleId()).stream().filter(s -> StrUtil.isNotBlank(s.getPartCode())).map(ModelBom::getPartCode).distinct().toList();
        } else {
            partCodeList = new ArrayList<>();
        }
        List<String> codeList = sourcePartCodeList.stream().filter(s -> !partCodeList.contains(s)).toList();
        if (CollUtil.isNotEmpty(codeList)) {
            throw new CheckedException("源款唛架布种与目标款不匹配，禁止复制");
        }
    }

    private static void checkQueryDto(MarkerPropQueryDto queryMarkerPropDto) {
        if (StrUtil.isBlank(queryMarkerPropDto.getTargetArticleNo()) || StrUtil.isBlank(queryMarkerPropDto.getTargetBatchId())
                || StrUtil.isBlank(queryMarkerPropDto.getTargetStyleId())) {
            throw new CheckedException("目标款式、货号、批次不能为空");
        }
        if (CollUtil.isEmpty(queryMarkerPropDto.getMarkerPropCopyList())) {
            throw new CheckedException("唛架配比复制提交列表为空");
        }
        // 转换
        MarkerPropAddDto markerPropAddDto = queryMarkerPropDto.getMarkerPropCopyList().get(0);
        queryMarkerPropDto.setId(markerPropAddDto.getId());
        queryMarkerPropDto.setStyleId(markerPropAddDto.getStyleId());
        queryMarkerPropDto.setBatchId(markerPropAddDto.getBatchId());

        if (StrUtil.isBlank(queryMarkerPropDto.getId()) || StrUtil.isBlank(queryMarkerPropDto.getBatchId()) || StrUtil.isBlank(queryMarkerPropDto.getStyleId())) {
            throw new CheckedException("源款式、货号、批次不能为空");
        }
    }


    /**
     * 修改裁剪指令单为全部下发
     *
     * @param productInstructCropId
     */
    private void updateInstructCropCompletePush(String productInstructCropId) {
        //只过滤全部完成的数据(不需要过滤   为空就不正常)
        List<MarkerPropBed> markerPropBeds = bedBiz.queryList(MarkerPropBedQueryDto.builder().productInstructCropId(productInstructCropId).build());
        long completePushCount = markerPropBeds.stream().filter(MarkerPropBed::getCropPushStatus).count();
        long count = markerPropBeds.size();
        if (completePushCount == count) {
            //更改主裁剪指令单数据
            instructCropBiz.updateById(InstructCrop.builder().id(productInstructCropId).cropStatus(ProductInstructCropStatus.COMPLETE_PUSH.getValue()).build());
        }
    }


    /**
     * 批量处理裁床数据
     *
     * @param instructCrop      裁床数据
     * @param markerProp        唛架数据
     * @param markerPropAddDtos MARKS_PROP_ADD_DTO
     * @param bedGroup          bedGroup
     * @param bedAddDtos        bedAddDtos
     * @param bedNumGroup       bedNumGroup
     * @param bedNumAddDtoList  bedNumAddDtoList
     * @author lifuhao
     * @date 2025/05/28 14:28:16
     */
    private Boolean batchHandleInstructFormMarkerProp(InstructCrop instructCrop,
                                                      MarkerProp markerProp,
                                                      List<InstructFormMarkerPropAddDto> markerPropAddDtos,
                                                      Map<String, List<MarkerPropBed>> bedGroup,
                                                      List<InstructFormBedAddDto> bedAddDtos,
                                                      Map<String, List<MarkerPropBedNum>> bedNumGroup,
                                                      List<InstructFormBedNumAddDto> bedNumAddDtoList,
                                                      Map<String, String> colourAndDetailsMap,
                                                      HashMap<String, String> materialColorMap) {
        //裁剪任务床次表新增
        Boolean returnBoolean = true;
        if (!bedGroup.containsKey(markerProp.getId())) {
            return false;
//            throw new ServiceException("货号:" + markerProp.getArticleNo() + ",布种:" + markerProp.getPartCode() + "没有床次数据");
        }
        //裁剪任务主表
        InstructFormMarkerPropAddDto formMarkerPropAddDto = InstructFormMarkerPropAddDto
                .builder()
                .id(IdUtil.getSnowflakeNextIdStr())
                .modelId(instructCrop.getModelId())
                .modelCode(instructCrop.getModelCode())
                .brandId(instructCrop.getBrandId())
                .brandName(instructCrop.getBrandName())
                .quarterDictionaryDetailCode(instructCrop.getQuarterDictionaryDetailCode())
                .quarterDictionaryDetailName(instructCrop.getQuarterDictionaryDetailName())
                .stageDictionaryDetailCode(instructCrop.getStageDictionaryDetailCode())
                .stageDictionaryDetailName(instructCrop.getStageDictionaryDetailName())
                .styleClassifyId(instructCrop.getStyleClassifyId())
                .styleClassifyName(instructCrop.getStyleClassifyName())
                .productionOrderId(instructCrop.getProductionOrderId())
                .productionOrderCode(instructCrop.getProductionNumber())
                .productInstructCropId(instructCrop.getId())
                .productInstructCropCode(instructCrop.getInstructCropCode())
                .instructCropType(instructCrop.getInstructCropType())
                .productMarkerPropId(markerProp.getId())
                //下面两个字段需要在裁剪任务插入是处理
//                .cropMarkerPropTaskCode()// 25062200001
//                .flowingId(instructCrop.getFlowingId())
                .articleNo(markerProp.getArticleNo())
                .colourDetails(Arrays.stream(markerProp.getArticleNo().split("/")).toList().stream().map(m -> colourAndDetailsMap.getOrDefault(m, "")).collect(Collectors.joining("/")))
                .partCode(markerProp.getPartCode())
                .partCodeMemo(markerProp.getPartCodeMemo())
                .selectPartCode(markerProp.getSelectPartCode())
                .materialCode(materialColorMap.get("materialCode"))
                .materialName(materialColorMap.get("materialName"))
                .itemColour(materialColorMap.get("itemColour"))
                .countryId(instructCrop.getCountryId())
                .countryCode(instructCrop.getCountryCode())
                .countryName(instructCrop.getCountryName())
                .orderBatch(instructCrop.getOrderBatch())
                .orderBatchName(instructCrop.getOrderBatchName())
                .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                .cropStatus(CropStatus.WAITCROP.getValue().byteValue())
                .ticketPrintStatus(TicketPrintStatus.UNPRINTED.getValue())
                .suitModelCode(instructCrop.getSuitModelCode())
                .suit(instructCrop.getSuit())
                .isClassMete(Boolean.FALSE)
                .build();
        markerPropAddDtos.add(formMarkerPropAddDto);


        List<MarkerPropBed> bedList = bedGroup.get(markerProp.getId());
        bedList.forEach(bed -> {

            InstructFormBedAddDto bedAddDto = InstructFormBedAddDto
                    .builder()
                    .cropInstructFormMarkerPropId(formMarkerPropAddDto.getId())
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .modelId(instructCrop.getModelId())
                    .modelCode(instructCrop.getModelCode())
                    .productInstructCropId(instructCrop.getId())
                    .productInstructCropCode(instructCrop.getInstructCropCode())
                    .productMarkerPropId(markerProp.getId())
                    .productMarkerPropBedId(bed.getId())
                    .articleNo(markerProp.getArticleNo())
                    .partCode(markerProp.getPartCode())
                    .partCodeMemo(markerProp.getPartCodeMemo())
                    .selectPartCode(markerProp.getPartCode())
                    .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                    .cropStatus(CropStatus.WAITCROP.getValue().byteValue())
                    .ticketPrintStatus(TicketPrintStatus.UNPRINTED.getValue())
                    .markerBedNum(bed.getBedCode())
                    .plannedStorey(bed.getStorey())
                    .nextIdStartStatus(Boolean.FALSE)
                    .suitModelCode(instructCrop.getSuitModelCode())
                    .suit(instructCrop.getSuit())
                    .build();
            bedAddDtos.add(bedAddDto);

            //裁剪任务床次明细表新增
            //床次明细不需要判空,有布种不一定有床次，有床次一点有明细
            List<MarkerPropBedNum> propBedNums = bedNumGroup.get(bed.getId());
            propBedNums.forEach(bedNum -> {
                InstructFormBedNumAddDto bedNumAddDto = InstructFormBedNumAddDto
                        .builder()
                        .cropInstructFormMarkerPropId(formMarkerPropAddDto.getId())
                        .cropInstructFormBedId(bedAddDto.getId())
                        .modelId(instructCrop.getModelId())
                        .modelCode(instructCrop.getModelCode())
                        .productInstructCropId(instructCrop.getId())
                        .productInstructCropCode(instructCrop.getInstructCropCode())
                        .productMarkerPropId(markerProp.getId())
                        .markerBedNum(bed.getBedCode())
                        .articleNo(markerProp.getArticleNo())
                        .partCode(markerProp.getPartCode())
                        .measures(bedNum.getMeasures())
                        .sizeMarker(bedNum.getSizeMaker())
                        .build();
                bedNumAddDtoList.add(bedNumAddDto);
            });
        });
        return returnBoolean;
    }

}
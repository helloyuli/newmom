package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.pinyin.PinyinUtil;
import com.alibaba.nacos.common.utils.UuidUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.add.DataSyncEScmMaterialDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmAccessoriesDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmFabricDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryMaterialDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPushMaterialDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPushMaterialParam;
import com.cnatii.mom.data.biz.*;
import com.cnatii.mom.data.entity.*;
import com.cnatii.mom.data.mapper.MaterialMapper;
import com.cnatii.mom.data.service.MaterialService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 物料档案 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class MaterialServiceImpl implements MaterialService {

    private static final Logger log = LoggerFactory.getLogger(MaterialServiceImpl.class);
    @Resource
    private MaterialBiz materialBiz;
    @Resource
    private MaterialClassifyBiz materialClassifyBiz;
    @Resource
    private ThirdEScmClient thirdEScmClient;
    @Resource
    private UnitBiz unitBiz;
    @Resource
    private CommonLogic commonLogic;
    @Resource
    private BrandBiz brandBiz;
    @Resource
    private DataDictionaryDetailBiz dataDictionaryDetailBiz;

    @Resource
    private ThirdSapClient thirdSapClient;

    /**
     * 添加或更新
     *
     * @param list 列表
     */
    @Override
    public void addOrUpdate(List<DataMaterialAddDto> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        List<MaterialClassify> classifyList = materialClassifyBiz.queryList(DataMaterialClassifyQueryDto.builder().build());
        List<Unit> unitList = unitBiz.queryList(DataUnitQueryDto.builder().disableStatus(Boolean.TRUE).build());

        List<Material> addList = new ArrayList<>();
        List<Material> updateList = new ArrayList<>();
        for (DataMaterialAddDto data : list) {
            initWidth(data);
            Material oldData = materialBiz.getOne(new LambdaQueryWrapper<Material>()
                    .eq(Material::getTenantId, data.getTenantId())
                    .eq(Material::getCode, data.getCode())
                    .eq(Material::getColor, data.getColor()));
            saveMaterial(data, oldData, addList, classifyList, unitList, updateList);
        }

        if (!addList.isEmpty()) {
            VOUtil.fillCreateList(addList);
            materialBiz.saveBatch(addList);
        }

        if (!updateList.isEmpty()) {
            VOUtil.fillUpdateList(addList);
            materialBiz.updateBatchById(updateList);
        }
        return;
    }

    /**
     * 节省材料
     *
     * @param data         数据
     * @param oldData      旧数据
     * @param addList      添加列表
     * @param classifyList 分类列表
     * @param unitList     单位列表
     * @param updateList   更新列表
     */
    private void saveMaterial(DataMaterialAddDto data, Material oldData, List<Material> addList, List<MaterialClassify> classifyList, List<Unit> unitList, List<Material> updateList) {
        if (oldData == null) {
            addList.add(getInsertInfo(data, classifyList, unitList));
        } else {
            initModifyInfo(data, oldData);
            updateList.add(oldData);
        }
    }

    /**
     * init修改信息
     *
     * @param data    数据
     * @param oldData 旧数据
     */
    private void initModifyInfo(DataMaterialAddDto data, Material oldData) {
        oldData.setName(data.getName());
        oldData.setEscmCode(data.getEscmCode());//escm编码
        oldData.setSapCode(data.getSapCode());
        oldData.setMaterialGroupNo(data.getMaterialGroupNo());//物料组
        oldData.setMaterialGroupNm(data.getMaterialGroupNm());//物料组
    }

    /**
     * 获取插入信息
     *
     * @param data         数据
     * @param classifyList 分类列表
     * @param unitList     单位列表
     * @return {@link Material }
     */
    private Material getInsertInfo(DataMaterialAddDto data, List<MaterialClassify> classifyList, List<Unit> unitList) {
        MaterialClassify materialClassify = classifyList.stream().filter(s -> s.getCode().equals(data.getMaterialCategoryCode()))
                .findFirst().orElse(null);
        MaterialClassify bigCategory = classifyList.stream().filter(s -> s.getCode().equals(data.getBigCategoryCode()))
                .findFirst().orElse(null);
        MaterialClassify midCategory = classifyList.stream().filter(i -> i.getCode().equals(data.getMidCategoryCode())).findFirst().orElse(null);
        MaterialClassify smallCategory = classifyList.stream().filter(i -> i.getCode().equals(data.getSmallCategoryCode())).findFirst().orElse(null);
        if (materialClassify == null) {
            throw new ServiceException("找不到物料分类，代号：" + data.getMaterialCategoryCode());
        }
        Unit unit = null;
        if (!CommonStringUtils.isEmpty(data.getUnit())) {
            unit = unitList.stream().filter(s -> s.getCode().equals(data.getUnit())).findFirst().orElse(null);
        }
        //单位转换
        //同步款式，如果没有物料会新增插入处理，所以物料是中文不确定性，需要在备注里面查看是否维护过
        if (unit == null) {
            unit = unitList.stream().filter(s -> StrUtil.isNotBlank(s.getMemo()) && s.getMemo().contains(data.getEscmBomUnitName())).findFirst().orElse(null);
        }
        Material add = Material.builder()
                .code(data.getCode())//编号
                .escmCode(data.getEscmCode())//escm编码
                //sap物料编码
                .sapCode(data.getSapCode())
                .name(data.getName())//名称
                .materialGroupNo(data.getMaterialGroupNo())//物料组
                .materialGroupNm(data.getMaterialGroupNm())//物料组
                .unit(unit != null ? unit.getCode() : data.getUnit())//单位
                .unitName(unit != null ? unit.getName() : null)//单位名称
                .color(data.getColor())//颜色
                .positionCode(data.getPositionCode())//部位
                .materialCategoryId(materialClassify.getId()) // 面辅料分类ID
                .materialCategoryName(materialClassify.getName()) // 面辅料分类名称
                .materialCategoryCode(materialClassify.getCode()) // 面辅料分类code
                .bigCategory(data.getBigCategory())//大类ID
                .bigCategoryCode(data.getBigCategoryName()) // 大类code
                .bigCategoryName(data.getBigCategoryName())//大类名称
                .midCategory(data.getMidCategory())//中类
                .midCategoryCode(data.getMidCategoryCode())//中类code
                .midCategoryName(data.getMidCategoryName())//中类名称
                .smallCategory(data.getSmallCategory())//小类
                .smallCategoryCode(data.getSmallCategoryCode())// 小类code
                .smallCategoryName(data.getSmallCategoryName())//小类名称
                .commodityCode(data.getCommodityCode())//商品编码
                .season(data.getSeason())//季节
                .component(data.getComponent())//成分
                .weight(data.getWeight())//克重
                .width(data.getWidth())//门幅
                .functionDescribe(data.getFunctionDescribe())//功能性描述
                .arrangeDescribe(data.getArrangeDescribe())//后整理描述
                .yarnCount(data.getYarnCount())//纱织
                .density(data.getDensity())//密度
                .zipperClose(data.getZipperClose())//拉链开闭尾
                .zipperModel(data.getZipperModel())//拉链型号
                .accessoriesMaterial(data.getAccessoriesMaterial())//辅料材质
                .specsType(data.getSpecsType())//规格型号
                .source(data.getSource())
                .delFlag(false)
                .build();
        add.setTenantId(data.getTenantId());
        if (bigCategory != null) {
            //大类ID
            add.setBigCategory(bigCategory.getId());
            // 大类code
            add.setBigCategoryCode(bigCategory.getCode());
            //大类名称
            add.setBigCategoryName(bigCategory.getName());
        }
        if (midCategory != null) {
            //中类
            add.setMidCategory(midCategory.getId());
            //中类code
            add.setMidCategoryCode(midCategory.getCode());
            //中类名称
            add.setMidCategoryName(midCategory.getName());
        }
        if (smallCategory != null) {
            //小类
            add.setSmallCategory(smallCategory.getId());
            // 小类code
            add.setSmallCategoryCode(smallCategory.getCode());
            //小类名称
            add.setSmallCategoryName(smallCategory.getName());
        }

        return add;
    }

    /**
     * 初始宽度
     *
     * @param data 数据
     */
    private void initWidth(DataMaterialAddDto data) {
        if (CommonStringUtils.isEmpty(data.getWidth())) {
            data.setWidth("0");
        }
    }

    /**
     * 同步escm
     *
     * @param param param
     * @return {@link Boolean }
     */
    @Override
    public Boolean syncEscm(DataSyncEScmMaterialDto param) {
        ThirdEScmQueryMaterialDto queryMaterialDto = ThirdEScmQueryMaterialDto.builder()
                .Season(param.getSeason())
                .brand(param.getBrand())
                .Stage(param.getStage())
                .build();
        List<Material> addList = new ArrayList<>();
        List<Material> updateList = new ArrayList<>();

        MaterialClassify fabricMaterialClassify = materialClassifyBiz.getOne(new LambdaQueryWrapper<MaterialClassify>()
                .eq(MaterialClassify::getCode, ""));
        if (fabricMaterialClassify == null) {
            throw new ServiceException("找不到物料分类，代号：");
        }
        LocalDateTime now = LocalDateTime.now();
        List<ThirdEScmFabricDto> fabricList = thirdEScmClient.getFabricInfo(queryMaterialDto);
        for (ThirdEScmFabricDto data : fabricList) {
            Material oldData = materialBiz.getOne(new LambdaQueryWrapper<Material>()
                    .eq(Material::getCode, data.getFabricNo())
                    .eq(Material::getColor, data.getFabricName()));
            if (oldData == null) {
                Material add = Material.builder()
                        .code(data.getFabricNo())//编号
                        .name(data.getFabricName())//名称
                        .materialGroupNo("ESCM")//物料组
                        .materialGroupNm("ESCM")//物料组
                        .unit(data.getPriceUnit())//单位
                        .color(data.getPreColorName())//颜色
                        .positionCode(data.getPartName())//部位
                        .bigCategory(fabricMaterialClassify.getId())//分类ID
                        .brand(queryMaterialDto.getBrand())//品牌
                        .season(queryMaterialDto.getSeason())//季度
                        .component(data.getYarnProportion())//成分
                        .weight(data.getWeight())//克重
                        .width(data.getWidth())//幅宽
                        .yarnCount(data.getYarnPeriod())//纱织
                        .density(data.getDensity())//密度
                        .functionDescribe("")//功能性描述
                        .arrangeDescribe("")//整理描述
                        .bomSite("")//部位配置范围
                        .zipperClose("")//拉链开闭尾
                        .zipperModel("")//拉链型号
                        .accessoriesMaterial("")//辅料材质
                        .specsType("")//规格型号
                        .source(Source.ESCM.getCode())
                        .delFlag(false)
                        .build();
                addList.add(add);
            } else {
                oldData.setName(data.getFabricName());
                oldData.setUpdateTime(now);
                updateList.add(oldData);
            }
        }

        MaterialClassify materialClassify = materialClassifyBiz.getOne(new LambdaQueryWrapper<MaterialClassify>()
                .eq(MaterialClassify::getCode, ""));
        if (materialClassify == null) {
            throw new ServiceException("找不到物料分类，代号：");
        }
        List<ThirdEScmAccessoriesDto> accessoriesList = thirdEScmClient.getAccessoriesInfo(queryMaterialDto);
        for (ThirdEScmAccessoriesDto data : accessoriesList) {
            Material oldData = materialBiz.getOne(new LambdaQueryWrapper<Material>()
                    .eq(Material::getCode, data.getAccNo())
                    .eq(Material::getColor, data.getAccName()));
            if (oldData == null) {
                Material add = Material.builder()
                        .code(data.getAccNo())//编号
                        .name(data.getAccName())//名称
                        .materialGroupNo("ESCM")//物料组
                        .materialGroupNm("ESCM")//物料组
                        .color(data.getPreColor())//颜色
                        .bigCategory(materialClassify.getId())//分类ID
                        .brand(queryMaterialDto.getBrand())//品牌
                        .season(queryMaterialDto.getSeason())//季度
                        .component("")//成分
                        .weight("")//克重
                        .width("")//幅宽
                        .yarnCount("")//纱织
                        .density("")//密度
                        .unit("")//单位
                        .positionCode("")//部位
                        .functionDescribe("")//功能性描述
                        .arrangeDescribe("")//整理描述
                        .bomSite("")//部位配置范围
                        .zipperClose("")//拉链开闭尾
                        .zipperModel("")//拉链型号
                        .accessoriesMaterial("")//辅料材质
                        .specsType("")//规格型号
                        .source(Source.ESCM.getCode())
                        .delFlag(false)
                        .build();
                addList.add(add);
            } else {
                oldData.setName(data.getAccName());
                oldData.setUpdateTime(now);
                updateList.add(oldData);
            }
        }


        if (!addList.isEmpty()) {
            VOUtil.fillCreateList(addList);
            materialBiz.saveBatch(addList);
        }

        if (!updateList.isEmpty()) {
            VOUtil.fillUpdateList(addList);
            materialBiz.updateBatchById(updateList);
        }
        return true;
    }

    /**
     * 新增物料
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean create(DataMaterialAddDto addDto) {
        //初始化新增对象
        initAddVo(addDto);
        //获取物料编号
        addDto.setCode(getMaterialNumber(addDto.getBigCategoryName()));
        return materialBiz.add(addDto);
    }

    /**
     * 修改物料档案
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateMaterial(DataMaterialModifyDto modifyDto) {
        //初始化修改对象
        initModifyVo(modifyDto);
        return materialBiz.update(modifyDto);
    }

    /**
     * 根据主键查询物料档案    实现方法
     *
     * @param id id
     * @return {@link DataMaterialViewDto}
     */
    @Override
    public DataMaterialViewDto queryById(String id) {

        Material material = materialBiz.queryById(id);
        if (material == null) {
            return null;
        }
        DataMaterialViewDto dataMaterialViewDto = MaterialMapper.INSTANCE.entity2ViewDto(material);
        initVoResult(dataMaterialViewDto);
        return dataMaterialViewDto;
    }

    /**
     * 查询物料档案列表   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataMaterialViewDto}>
     */
    @Override
    public List<DataMaterialViewDto> queryList(DataMaterialQueryDto queryDto) {
        initQuery(queryDto);
        List<Material> materials = materialBiz.queryList(queryDto);
        if (CollUtil.isEmpty(materials)) {
            return null;
        }
        List<DataMaterialViewDto> dataMaterialViewDtoList = MaterialMapper.INSTANCE.entityList2ViewDtoList(materials);
        initListResult(dataMaterialViewDtoList);
        return dataMaterialViewDtoList;
    }

    /**
     * 分页查询物料档案列表  实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataMaterialViewDto}>
     */
    @Override
    public PageInfo<DataMaterialViewDto> queryPage(DataMaterialQueryDto queryDto) {
        initQuery(queryDto);
        PageInfo<DataMaterialViewDto> pageInfo = materialBiz.queryMaterialPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 物料档案修改
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(DataMaterialModifyDto modifyDto) {

        initUpdatVo(modifyDto);
        return materialBiz.update(modifyDto);
    }

    /**
     * 将材料同步到sap
     *
     * @param queryDto 查询dto
     * @return {@link String }
     */
    @Override
    public RestResult<String> syncMaterialToSap(DataMaterialQueryDto queryDto) {
        List<Material> materialList = materialBiz.queryList(DataMaterialQueryDto.builder().idList(queryDto.getIdList()).build());
        Map<String, String> brandCodeMap = new HashMap<>();
        List<Brand> brands = brandBiz.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isNotEmpty(brands)) {
            brandCodeMap = brands.stream().collect(Collectors.toMap(Brand::getId, Brand::getBrandCode));
        }
        List<ThirdSapPushMaterialParam> paramList = new ArrayList<>();
        for (Material material : materialList) {
            ThirdSapPushMaterialParam param = new ThirdSapPushMaterialParam();
            crop(material, param, brandCodeMap);
            noNullStringAttr(param);
            paramList.add(param);
        }

        List<ThirdSapPushMaterialDto> thirdSapPushMaterialDtos = thirdSapClient.pushMaterial(paramList);

        // 回传失败的条目
        List<ThirdSapPushMaterialDto> failList = new ArrayList<>();
//        String messageList = null;
        if (CollUtil.isNotEmpty(thirdSapPushMaterialDtos)) {
            failList = thirdSapPushMaterialDtos.stream().filter(s -> "S03".equals(s.getType())).toList();
//            List<String> strings = thirdSapPushMaterialDtos.stream().filter(s -> StrUtil.isNotBlank(s.getMessage())).map(ThirdSapPushMaterialDto::getMessage).distinct().toList();
//            if (CollUtil.isNotEmpty(strings)){
//                messageList = "失败原因:"+StrUtil.join(",", strings);
//            }
        }
        int successCount = paramList.size() - failList.size();
        return RestResult.error("回传成功" + successCount + "条");
    }

    private static void crop(Material material, ThirdSapPushMaterialParam param, Map<String, String> brandCodeMap) {
        param.setUuid(UuidUtils.generateUuid());
        param.setFshMgAt1("");
        param.setMatnr(StringUtils.defaultString(material.getCode()));
        param.setMaktx(StringUtils.defaultString(material.getName()));
        param.setMeins(StringUtils.defaultString(material.getUnit()));
        param.setMsehl(StringUtils.defaultString(material.getUnitName()));
        param.setMtart(StringUtils.defaultString(material.getBigCategoryCode()));
        param.setMtbez(StringUtils.defaultString(material.getBigCategoryName()));
        param.setMatkl(StringUtils.defaultString(material.getMidCategoryCode()));
        param.setWgbez(StringUtils.defaultString(material.getMidCategoryName()));
        param.setZid(StringUtils.defaultString(material.getPositionCode()));
        if (brandCodeMap.containsKey(material.getBrand())) {
            param.setBrandId(StringUtils.defaultString(brandCodeMap.get(material.getBrand())));
        } else {
            param.setBrandId("");
        }
        param.setFshMgAt3(StringUtils.defaultString(material.getSeason()));
        param.setZcolor(StringUtils.defaultString(material.getColor()));
        param.setZcl2(StringUtils.defaultString(material.getSmallCategory()));
        param.setZcl2tx(StringUtils.defaultString(material.getSmallCategoryName()));
        param.setZgntx(StringUtils.defaultString(material.getFunctionDescribe()));
        param.setZhztx("");
        param.setZzip("1");
        param.setZsize("1");
        param.setZpsize("");
        param.setZkz(StringUtils.defaultString(material.getWeight()));
        param.setZcf(StringUtils.defaultString(material.getComponent()));
        param.setZfk(StringUtils.defaultString(material.getWidth()));
        param.setZplp1("");
        param.setZbasic(StringUtils.defaultString(material.getCode()));
    }

    /**
     * 把对象中的 String 类型的null字段，转换为空字符串
     *
     * @param <T> 待转化对象类型
     * @param cls 待转化对象
     * @return 转化好的对象
     */
    public static <T> T noNullStringAttr(T cls) {
        Field[] fields = cls.getClass().getDeclaredFields();
        if (fields == null || fields.length == 0) {
            return cls;
        }
        for (Field field : fields) {
            if (String.class == field.getType()) {
                field.setAccessible(true);
                try {
                    Object value = field.get(cls);
                    if (value == null) {
                        field.set(cls, "");
                    }
                } catch (IllegalArgumentException | IllegalAccessException e) {
                    log.error("noNullStringAttr error: {}", e.getMessage());
                }
            }
        }
        return cls;
    }


    /**
     * 初始化查询
     *
     * @param queryDto 查询dto
     */
    private void initQuery(DataMaterialQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getCategoryList())) {
            for (int i = 0; i < queryDto.getCategoryList().size(); i++) {
                if (i == 0) {
                    queryDto.setEqBigCategory(queryDto.getCategoryList().get(i));
                } else if (i == 1) {
                    queryDto.setMidCategory(queryDto.getCategoryList().get(i));
                } else if (i == 2) {
                    queryDto.setSmallCategory(queryDto.getCategoryList().get(i));
                }
            }
        }
    }


    /**
     * 初始化对象查询结果
     */
    private void initVoResult(DataMaterialViewDto dataMaterialViewDto) {
        dataMaterialViewDto.setSourceName(Source.getNameByCode(dataMaterialViewDto.getSource()));
    }

    /**
     * 初始化列表查询结果
     *
     * @param dataMaterialViewDtoList 数据材质视图dto列表
     */
    private void initListResult(List<DataMaterialViewDto> dataMaterialViewDtoList) {
        if (CollUtil.isNotEmpty(dataMaterialViewDtoList)) {
            for (DataMaterialViewDto viewDto : dataMaterialViewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
                    viewDto.setNeedOperation(Boolean.TRUE);
                } else {
                    viewDto.setNeedOperation(Boolean.FALSE);
                }
            }
        }
    }

    /**
     * 初始化新增数据
     *
     * @param addDto 添加dto
     */
    private void initAddVo(DataMaterialAddDto addDto) {
        //计量单位名称
        addDto.setUnitName(getUnitCodeName(addDto.getUnit()));

        List<String> classifyIdList = getClassifyParamList(addDto.getBigCategory(), addDto.getMidCategory(), addDto.getSmallCategory());
        if (CollUtil.isNotEmpty(classifyIdList)) {
            Map<String, MaterialClassify> classifyMap = commonLogic.getClassifyMap(classifyIdList);

            // 面辅料分类
            if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(addDto.getMaterialCategoryId())) {
                addDto.setBigCategoryName(useCodeGetName(classifyMap, addDto.getMaterialCategoryId()));
                addDto.setBigCategoryCode(useCodeGetCode(classifyMap, addDto.getMaterialCategoryId()));
            }

            //大类名称
            if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(addDto.getBigCategory())) {
                addDto.setBigCategoryName(useCodeGetName(classifyMap, addDto.getBigCategory()));
                addDto.setBigCategoryCode(useCodeGetCode(classifyMap, addDto.getBigCategory()));
            }
            //中类名称
            if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(addDto.getMidCategory())) {
                addDto.setMidCategoryName(useCodeGetName(classifyMap, addDto.getMidCategory()));
                addDto.setMidCategoryCode(useCodeGetCode(classifyMap, addDto.getMidCategory()));
            }
            //小类名称
            if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(addDto.getSmallCategory())) {
                addDto.setSmallCategoryName(useCodeGetName(classifyMap, addDto.getSmallCategory()));
                addDto.setSmallCategoryCode(useCodeGetCode(classifyMap, addDto.getSmallCategory()));
            }
        }
        //品牌名称
        addDto.setBrandName(getBrandName(addDto.getBrand()));

        Map<String, List<DictionaryDetail>> dictMap = getDictMap(CollUtil.toList(SelectDataSource.BOM_PART_CODE.getCode(), SelectDataSource.QUARTER.getCode()));
        if (CollUtil.isNotEmpty(dictMap)) {
            //季节名称
            addDto.setSeasonName(getNameByDictCode(dictMap.get(SelectDataSource.QUARTER.getCode()), addDto.getSeason()));
            //部位
            addDto.setPositionName(getNameByDictCode(dictMap.get(SelectDataSource.BOM_PART_CODE.getCode()), addDto.getPositionCode()));
        }

    }

    /**
     * 初始化编辑数据
     *
     * @param updateDto 修改dto
     */
    private void initUpdatVo(DataMaterialModifyDto updateDto) {
        //计量单位名称
        updateDto.setUnitName(getUnitCodeName(updateDto.getUnit()));

        List<String> classifyIdList = getClassifyParamList(updateDto.getBigCategory(), updateDto.getMidCategory(), updateDto.getSmallCategory());
        if (CollUtil.isNotEmpty(classifyIdList)) {
            Map<String, MaterialClassify> classifyMap = commonLogic.getClassifyMap(classifyIdList);
            //大类名称
            if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(updateDto.getBigCategory())) {
                updateDto.setBigCategoryName(useCodeGetName(classifyMap, updateDto.getBigCategory()));
                updateDto.setBigCategoryCode(useCodeGetCode(classifyMap, updateDto.getBigCategory()));
            }
            //中类名称
            if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(updateDto.getMidCategory())) {
                updateDto.setMidCategoryName(useCodeGetName(classifyMap, updateDto.getMidCategory()));
                updateDto.setMidCategoryCode(useCodeGetCode(classifyMap, updateDto.getMidCategory()));
            }
            //小类名称
            if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(updateDto.getSmallCategory())) {
                updateDto.setSmallCategoryName(useCodeGetName(classifyMap, updateDto.getSmallCategory()));
                updateDto.setSmallCategoryCode(useCodeGetCode(classifyMap, updateDto.getSmallCategory()));
            }
        }
        //品牌名称
        updateDto.setBrandName(getBrandName(updateDto.getBrand()));

        Map<String, List<DictionaryDetail>> dictMap = getDictMap(CollUtil.toList(SelectDataSource.BOM_PART_CODE.getCode(), SelectDataSource.QUARTER.getCode()));
        if (CollUtil.isNotEmpty(dictMap)) {
            //季节名称
            updateDto.setSeasonName(getNameByDictCode(dictMap.get(SelectDataSource.QUARTER.getCode()), updateDto.getSeason()));
            //部位
            updateDto.setPositionName(getNameByDictCode(dictMap.get(SelectDataSource.BOM_PART_CODE.getCode()), updateDto.getPositionCode()));
        }

    }

    /**
     * 初始化修改对象
     *
     * @param modifyDto 修改dto
     */
    private void initModifyVo(DataMaterialModifyDto modifyDto) {
        Material beforeMaterial = materialBiz.queryById(modifyDto.getId());
        //计量单位名称
        initModifyUnitName(modifyDto, beforeMaterial);
        if (!StrUtil.equals(beforeMaterial.getBigCategory(), modifyDto.getBigCategory()) ||
                !StrUtil.equals(beforeMaterial.getMidCategory(), modifyDto.getMidCategory()) ||
                !StrUtil.equals(beforeMaterial.getSmallCategory(), modifyDto.getSmallCategory())) {
            List<String> classifyIdList = getClassifyParamList(modifyDto.getBigCategory(), modifyDto.getMidCategory(), modifyDto.getSmallCategory());
            Map<String, MaterialClassify> classifyMap = commonLogic.getClassifyMap(classifyIdList);
            initCategoryInfo(modifyDto, classifyMap, beforeMaterial);
        }
        //品牌名称
        initModifyBrandName(modifyDto, beforeMaterial);
        //字典信息
        initModifyDictInfo(modifyDto, beforeMaterial);
    }

    /**
     * init修改字典信息
     *
     * @param modifyDto      修改数据
     * @param beforeMaterial 在材料之前
     */
    private void initModifyDictInfo(DataMaterialModifyDto modifyDto, Material beforeMaterial) {
        if (!StrUtil.equals(beforeMaterial.getSeason(), modifyDto.getSeason()) ||
                !StrUtil.equals(beforeMaterial.getPositionCode(), modifyDto.getPositionCode())) {
            Map<String, List<DictionaryDetail>> dictMap = getDictMap(CollUtil.toList(SelectDataSource.BOM_PART_CODE.getCode(), SelectDataSource.QUARTER.getCode()));
            if (CollUtil.isNotEmpty(dictMap)) {
                //季节名称
                if (!StrUtil.equals(beforeMaterial.getSeason(), modifyDto.getSeason())) {
                    modifyDto.setSeasonName(getNameByDictCode(dictMap.get(SelectDataSource.QUARTER.getCode()), modifyDto.getSeason()));
                }
                //部位
                if (!StrUtil.equals(beforeMaterial.getPositionCode(), modifyDto.getPositionCode())) {
                    modifyDto.setPositionName(getNameByDictCode(dictMap.get(SelectDataSource.BOM_PART_CODE.getCode()), modifyDto.getPositionCode()));
                }
            }
        }
    }

    /**
     * init修改品牌名称
     *
     * @param modifyDto      修改数据
     * @param beforeMaterial 在材料之前
     */
    private void initModifyBrandName(DataMaterialModifyDto modifyDto, Material beforeMaterial) {
        if (!StrUtil.equals(beforeMaterial.getBrand(), modifyDto.getBrand())) {
            modifyDto.setBrandName(getBrandName(modifyDto.getBrand()));
        }
    }

    /**
     * init类别信息
     *
     * @param modifyDto      修改数据
     * @param classifyMap    分类地图
     * @param beforeMaterial 在材料之前
     */
    private void initCategoryInfo(DataMaterialModifyDto modifyDto, Map<String, MaterialClassify> classifyMap, Material beforeMaterial) {
        //大类名称
        if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(modifyDto.getBigCategory())
                && !StrUtil.equals(beforeMaterial.getBigCategory(), modifyDto.getBigCategory())) {
            modifyDto.setBigCategoryName(useCodeGetName(classifyMap, modifyDto.getBigCategory()));
        }
        //中类名称
        if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(modifyDto.getBigCategory())
                && !StrUtil.equals(beforeMaterial.getMidCategory(), modifyDto.getMidCategory())) {
            modifyDto.setMidCategoryName(useCodeGetName(classifyMap, modifyDto.getMidCategory()));
        }
        //小类名称
        if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(modifyDto.getSmallCategory())
                && !StrUtil.equals(beforeMaterial.getSmallCategory(), modifyDto.getSmallCategory())) {
            modifyDto.setSmallCategoryName(useCodeGetName(classifyMap, modifyDto.getSmallCategory()));
        }
    }

    /**
     * init修改单元名称
     *
     * @param modifyDto      修改数据
     * @param beforeMaterial 在材料之前
     */
    private void initModifyUnitName(DataMaterialModifyDto modifyDto, Material beforeMaterial) {
        if (!StrUtil.equals(beforeMaterial.getUnit(), modifyDto.getUnit())) {
            modifyDto.setUnitName(getUnitName(modifyDto.getUnit()));
        }
    }

    /**
     * 使用代码获取名称
     *
     * @param classifyMap 分类地图
     * @param code        密码
     * @return {@link String}
     */
    private String useCodeGetName(Map<String, MaterialClassify> classifyMap, String code) {
        String name = null;
        if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(code)) {
            MaterialClassify materialClassify = classifyMap.get(code);
            if (materialClassify != null) {
                name = materialClassify.getName();
            }
        }
        return name;
    }

    /**
     * 使用代码获取code
     *
     * @param classifyMap 分类地图
     * @param code        密码
     * @return {@link String}
     */
    private String useCodeGetCode(Map<String, MaterialClassify> classifyMap, String code) {
        String name = null;
        if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(code)) {
            MaterialClassify materialClassify = classifyMap.get(code);
            if (materialClassify != null) {
                name = materialClassify.getCode();
            }
        }
        return name;
    }

    /**
     * 获取分类参数列表
     *
     * @param midCategory   中等类别
     * @param smallCategory 小类别
     * @param bigCategory   大类
     * @return {@link List}<{@link String}>
     */
    private static List<String> getClassifyParamList(String bigCategory, String midCategory, String smallCategory) {
        List<String> classifyIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(bigCategory)) {
            classifyIdList.add(bigCategory);
        }
        if (StrUtil.isNotBlank(midCategory)) {
            classifyIdList.add(midCategory);
        }
        if (StrUtil.isNotBlank(smallCategory)) {
            classifyIdList.add(smallCategory);
        }
        return classifyIdList;
    }

    /**
     * 获取指定的字典
     *
     * @param dictCodeList dict代码列表
     */
    private Map<String, List<DictionaryDetail>> getDictMap(List<String> dictCodeList) {
        Map<String, List<DictionaryDetail>> dictMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dictCodeList)) {
            List<DictionaryDetail> dictionaryDetails = dataDictionaryDetailBiz.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCodeList(dictCodeList).build());
            if (CollUtil.isNotEmpty(dictionaryDetails)) {
                dictMap = dictionaryDetails.stream().collect(Collectors.groupingBy(DictionaryDetail::getDictionaryCode));
            }
        }
        return dictMap;
    }

    /**
     * 通过字典code获取字典名称
     *
     * @param dictList dict列表
     * @param code     密码
     * @return {@link String}
     */
    private String getNameByDictCode(List<DictionaryDetail> dictList, String code) {
        String name = null;
        if (CollUtil.isNotEmpty(dictList) && StrUtil.isNotBlank(code)) {
            for (DictionaryDetail detail : dictList) {
                if (detail.getDictCode().equals(code)) {
                    name = detail.getDictName();
                }
            }
        }
        return name;
    }


    /**
     * 获取单位名称
     *
     * @param unit 单元
     * @return {@link String}
     */
    private String getUnitName(String unit) {
        if (StrUtil.isNotBlank(unit)) {
            Unit unitVo = unitBiz.queryById(unit);
            if (unitVo != null) {
                return unitVo.getName();
            }
        }
        return null;
    }

    /**
     * 获取单位名称
     *
     * @param unit 单元
     * @return {@link String}
     */
    private String getUnitCodeName(String unit) {
        if (StrUtil.isNotBlank(unit)) {
            List<Unit> units = unitBiz.queryList(DataUnitQueryDto.builder().eqCode(unit).build());
            if (CollUtil.isNotEmpty(units)) {
                return units.get(0).getName();
            }
        }
        return null;
    }

    /**
     * 获取品牌名称
     *
     * @param brand 品牌
     * @return {@link String}
     */
    private String getBrandName(String brand) {
        if (StrUtil.isNotBlank(brand)) {
            Brand brandVo = brandBiz.queryById(brand);
            if (brandVo != null) {
                return brandVo.getBrandName();
            }
        }
        return null;
    }

    /**
     * 获取订单号
     * 暂时先写一个私有方法，之后提取到一个专门的主键服务
     *
     * @param bigCategoryName 大类名称
     * @return {@link String}
     */
    private String getMaterialNumber(String bigCategoryName) {

        if (StrUtil.isBlank(bigCategoryName)) {
            throw new ServiceException("大类名称不能为空");
        }

        SecureRandom random = new SecureRandom();
        int i = random.nextInt(90000);
        //补0


        String materialNumber = PinyinUtil.getFirstLetter(bigCategoryName, "") + String.valueOf(LocalDateTime.now().getYear()).substring(2)
                + LocalDateTime.now().getMonthValue() + LocalDateTime.now().getDayOfMonth() + getRealNumber(i);

        List<Material> materialList = materialBiz.queryList(DataMaterialQueryDto.builder().code(materialNumber).build());
        if (CollUtil.isNotEmpty(materialList)) {
            getMaterialNumber(bigCategoryName);
        }
        return materialNumber;
    }


    /**
     * 获取订单后四位随机数，如果不足四位则补零
     *
     * @param number 我
     * @return {@link String}
     */
    private String getRealNumber(int number) {
        String numberStr = String.valueOf(number);
        if (numberStr.length() == 5) {
            return numberStr;
        }
        if (numberStr.length() < 5) {
            return "0".repeat(5 - numberStr.length()) + numberStr;
        }
        return "";
    }
}

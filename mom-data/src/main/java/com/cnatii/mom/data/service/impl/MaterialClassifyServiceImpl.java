package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataMaterialClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapDictionaryDto;
import com.cnatii.mom.data.biz.MaterialBiz;
import com.cnatii.mom.data.biz.MaterialClassifyBiz;
import com.cnatii.mom.data.entity.Material;
import com.cnatii.mom.data.entity.MaterialClassify;
import com.cnatii.mom.data.mapper.MaterialClassifyMapper;
import com.cnatii.mom.data.service.MaterialClassifyService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

/**
 * <p>
 * 面辅料分类 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class MaterialClassifyServiceImpl implements MaterialClassifyService {

    private final MaterialClassifyBiz classifyBiz;
    private final ThirdSapClient thirdSapClient;

    private final CommonLogic commonLogic;

    private final MaterialBiz materialBiz;

    @Autowired
    public MaterialClassifyServiceImpl(MaterialClassifyBiz classifyBiz, ThirdSapClient thirdSapClient, CommonLogic commonLogic, MaterialBiz materialBiz) {
        this.classifyBiz = classifyBiz;
        this.thirdSapClient = thirdSapClient;
        this.commonLogic = commonLogic;
        this.materialBiz = materialBiz;
    }

    @Override
    public void syncSap() {
        List<ThirdSapDictionaryDto> sapList = thirdSapClient.getMaterialClassify();
        if (sapList.isEmpty()) {
            return;
        }
        syncSapData(LoginHelper.getTenantId(), sapList);
    }

    private void syncSapData(String tenantId, List<ThirdSapDictionaryDto> sapList) {
        List<MaterialClassify> list = classifyBiz.list(new LambdaQueryWrapper<MaterialClassify>()
                .eq(MaterialClassify::getTenantId, tenantId)
                .eq(MaterialClassify::getDelFlag, false));
        List<MaterialClassify> addList = new ArrayList<>();
        List<MaterialClassify> updateList = new ArrayList<>();
        Set<String> updateIdList = new HashSet<>();

        LocalDateTime now = LocalDateTime.now();
        for (ThirdSapDictionaryDto data : sapList) {
            //处理第一层级
            MaterialClassify oldData1 = list.stream().filter(s -> s.getCode().equals(data.getValue01())).findFirst().orElse(null);
            if (oldData1 == null) {
                String id = IdUtil.getSnowflakeNextIdStr();
                MaterialClassify add = MaterialClassify.builder()
                        .id(id)
                        .wholeCode(id)
                        .code(data.getValue01())
                        .name(data.getValue02())
                        .source(Source.SAP.getCode())
                        .parentId("")
                        .delFlag(false)
                        .build();
                add.setTenantId(tenantId);
                classifyBiz.save(add);
                oldData1 = add;
                list.add(add);
            } else {
                if (updateIdList.add(oldData1.getId())) {
                    oldData1.setName(data.getValue02());
                    oldData1.setUpdateTime(now);
                    updateList.add(oldData1);
                }
            }
            //处理第二层级
            MaterialClassify oldData2 = list.stream().filter(s -> s.getCode().equals(data.getValue03())).findFirst().orElse(null);
            if (oldData2 == null) {
                String id = IdUtil.getSnowflakeNextIdStr();
                MaterialClassify add = MaterialClassify.builder()
                        .id(id)
                        .wholeCode(oldData1.getId() + "," + id)
                        .code(data.getValue03())
                        .name(data.getValue04())
                        .parentId(oldData1.getId())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(tenantId);
                classifyBiz.save(add);
                oldData2 = add;
                list.add(add);
            } else {
                if (updateIdList.add(oldData2.getId())) {
                    oldData2.setName(data.getValue04());
                    oldData2.setUpdateTime(now);
                    updateList.add(oldData2);
                }
            }
            //处理第三层级
            MaterialClassify oldData3 = list.stream().filter(s -> s.getCode().equals(data.getValue05())).findFirst().orElse(null);
            if (oldData3 == null) {
                String id = IdUtil.getSnowflakeNextIdStr();
                MaterialClassify add = MaterialClassify.builder()
                        .id(id)
                        .wholeCode(oldData2.getWholeCode() + "," + id)
                        .code(data.getValue05())
                        .name(data.getValue06())
                        .parentId(oldData2.getId())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(tenantId);
                classifyBiz.save(add);
                oldData3 = add;
                list.add(add);
            } else {
                if (updateIdList.add(oldData3.getId())) {
                    oldData3.setName(data.getValue06());
                    oldData3.setUpdateTime(now);
                    updateList.add(oldData3);
                }
            }
            //处理第四层级
            if (StrUtil.isBlank(data.getValue07())) {
                continue;
            }

            MaterialClassify oldData4 = list.stream().filter(s -> s.getCode().equals(data.getValue07())).findFirst().orElse(null);
            if (oldData4 == null) {
                String id = IdUtil.getSnowflakeNextIdStr();
                MaterialClassify add = MaterialClassify.builder()
                        .id(id)
                        .wholeCode(oldData3.getWholeCode() + "," + id)
                        .code(data.getValue07())
                        .name(data.getValue08())
                        .parentId(oldData3.getId())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(tenantId);
                addList.add(add);
                list.add(add);
            } else {
                if (updateIdList.add(oldData4.getId())) {
                    oldData4.setName(data.getValue08());
                    oldData4.setUpdateTime(now);
                    updateList.add(oldData4);
                }
            }
        }
        if (!addList.isEmpty()) {
            VOUtil.fillCreateListSpecial(addList);
            classifyBiz.saveBatch(addList);
        }

        if (!updateList.isEmpty()) {
            VOUtil.fillUpdateListSpecial(updateList);
            classifyBiz.updateBatchById(updateList);
        }
    }

    /**
     * 新增面辅料分类    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertMaterialClassify(DataMaterialClassifyAddDto addDto) {
        checkCode(addDto.getCode(), null);
        //新增根节点
        String classifyId = classifyBiz.add(addDto);
        if (StrUtil.isBlank(classifyId)) {
            return false;
        }
        if (StrUtil.isBlank(addDto.getParentId())) {
            updateWholeCode(classifyId, classifyId, null);
        } else {
            MaterialClassify materialClassify = classifyBiz.queryById(addDto.getParentId());
            //如果父节点为空则是数据异常
            if (materialClassify == null) {
                return false;
            }
            //如果父节点为末节点，则需要报错
            if (materialClassify.getLastNode()) {
                throw new ServiceException("上级节点为末节点，无法创建子节点");
            }
            updateWholeCode(classifyId, materialClassify.getWholeCode() + "," + classifyId, materialClassify.getMaterialType());
        }

        return true;
    }

    @Override
    public Boolean modifyMaterialClassify(DataMaterialClassifyModifyDto modifyDto) {
        //检验代码是否重复
        checkCode(modifyDto.getCode(), modifyDto.getId());
        MaterialClassify materialClassify = classifyBiz.queryById(modifyDto.getId());
        if (!ObjectUtil.equal(materialClassify.getLastNode(), modifyDto.getLastNode())) {
            List<MaterialClassify> materialClassifyList = classifyBiz.queryList(DataMaterialClassifyQueryDto.builder().eqParentId(modifyDto.getId()).build());
            if (CollUtil.isNotEmpty(materialClassifyList) && Boolean.TRUE.equals(modifyDto.getLastNode())) {
                throw new ServiceException("存在子节点，无法修改是否为末节点的状态");
            }
        }
        return classifyBiz.update(modifyDto);
    }

    /**
     * 删除面辅料分类以及其子类    实现方法
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteMaterialClassify(String id) {
        MaterialClassify materialClassify = classifyBiz.queryById(id);
        if (materialClassify == null) {
            return true;
        }
        if (StrUtil.isNotBlank(materialClassify.getWholeCode())) {
            String[] split = materialClassify.getWholeCode().split(",");
            if (ArrayUtil.isNotEmpty(split)) {
                boolean notSelect = true;
                DataMaterialQueryDto queryDto = new DataMaterialQueryDto();
                //sonar 增强for好像扫描不到default,所以拆出
                switch (split.length) {
                    case 1:
                        queryDto.setEqBigCategory(materialClassify.getId());
                        break;
                    case 2:
                        queryDto.setEqMidCategory(materialClassify.getId());
                        break;
                    case 3:
                        queryDto.setEqSmallCategory(materialClassify.getId());
                        break;
                    default:
                        notSelect = false;
                        break;
                }
                if (notSelect) {
                    List<Material> materials = materialBiz.queryList(queryDto);
                    if (CollUtil.isNotEmpty(materials)) {
                        throw new ServiceException("当前分类已被物料档案引用，无法删除");
                    }
                }
            }
        }
        return classifyBiz.remove(new QueryWrapper<MaterialClassify>().lambda()
                .likeRight(MaterialClassify::getWholeCode, materialClassify.getWholeCode()));
    }

    /**
     * 通过主键查询面辅料分类    实现方法
     *
     * @param id id
     * @return {@link DataMaterialClassifyViewDto}
     */
    @Override
    public DataMaterialClassifyViewDto queryMaterialClassifyById(String id) {
        MaterialClassify materialClassify = classifyBiz.queryById(id);
        if (materialClassify == null) {
            return null;
        }
        DataMaterialClassifyViewDto dataMaterialClassifyViewDto = MaterialClassifyMapper.INSTANCE.entity2ViewDto(materialClassify);

        initVoResult(dataMaterialClassifyViewDto);

        return dataMaterialClassifyViewDto;
    }

    /**
     * 查询面辅料分类列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataMaterialClassifyViewDto}>
     */
    @Override
    public List<DataMaterialClassifyViewDto> queryMaterialClassifyList(DataMaterialClassifyQueryDto queryDto) {

        //1. 查询初始数据
        List<MaterialClassify> materialClassifies = classifyBiz.queryList(queryDto);
        //数据转换
        List<DataMaterialClassifyViewDto> viewDtoList = MaterialClassifyMapper.INSTANCE.entityList2ViewDtoList(materialClassifies);
        //添加不在结果当中的父节点
        if (StrUtil.isNotBlank(queryDto.getName())) {
            pointParentNode(viewDtoList);
        }

        //初始化列表
        initListResult(viewDtoList);

        //获取所有的主节点
        List<DataMaterialClassifyViewDto> parentList = viewDtoList.stream().filter(i -> StrUtil.isBlank(i.getParentId())).toList();

        for (DataMaterialClassifyViewDto dto : parentList) {
            List<DataMaterialClassifyViewDto> tmpSonList = viewDtoList.stream().filter(i -> StrUtil.isNotBlank(i.getParentId()) && Arrays.asList(i.getWholeCode().split(",")).contains(dto.getId()) && !dto.getId().equals(i.getId())).toList();

            initSonList(tmpSonList, dto);
        }

        return parentList;
    }

    /**
     * 查询不带层级的面辅料分类
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataMaterialClassifyViewDto}>
     */
    @Override
    public List<DataMaterialClassifyViewDto> querySimpleList(DataMaterialClassifyQueryDto queryDto) {


        if (queryDto.getRootSelectFlag() != null) {
            // 查询根节点 面料和辅料
//            List<MaterialClassify> materialClassifies = classifyBiz.queryList(DataMaterialClassifyQueryDto.builder().codeList(List.of("ZF01", "ZF02")).build());
//            if (CollUtil.isNotEmpty(materialClassifies)){
//                List<String> materialClassifyIds = materialClassifies.stream().map(MaterialClassify::getId).distinct().toList();
//                queryDto.setParentIdList(materialClassifyIds);
//                queryDto.setRootSelectFlag(null);
//            }
            queryDto.setCodeList(List.of("ZF01", "ZF02"));
        }

        //1. 查询初始数据
        List<MaterialClassify> materialClassifies = classifyBiz.queryList(queryDto);
        //数据转换
        List<DataMaterialClassifyViewDto> viewDtoList = MaterialClassifyMapper.INSTANCE.entityList2ViewDtoList(materialClassifies);
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }

        //初始化列表
        initListResult(viewDtoList);

        return viewDtoList;
    }

    @Override
    public void fixHistoryData() {

        // 1.每次修复 两千条数据
        PageInfo<DataMaterialViewDto> dataMaterialViewDtoPageInfo =
                materialBiz.queryMaterialPage(DataMaterialQueryDto.builder().index(1).isNoMaterialCategoryId(true).size(2000).build());

        if (dataMaterialViewDtoPageInfo == null) {
            throw new ServiceException("没有需要修复的数据");
        }

        List<DataMaterialViewDto> list = dataMaterialViewDtoPageInfo.getList();

        List<Material> updateList = new ArrayList<>();
        for (DataMaterialViewDto d : list) {
            Material d1 = new Material();
            d1.setMaterialCategoryId(d.getBigCategory());
            d1.setMaterialCategoryCode(d.getBigCategoryCode());
            d1.setMaterialCategoryName(d.getBigCategoryName());
            d1.setId(d.getId());
            updateList.add(d1);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            materialBiz.updateBatchById(updateList);
        }
    }


    /**
     * 初始化对象结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(DataMaterialClassifyViewDto viewDto) {
        if (viewDto != null) {
            if (StrUtil.isNotBlank(viewDto.getParentId())) {
                MaterialClassify materialClassify = classifyBiz.queryById(viewDto.getParentId());
                if (materialClassify != null) {
                    viewDto.setParentName(materialClassify.getName());
                }
            }
        }
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataMaterialClassifyViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

            List<String> parentIdList = viewDtoList.stream().map(DataMaterialClassifyViewDto::getParentId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, MaterialClassify> classifyMap = commonLogic.getClassifyMap(parentIdList);

            for (DataMaterialClassifyViewDto viewDto : viewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
                    viewDto.setNeedOperation(Boolean.TRUE);
                } else {
                    viewDto.setNeedOperation(Boolean.FALSE);
                }
                if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(viewDto.getParentId())) {
                    MaterialClassify materialClassify = classifyMap.get(viewDto.getParentId());
                    if (materialClassify != null) {
                        viewDto.setParentCode(materialClassify.getCode());
                    }
                }
                if (StrUtil.isNotBlank(viewDto.getWholeCode())) {
                    if (viewDto.getWholeCode().contains(",")) {
                        if (viewDto.getWholeCode().split(",").length == 3) {
                            viewDto.setBtnsStatus(1);
                        }
                    }
                }
            }
        }
    }

    /**
     * 更新层级代码
     *
     * @param classifyId 分类id
     * @param wholeCode  完整代码
     */
    private void updateWholeCode(String classifyId, String wholeCode, String materialType) {
        classifyBiz.update(new UpdateWrapper<MaterialClassify>().lambda()
                .set(MaterialClassify::getWholeCode, wholeCode)
                .set(MaterialClassify::getMaterialType, materialType)
                .eq(MaterialClassify::getId, classifyId));
    }

    /**
     * 获取没有被条件查询查出来的父节点
     *
     * @param dtoList dto列表
     */
    private void pointParentNode(List<DataMaterialClassifyViewDto> dtoList) {
        if (CollUtil.isNotEmpty(dtoList)) {
            //获取所有查询出来的主键
            List<String> allId = dtoList.stream().map(DataMaterialClassifyViewDto::getId).filter(StrUtil::isNotBlank).distinct().toList();
            //获得所有的层级ID
            List<String> allWholeCode = dtoList.stream().map(DataMaterialClassifyViewDto::getWholeCode).filter(StrUtil::isNotBlank).distinct().toList();
            //通过set的特性筛掉所有已存在的ID
            Set<String> parentIdSet = new HashSet<>();
            List<String> notExistParentId = null;

            for (String wholeCode : allWholeCode) {
                parentIdSet.addAll(Arrays.stream(wholeCode.split(",")).filter(StrUtil::isNotBlank).distinct().toList());
            }
            //列表做减
            if (CollUtil.isNotEmpty(parentIdSet)) {
                notExistParentId = new ArrayList<>(parentIdSet);
                notExistParentId.removeAll(allId);
            }
            //如果不存在的父ID的列表不为空则查出并写回列表
            if (CollUtil.isNotEmpty(notExistParentId)) {
                List<MaterialClassify> materialClassifies = classifyBiz.queryList(DataMaterialClassifyQueryDto.builder().idList(notExistParentId).build());
                if (CollUtil.isNotEmpty(materialClassifies)) {
                    List<DataMaterialClassifyViewDto> dataMaterialClassifyViewDtoList = MaterialClassifyMapper.INSTANCE.entityList2ViewDtoList(materialClassifies);
                    dtoList.addAll(dataMaterialClassifyViewDtoList);
                }

            }

        }
    }


    /**
     * 初始化子节点
     *
     * @param sonList   tmp子列表
     * @param parentDto 父dto
     */
    private void initSonList(List<DataMaterialClassifyViewDto> sonList, DataMaterialClassifyViewDto parentDto) {
        if (CollUtil.isNotEmpty(sonList)) {
            for (DataMaterialClassifyViewDto sonVo : sonList) {
                List<DataMaterialClassifyViewDto> returnList = sonList.stream().filter(i -> i.getParentId().equals(sonVo.getId())).toList();
                if (CollUtil.isNotEmpty(returnList)) {
                    sonVo.setChildren(returnList);
                }
            }

            sonList = sonList.stream().filter(i -> i.getParentId().equals(parentDto.getId())).toList();
            parentDto.setChildren(sonList);
        }
    }


    /**
     * 检验面辅料分类代码
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId) {
        List<MaterialClassify> materialClassifyList = classifyBiz.queryList(DataMaterialClassifyQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(materialClassifyList)) {
            throw new ServiceException("面辅料分类代码重复");
        }
    }
}

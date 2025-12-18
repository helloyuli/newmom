package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.SupermarketBiz;
import com.cnatii.mom.crop.dao.SupermarketDao;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.mapper.SupermarketMapper;
import com.cnatii.mom.crop.vo.output.SupermarketGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketInOutGetVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁片超市 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Service
public class SupermarketBizImpl extends ServiceImpl<SupermarketDao, Supermarket> implements SupermarketBiz {

    private final SupermarketDao dao;
    @Resource
    private ProductModelClient productModelClient;
    /**
     * 时间转换格式
     **/
    private static DateTimeFormatter TIME_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired(required = false)
    public SupermarketBizImpl(SupermarketDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片超市信息
     *
     * @param addSupermarketDto 新增裁片超市信息
     * @return 新增裁片超市信息
     */
    @Override
    public Supermarket add(CropSupermarketAddDto addSupermarketDto) {
        Supermarket info = SupermarketMapper.INSTANCE.addDto2Entity(addSupermarketDto);

        // 初始化字段默认
        initSupermarket(info);
        dao.insert(info);
        return info;
    }


    /**
     * 批量新增裁片超市信息
     *
     * @param addSupermarketDtoList 批量新增裁片超市信息
     * @return 批量新增裁片超市信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CropSupermarketAddDto> addSupermarketDtoList) {
        List<Supermarket> infoList = SupermarketMapper.INSTANCE.addDtoList2Entity(addSupermarketDtoList);

        int size = infoList.size();
        int count = 0;
        for (Supermarket info : infoList) {
            // 初始化字段默认
            initSupermarket(info);

            // 保存数据
            count += dao.insert(info);
        }

        return size == count;
    }

    /**
     * 更新裁片超市信息
     *
     * @param modifySupermarketDto 更新裁片超市信息
     * @return 更新裁片超市信息
     */
    @Override
    public Boolean update(CropSupermarketModifyDto modifySupermarketDto) {
        Supermarket info = SupermarketMapper.INSTANCE.modifyDto2Entity(modifySupermarketDto);

        UpdateWrapper<Supermarket> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Supermarket::getId, info.getId());
        // 自带乐观锁更新库存信息
        updateWrapper.setSql("number = number - " + modifySupermarketDto.getNumber());

        return dao.update(info, updateWrapper) > 0;
    }

    /**
     * 批量更新信息
     *
     * @param modifyDtos 批量更新信息
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchUpdate(List<CropSupermarketModifyDto> modifyDtos) {
        List<Supermarket> infoList = SupermarketMapper.INSTANCE.modifyDtoList2Entity(modifyDtos);

        int size = infoList.size();
        int count = 0;
        for (Supermarket info : infoList) {
            UpdateWrapper<Supermarket> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(Supermarket::getId, info.getId());

            count += dao.update(info, updateWrapper);
        }

        return size == count;
    }

    /**
     * 批量更新入库数量
     *
     * @param supermarkets 批量更新信息
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchUpdateIntNumber(List<Supermarket> supermarkets) {
        int size = supermarkets.size();
        int count = 0;

        for (Supermarket info : supermarkets) {
            UpdateWrapper<Supermarket> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().eq(Supermarket::getId, info.getId());
            // 自带乐观锁更新库存信息
            updateWrapper.setSql("number = number + " + info.getNumber());

            count += dao.update(info, updateWrapper);
        }

        return size == count;
    }


    /**
     * 删除裁片超市信息
     *
     * @param id 裁片超市Id
     * @return 删除裁片超市信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Supermarket> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Supermarket::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片超市 信息
     *
     * @param querySupermarketDto 查询裁片超市dto
     * @return 裁片超市 信息
     */
    @Override
    public Supermarket queryByModel(CropSupermarketQueryDto querySupermarketDto) {
        QueryWrapper<Supermarket> queryWrapper = buildQueryWrapper(querySupermarketDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片超市ID查询裁片超市信息
     *
     * @param id 裁片超市ID
     * @return 根据裁片超市ID查询裁片超市信息
     */
    @Override
    public Supermarket queryById(String id) {
        QueryWrapper<Supermarket> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Supermarket::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片超市列表（不分页）
     *
     * @param querySupermarketDto 查询裁片超市dto
     * @return 裁片超市列表
     */
    @Override
    public List<Supermarket> queryList(CropSupermarketQueryDto querySupermarketDto) {

        // 1、查询裁片超市列表信息
        return dao.selectList(buildQueryWrapper(querySupermarketDto));
    }


    /**
     * 分页查询裁片超市列表
     *
     * @param querySupermarketDto 查询裁片超市dto
     * @return 裁片超市列表
     */
    @Override
    public PageInfo<CropSupermarketViewDto> querySupermarketPage(CropSupermarketQueryDto querySupermarketDto) {
        if (querySupermarketDto.getIndex() != null && querySupermarketDto.getSize() != null) {
            PageHelper.startPage(querySupermarketDto.getIndex(), querySupermarketDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片超市列表信息
        List<Supermarket> infoList = dao.selectList(buildQueryWrapper(querySupermarketDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Supermarket> srcPageInfo = new PageInfo<>(infoList);

        return SupermarketMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  查询入库出库报表
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link Supermarket }>
     */
    @Override
    public PageInfo<SupermarketInOutGetVo> queryInOutPushThreeLevelReportPage(CropSupermarketQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        QueryWrapper<Supermarket> queryWrapper = buildQueryWrapper(queryDto);

        List<String> goupList = new ArrayList<>(List.of("model_id", "model_code", "part_code", "next_id", "model_part_id", "model_part_name"));
        List<String> selectList = new ArrayList<>(goupList);
        selectList.add("sum(in_number) as in_number");
        selectList.add("max(create_time) as create_time");
        selectList.add("max(create_name) as create_name");
//        selectList.add("GROUP_CONCAT(DISTINCT article_no SEPARATOR ',') as article_no");
        queryWrapper.select(selectList);
        queryWrapper.groupBy(goupList);

        List<Supermarket> infoList = dao.selectList(queryWrapper);
        PageInfo<Supermarket> srcPageInfo = new PageInfo<>(infoList);
        return SupermarketMapper.INSTANCE.entityList2InOutVoList(srcPageInfo);
    }

    /**
     *  查询入库出库报表
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    @Override
    public PageInfo<SupermarketInOutGetVo> queryInOutPushTwoLevelReportPage(CropSupermarketQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        QueryWrapper<Supermarket> queryWrapper = buildQueryWrapper(queryDto);

        List<String> goupList = new ArrayList<>(List.of("model_id", "model_code", "part_code", "next_id"));
        List<String> selectList = new ArrayList<>(goupList);
        selectList.add("max(in_number) as in_number");
        selectList.add("max(create_time) as create_time");
        selectList.add("max(create_name) as create_name");
        queryWrapper.select(selectList);
        queryWrapper.groupBy(goupList);

        List<Supermarket> infoList = dao.selectList(queryWrapper);

        PageInfo<Supermarket> srcPageInfo = new PageInfo<>(infoList);
        return SupermarketMapper.INSTANCE.entityList2InOutVoList(srcPageInfo);
    }

    /**
     *  查询入库出库报表
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    @Override
    public PageInfo<SupermarketInOutGetVo> queryInOutPushTopLevelReportPage(CropSupermarketQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        QueryWrapper<Supermarket> queryWrapper = buildQueryWrapper(queryDto);

        List<String> goupList = new ArrayList<>(List.of("model_id", "model_code", "part_code"));
        queryWrapper.select(goupList);
        queryWrapper.groupBy(goupList);

        List<Supermarket> infoList = dao.selectList(queryWrapper);

        PageInfo<Supermarket> srcPageInfo = new PageInfo<>(infoList);
        return SupermarketMapper.INSTANCE.entityList2InOutVoList(srcPageInfo);
    }

    /**
     * 初始化字段默认
     *
     * @param info
     */
    private void initSupermarket(Supermarket info) {
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCarId(StringUtils.defaultString(info.getCarId()));
        info.setCarCode(StringUtils.defaultString(info.getCarCode()));
        info.setCarType(StringUtils.defaultString(info.getCarType()));
        info.setRegId(StringUtils.defaultString(info.getRegId()));
        info.setRegName(StringUtils.defaultString(info.getRegName()));
        info.setLocationId(StringUtils.defaultString(info.getLocationId()));
        info.setLocationName(StringUtils.defaultString(info.getLocationName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setDeptCode(StringUtils.defaultString(info.getDeptCode()));
        info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
        info.setWholeName(StringUtils.defaultString(info.getWholeName()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
//        info.setInstructFormPrintMaxId(StringUtils.defaultString(info.getInstructFormPrintMaxId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setMeasuresSort(StringUtils.defaultString(info.getMeasuresSort()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPiecesCopy(StringUtils.defaultString(info.getPiecesCopy()));
        info.setPgNumber(StringUtils.defaultString(info.getPgNumber()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
    }

    /**
     * 组装查询裁片超市条件信息
     *
     * @param querySupermarketDto 查询裁片超市dto
     * @return 查询裁片超市条件
     */
    private QueryWrapper<Supermarket> buildQueryWrapper(CropSupermarketQueryDto querySupermarketDto) {

        if (StringUtils.isNotBlank(querySupermarketDto.getModelCode())) {
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder()
                    .likeModelCode(querySupermarketDto.getModelCode())
                    .build());
            if (CollUtil.isEmpty(modelViewDtos)) {
                throw new ServiceException("查询的款号不存在");
            }
            querySupermarketDto.setModelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList());
        }

        if (querySupermarketDto.getSortStatus() == null) {
            querySupermarketDto.setSortStatus(Boolean.TRUE);
        }

        QueryWrapper<Supermarket> queryWrapper = QueryWrapperUtil.buildQueryWrapper(querySupermarketDto, querySupermarketDto.getSortStatus());

        if (CollUtil.isNotEmpty(querySupermarketDto.getSelectColumns())) {
            queryWrapper.select(querySupermarketDto.getSelectColumns());
        }

        // 组合查询(裁片名称、裁片编码、对应布料、款号)
        if (StrUtil.isNotBlank(querySupermarketDto.getComposeQuery())) {
            queryWrapper.apply("1 = 1");
            queryWrapper.and(wrapper -> wrapper.like("model_part_code", querySupermarketDto.getComposeQuery())
                    .or().like("model_part_name", querySupermarketDto.getComposeQuery())
                    .or().like("material_name", querySupermarketDto.getComposeQuery())
                    .or().like("model_code", querySupermarketDto.getComposeQuery()));
        }
        if (querySupermarketDto.getGtNumber() != null) {
            queryWrapper.gt("number", querySupermarketDto.getGtNumber());
        }


        // 处理前端时间组查询
        if (CollUtil.isNotEmpty(querySupermarketDto.getCreateTimes())) {
            String startCreateTime = querySupermarketDto.getCreateTimes().get(0);
            String endCreateTime = querySupermarketDto.getCreateTimes().get(1);

            if (StrUtil.isNotBlank(startCreateTime)) {
                queryWrapper.ge("create_time", LocalDateTimeUtil.parse(startCreateTime + " 00:00:00", TIME_TTER));
            }

            if (StrUtil.isNotBlank(endCreateTime)) {
                queryWrapper.le("create_time", LocalDateTimeUtil.parse(endCreateTime + " 23:59:59", TIME_TTER));
            }
        }


        //排序(因为下面分组不能排序)
        if (querySupermarketDto.getSortStatus() == null || querySupermarketDto.getSortStatus()) {
            queryWrapper.orderByDesc("id");
        }

        //分组
        if (CollUtil.isNotEmpty(querySupermarketDto.getGroupByColumns())) {
            queryWrapper.groupBy(querySupermarketDto.getGroupByColumns());
        }


        return queryWrapper;
    }
}

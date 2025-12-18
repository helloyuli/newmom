package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataStyleClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapDictionaryDto;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.biz.StyleClassifyBiz;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.entity.StyleClassify;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.mapper.StyleClassifyMapper;
import com.cnatii.mom.data.service.StyleClassifyService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式分类 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class StyleClassifyServiceImpl implements StyleClassifyService {


    private final StyleClassifyBiz classifyBiz;

    @Resource
    private DataDictionaryDetailBiz dataDictionaryDetailBiz;

    @Autowired
    public StyleClassifyServiceImpl(StyleClassifyBiz classifyBiz) {
        this.classifyBiz = classifyBiz;
    }
    /**
     * 插入样式分类    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertStyleClassify(DataStyleClassifyAddDto addDto) {
        checkCode(addDto.getCode(), null);

        // 款式类型
        if (StrUtil.isNotBlank(addDto.getStyleCategoryCode())) {
            DictionaryDetail dictionaryDetail = getDictionaryDetail(addDto.getStyleCategoryCode());
            addDto.setStyleCategoryName(dictionaryDetail.getDictName());
            addDto.setStyleCategoryCode(dictionaryDetail.getDictCode());
        }

        String styleId = classifyBiz.add(addDto);
        if (StrUtil.isBlank(styleId)) {
            return false;
        }

        if (StrUtil.isBlank(addDto.getParentId())) {
            updateWholeCode(styleId, styleId);
        } else {
            StyleClassify styleClassify = classifyBiz.queryById(addDto.getParentId());
            //如果父节点为空则为数据异常
            if (styleClassify == null) {
                return false;
            }
            //如果父节点为末节点，则需要报错
            if (styleClassify.getLastNode()) {
                return false;
            }
            updateWholeCode(styleId, styleClassify.getWholeCode() + "," + styleId);
        }

        return true;
    }

    @Override
    public Boolean updateStyleClassify(DataStyleClassifyModifyDto modifyDto) {
        checkCode(modifyDto.getCode(), modifyDto.getId());
        if (StrUtil.isNotBlank(modifyDto.getStyleCategoryCode())) {
            DictionaryDetail dictionaryDetail = getDictionaryDetail(modifyDto.getStyleCategoryCode());
            modifyDto.setStyleCategoryName(dictionaryDetail.getDictName());
            modifyDto.setStyleCategoryCode(dictionaryDetail.getDictCode());
        }

        return classifyBiz.update(modifyDto);
    }

    /**
     *  获取字典详情
     *
     * @param code  code
     * @return {@link DictionaryDetail }
     */
    private DictionaryDetail getDictionaryDetail(String code) {
        DictionaryDetail dictionaryDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.STYLE_CATEGORY.getCode()).dictCode(code).build());
        if (dictionaryDetail == null) {
            throw new ServiceException("款式分类，数据字典不存在。");
        }
        return dictionaryDetail;
    }

    /**
     * 删除款式分类    实现方法
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteStyleClassify(String id) {
        StyleClassify styleClassify = classifyBiz.queryById(id);
        if (styleClassify == null) {
            return true;
        }
        return classifyBiz.remove(new QueryWrapper<StyleClassify>().lambda()
                .likeRight(StyleClassify::getWholeCode, styleClassify.getWholeCode()));
    }


    /**
     * 根据主键查询款式分类    实现方法
     *
     * @param id id
     * @return {@link DataStyleClassifyViewDto}
     */
    @Override
    public DataStyleClassifyViewDto queryStyleClassifyById(String id) {
        StyleClassify styleClassify = classifyBiz.queryById(id);
        if (styleClassify == null) {
            return null;
        }
        DataStyleClassifyViewDto dataStyleClassifyViewDto = StyleClassifyMapper.INSTANCE.entity2ViewDto(styleClassify);

        initVoResult(dataStyleClassifyViewDto);

        return dataStyleClassifyViewDto;
    }

    /**
     * 查询款式分类列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataStyleClassifyViewDto}>
     */
    @Override
    public List<DataStyleClassifyViewDto> queryStyleClassifyList(DataStyleClassifyQueryDto queryDto) {
        //1. 查询初始数据
        List<StyleClassify> styleClassifies = classifyBiz.queryList(queryDto);
        //数据转换
        List<DataStyleClassifyViewDto> viewDtoList = StyleClassifyMapper.INSTANCE.entityList2ViewDtoList(styleClassifies);
        //添加不在结果当中的父节点
        if (StrUtil.isNotBlank(queryDto.getName())) {
            pointParentNode(viewDtoList);
        }

        //初始化列表
        initListResult(viewDtoList);

        //获取所有主节点
        List<DataStyleClassifyViewDto> parentList = viewDtoList.stream().filter(i -> StrUtil.isBlank(i.getParentId())).toList();

        for (DataStyleClassifyViewDto dto : parentList) {
            List<DataStyleClassifyViewDto> tmpSonList = viewDtoList.stream().filter(i -> Arrays.asList(i.getWholeCode().split(",")).contains(dto.getId()) && !dto.getId().equals(i.getId())).toList();

            initSonList(tmpSonList, dto);
        }

        return parentList;
    }

    /**
     * 根据条件查询款式分类信息
     *
     * @param queryDto 查询dto
     * @return 款式分类详情
     */
    @Override
    public DataStyleClassifyViewDto queryByModel(DataStyleClassifyQueryDto queryDto) {
        StyleClassify styleClassify = classifyBiz.queryByModel(queryDto);
        if (styleClassify == null) {
            return null;
        }

        return StyleClassifyMapper.INSTANCE.entity2ViewDto(styleClassify);
    }

    @Override
    public List<StyleClassify> queryListNoSon(DataStyleClassifyQueryDto queryStyleClassifyDto) {

        return classifyBiz.queryList(queryStyleClassifyDto);
    }


    /**
     * 更新层级代码
     *
     * @param styleId   样式id
     * @param wholeCode 完整代码
     */
    private void updateWholeCode(String styleId, String wholeCode) {
        classifyBiz.update(new UpdateWrapper<StyleClassify>().lambda()
                .set(StyleClassify::getWholeCode, wholeCode).eq(StyleClassify::getId, styleId));
    }

    /**
     * 校验代码
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String neId){
        List<StyleClassify> styleClassifies = classifyBiz.queryList(DataStyleClassifyQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(styleClassifies)) {
            throw new ServiceException("款式分类代码不能重复");
        }
    }


    /**
     * 初始化对象结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(DataStyleClassifyViewDto viewDto) {
        if (viewDto != null) {
            if (StrUtil.isNotBlank(viewDto.getParentId())) {
                StyleClassify styleClassify = classifyBiz.queryById(viewDto.getParentId());
                if (styleClassify != null) {
                    viewDto.setParentName(styleClassify.getName());
                }
            }
        }
    }


    /**
     * 获取没有被条件查询查出来的父节点
     *
     * @param dtoList dto列表
     */
    private void pointParentNode(List<DataStyleClassifyViewDto> dtoList) {
        if (CollUtil.isNotEmpty(dtoList)) {
            List<String> allId = dtoList.stream().map(DataStyleClassifyViewDto::getId).filter(StrUtil::isNotBlank).distinct().toList();
            //获取所有的层级ID
            List<String> allWholeCode = dtoList.stream().map(DataStyleClassifyViewDto::getWholeCode).filter(StrUtil::isNotBlank).distinct().toList();
            //通过set的特性筛选出所有已存在的ID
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
            //如果不存在的父ID的列表不为空则查询出并写入结果集
            if (CollUtil.isNotEmpty(notExistParentId)) {
                List<StyleClassify> styleClassifies = classifyBiz.queryList(DataStyleClassifyQueryDto.builder().idList(notExistParentId).build());
                if (CollUtil.isNotEmpty(styleClassifies)) {
                    List<DataStyleClassifyViewDto> dataStyleClassifyViewDtoList = StyleClassifyMapper.INSTANCE.entityList2ViewDtoList(styleClassifies);
                    dtoList.addAll(dataStyleClassifyViewDtoList);
                }
            }
        }
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataStyleClassifyViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> parentIdList = viewDtoList.stream().map(DataStyleClassifyViewDto::getParentId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, String> classifyMap = null;
            if (CollUtil.isNotEmpty(parentIdList)) {
                List<StyleClassify> classifyList = classifyBiz.queryList(DataStyleClassifyQueryDto.builder().idList(parentIdList).build());
                if (CollUtil.isNotEmpty(classifyList)) {
                    classifyMap = classifyList.stream().collect(Collectors.toMap(StyleClassify::getId, StyleClassify::getCode));

                }
            }

            for (DataStyleClassifyViewDto viewDto : viewDtoList) {
                viewDto.setSourceName(Source.getNameByCode(viewDto.getSource()));
                if (viewDto.getStyleOrientation() !=null) {
                    viewDto.setStyleOrientationName("<=" + viewDto.getStyleOrientation());
                }
                viewDto.setNeedOperation(Boolean.TRUE);
//                if (Source.INSERT.getCode().equals(viewDto.getSource())) {
//                    viewDto.setNeedOperation(Boolean.TRUE);
//                } else {
//                    viewDto.setNeedOperation(Boolean.FALSE);
//                }
                if (CollUtil.isNotEmpty(classifyMap) && StrUtil.isNotBlank(viewDto.getParentId())) {
                    viewDto.setParentCode(classifyMap.get(viewDto.getParentId()));
                }
            }
        }
    }


    /**
     * 初始化子节点列表
     *
     * @param sonList   子列表
     * @param parentDto 父dto
     */
    private void initSonList(List<DataStyleClassifyViewDto> sonList, DataStyleClassifyViewDto parentDto) {
        if (CollUtil.isNotEmpty(sonList)) {
            for (DataStyleClassifyViewDto sonVo : sonList) {
                List<DataStyleClassifyViewDto> returnList = sonList.stream().filter(i -> i.getParentId().equals(sonVo.getId())).toList();
                if (CollUtil.isNotEmpty(returnList)) {
                    sonVo.setChildren(returnList);
                }
            }
            sonList = sonList.stream().filter(i -> i.getParentId().equals(parentDto.getId())).toList();
            parentDto.setChildren(sonList);
        }
    }
}

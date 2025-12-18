package com.cnatii.mom.lower.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.lower.ButtonType;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import com.cnatii.mom.lower.biz.LowerCodeModelBiz;
import com.cnatii.mom.lower.biz.LowerCodePageBiz;
import com.cnatii.mom.lower.biz.LowerCodePageButtonBiz;
import com.cnatii.mom.lower.biz.LowerCodePageComponentBiz;
import com.cnatii.mom.lower.entity.CodeModel;
import com.cnatii.mom.lower.entity.CodePage;
import com.cnatii.mom.lower.entity.CodePageButton;
import com.cnatii.mom.lower.mapper.LowerCodePageButtonMapper;
import com.cnatii.mom.lower.mapper.LowerCodePageMapper;
import com.cnatii.mom.lower.service.LowerCodePageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 页面表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@Service
public class LowerCodePageServiceImpl implements LowerCodePageService {


    private final LowerCodePageBiz lowerCodePageBiz;

    private final LowerCodePageComponentBiz componentBiz;

    private final LowerCodeCommonLogic lowerCodeCommonLogic;

    private final LowerCodeModelBiz modelBiz;
    private final LowerCodePageButtonBiz buttonBiz;

    @Autowired
    public LowerCodePageServiceImpl(LowerCodePageBiz lowerCodePageBiz, LowerCodePageComponentBiz componentBiz, LowerCodeCommonLogic lowerCodeCommonLogic,
                                    LowerCodeModelBiz modelBiz, LowerCodePageButtonBiz buttonBiz) {
        this.lowerCodePageBiz = lowerCodePageBiz;
        this.componentBiz = componentBiz;
        this.lowerCodeCommonLogic = lowerCodeCommonLogic;
        this.modelBiz = modelBiz;
        this.buttonBiz = buttonBiz;
    }


    /**
     * 查询页面列表,并根据返回数据进行数据整理    实现类
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    @Override
    public List<LowerCodePageViewDto> queryPageList(LowerCodePageQueryDto queryDto) {

        List<CodePage> codePageList = lowerCodePageBiz.queryList(queryDto);

        if (CollUtil.isNotEmpty(codePageList)) {
            return null;
        }

        List<LowerCodePageViewDto> pageViewDtoList = LowerCodePageMapper.INSTANCE.entityList2ViewDtoList(codePageList);

        initListResult(pageViewDtoList);

        return pageViewDtoList;
    }

    /**
     * 查询页面列表，并返回子页面层级信息    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    @Override
    public List<LowerCodePageViewDto> queryPageHasSonList(LowerCodePageQueryDto queryDto) {

        List<LowerCodePageViewDto> viewDtoList = this.queryPageList(queryDto);

        List<String> parentIdList = viewDtoList.stream().map(LowerCodePageViewDto::getParentId).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, List<LowerCodePageViewDto>> sonPageMap = null;
        if (CollUtil.isNotEmpty(parentIdList)) {
            List<LowerCodePageViewDto> pageViewDtoList = this.queryPageList(LowerCodePageQueryDto.builder().idList(parentIdList).build());
            if (CollUtil.isNotEmpty(pageViewDtoList)) {
                sonPageMap = pageViewDtoList.stream().collect(Collectors.groupingBy(LowerCodePageViewDto::getParentId));
            }
        }
        for (LowerCodePageViewDto pageViewDto : viewDtoList) {
            if (CollUtil.isNotEmpty(sonPageMap) && StrUtil.isNotBlank(pageViewDto.getParentId())) {
                List<LowerCodePageViewDto> pageViewDtoList = sonPageMap.get(pageViewDto.getParentId());
                if (CollUtil.isNotEmpty(pageViewDtoList)) {
                    pageViewDto.setSonPageList(pageViewDtoList);
                }
            }
        }
        return viewDtoList;
    }

    /**
     * 根据主键查询页面信息    实现方法
     *
     * @param id id
     * @return {@link LowerCodePageViewDto}
     */
    @Override
    public LowerCodePageViewDto queryPageById(String id) {

        CodePage codePage = lowerCodePageBiz.queryById(id);
        if (codePage == null) {
            return null;
        }
        LowerCodePageViewDto pageViewDto = LowerCodePageMapper.INSTANCE.entity2ViewDto(codePage);
        initVoResult(pageViewDto);
        return pageViewDto;
    }

    @Override
    public List<LowerCodePageViewDto> queryPageButtonList(LowerCodePageQueryDto queryDto) {
        List<CodePage> pageList = lowerCodePageBiz.queryList(queryDto);
        List<CodePageButton> buttonList = buttonBiz.queryList(LowerCodePageButtonQueryDto.builder().buttonType(ButtonType.VIEW_BUTTON.getCode().byteValue()).build());
        List<LowerCodePageViewDto> resultList = new ArrayList<>();
        pageList.forEach(i -> {
            LowerCodePageViewDto pageViewDto = LowerCodePageMapper.INSTANCE.entity2ViewDto(i);
            List<LowerCodePageButtonViewDto> buttonViewDtoList = new ArrayList<>();
            buttonList.forEach(j -> {
                if (CommonStringUtils.equals(i.getId(), j.getPageId())) {
                    buttonViewDtoList.add(LowerCodePageButtonMapper.INSTANCE.entity2ViewDto(j));
                }
            });
            pageViewDto.setButtonList(buttonViewDtoList);
            resultList.add(pageViewDto);
        });
        return resultList;
    }

    /**
     * 初始化对象查询结果
     *
     * @param pageViewDto 页面视图dto
     */
    private void initVoResult(LowerCodePageViewDto pageViewDto) {
        if (pageViewDto != null) {
            if (StrUtil.isNotBlank(pageViewDto.getModelId())) {
                CodeModel codeModel = modelBiz.queryById(pageViewDto.getModelId());
                if (codeModel != null) {
                    pageViewDto.setModelFrom(codeModel.getModelFrom());
                }
            }

        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param pageViewDtoList 页面视图dto列表
     */
    private void initListResult(List<LowerCodePageViewDto> pageViewDtoList) {
//        if (CollUtil.isNotEmpty(pageViewDtoList)) {
//            Set<String> interfaceIdSet = new HashSet<>();
//            Set<String> componentIdSet = new HashSet<>();
//
//            for (LowerCodePageViewDto dto : pageViewDtoList) {
//                if (StrUtil.isNotBlank(dto.getComponentId())) {
//                    componentIdSet.add(dto.getComponentId());
//                }
//                if (StrUtil.isNotBlank(dto.getInterfaceId())) {
//                    interfaceIdSet.add(dto.getInterfaceId());
//                }
//            }
//
//            Map<String, CodeInterface> interfaceMap = lowerCodeCommonLogic.getInterfaceMap(new ArrayList<>(interfaceIdSet));
//
//            Map<String, CodePageComponent> componentMap = null;
//            if (CollUtil.isNotEmpty(componentIdSet)) {
//                List<CodePageComponent> componentList = componentBiz.queryList(LowerCodePageComponentQueryDto.builder().idList(new ArrayList<>(componentIdSet)).build());
//                if (CollUtil.isNotEmpty(componentList)) {
//                    componentMap = componentList.stream().collect(Collectors.toMap(CodePageComponent::getId, Function.identity()));
//                }
//            }
//
//            for (LowerCodePageViewDto lowerCodePageViewDto : pageViewDtoList) {
//                CodeInterface codeInterface = interfaceMap.get(lowerCodePageViewDto.getInterfaceId());
//                if (codeInterface != null) {
//                    //填充接口地址
//                    if (StrUtil.isNotBlank(lowerCodePageViewDto.getCommonInterfaceType())) {
//                        if (CommonInterfaceType.TABLE.getCode().equals(lowerCodePageViewDto.getCommonInterfaceType()) ||
//                                CommonInterfaceType.FORM_DETAIL.getCode().equals(lowerCodePageViewDto.getCommonInterfaceType())) {
//                            lowerCodePageViewDto.setConfigUrl(StrUtil.format(codeInterface.getUrl(), lowerCodePageViewDto.getId()));
//                        } else if (CommonInterfaceType.FORM_INSERT.getCode().equals(lowerCodePageViewDto.getCommonInterfaceType()) ||
//                                CommonInterfaceType.FORM_UPDATE.getCode().equals(lowerCodePageViewDto.getCommonInterfaceType())) {
//                            lowerCodePageViewDto.setConfigUrl(StrUtil.format(codeInterface.getUrl(), lowerCodePageViewDto.getId(), lowerCodePageViewDto.getCommonInterfaceType()));
//                        } else {
//                            lowerCodePageViewDto.setConfigUrl(codeInterface.getUrl());
//                        }
//                    } else {
//                        lowerCodePageViewDto.setConfigUrl(codeInterface.getUrl());
//                    }
//
//                }
//                //填充组件
//                if (CollUtil.isNotEmpty(componentMap)) {
//                    CodePageComponent codePageComponent = componentMap.get(lowerCodePageViewDto.getComponentId());
//                    if (codePageComponent != null) {
//                        lowerCodePageViewDto.setComponent(codePageComponent.getComponentKey());
//                    }
//                }
//            }
//        }
    }


}

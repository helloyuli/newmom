package com.cnatii.mom.lower.service.impl;

import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
import com.cnatii.mom.lower.biz.LowerCodePageButtonBiz;
import com.cnatii.mom.lower.biz.LowerCodeTemplateBiz;
import com.cnatii.mom.lower.entity.CodePageButton;
import com.cnatii.mom.lower.mapper.LowerCodePageButtonMapper;
import com.cnatii.mom.lower.service.LowerCodePageButtonService;
import com.cnatii.mom.lower.service.LowerCodePageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 页面按钮表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@Service
public class LowerCodePageButtonServiceImpl implements LowerCodePageButtonService {


    private final LowerCodePageButtonBiz buttonBiz;

    private final LowerCodeTemplateBiz templateBiz;

    private final LowerCodeCommonLogic lowerCodeCommonLogic;

    private final LowerCodePageService lowerCodePageService;

    @Autowired
    public LowerCodePageButtonServiceImpl(LowerCodePageButtonBiz buttonBiz, LowerCodeTemplateBiz templateBiz, LowerCodeCommonLogic lowerCodeCommonLogic, LowerCodePageService lowerCodePageService) {
        this.buttonBiz = buttonBiz;
        this.templateBiz = templateBiz;
        this.lowerCodeCommonLogic = lowerCodeCommonLogic;
        this.lowerCodePageService = lowerCodePageService;
    }

    /**
     * 查询按钮列表，并进行数据整理     实现类
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageButtonViewDto}>
     */
    @Override
    public List<LowerCodePageButtonViewDto> queryButtonList(LowerCodePageButtonQueryDto queryDto) {

        List<CodePageButton> codePageButtons = buttonBiz.queryList(queryDto);

        List<LowerCodePageButtonViewDto> buttonDtoList = LowerCodePageButtonMapper.INSTANCE.entityList2ViewDtoList(codePageButtons);

        return initListResult(buttonDtoList);
    }


    /**
     * 初始化列表查询结果
     *
     * @param buttonDtoList 按钮dto列表
     */
    private List<LowerCodePageButtonViewDto> initListResult(List<LowerCodePageButtonViewDto> buttonDtoList) {
//        if (CollUtil.isNotEmpty(buttonDtoList)) {
//            //1.区分多少页面是直接调用它的API，多少页面是直接跳转的页面
//            //调用API列表
//            List<String> interfaceIdList = new ArrayList<>();
//            //页面主键列表
//            List<String> pageIdList = new ArrayList<>();
//            //模板主键列表
//            List<String> templateIdList = new ArrayList<>();
//            //获取参数
//            for (LowerCodePageButtonViewDto lowerCodePageButtonViewDto : buttonDtoList) {
//                if (TargetType.API.getCode().equals(lowerCodePageButtonViewDto.getTargetType())) {
//                    interfaceIdList.add(lowerCodePageButtonViewDto.getInterfaceId());
//                }
//                if (TargetType.PAGE.getCode().equals(lowerCodePageButtonViewDto.getTargetType())) {
//                    pageIdList.add(lowerCodePageButtonViewDto.getPageId());
//                }
//                if (StrUtil.isNotBlank(lowerCodePageButtonViewDto.getTemplateId())) {
//                    templateIdList.add(lowerCodePageButtonViewDto.getTemplateId());
//                }
//            }
//
//            //获取API的键值对，实现逻辑写入了公共方法
//            Map<String, CodeInterface> interfaceMap = lowerCodeCommonLogic.getInterfaceMap(interfaceIdList);
//
//            //获取页面的键值对
//            Map<String, LowerCodePageViewDto> pageViewDtoMap = null;
//            if (CollUtil.isNotEmpty(pageIdList)) {
//                List<LowerCodePageViewDto> lowerCodePageViewDtoList = lowerCodePageService.queryPageList(LowerCodePageQueryDto.builder().idList(pageIdList).build());
//                if (CollUtil.isNotEmpty(lowerCodePageViewDtoList)) {
//                    pageViewDtoMap = lowerCodePageViewDtoList.stream().collect(Collectors.toMap(LowerCodePageViewDto::getId, Function.identity()));
//                }
//            }
//
//            //获取模板的键值对
//            Map<String, CodeTemplate> templateMap = null;
//            if (CollUtil.isNotEmpty(templateIdList)) {
//                List<CodeTemplate> templateList = templateBiz.queryList(LowerCodeTemplateQueryDto.builder().idList(templateIdList).build());
//                if (CollUtil.isNotEmpty(templateList)) {
//                    templateMap = templateList.stream().collect(Collectors.toMap(CodeTemplate::getId, Function.identity()));
//                }
//            }
//
//            //如果存在子页面按钮，需要将子页面按钮赋值，并根据父ID的主键拆分成map
//            List<LowerCodePageButtonViewDto> sonPageList = buttonDtoList.stream().filter(i -> ButtonType.SON_PAGE_BUTTON.getCode().equals(i.getButtonType())).toList();
//            Map<String, List<LowerCodePageButtonViewDto>> sonPageMap = null;
//            if (CollUtil.isNotEmpty(sonPageList)) {
//                for (LowerCodePageButtonViewDto viewDto : sonPageList) {
//                    if (CollUtil.isNotEmpty(interfaceMap)) {
//                        if (TargetType.API.getCode().equals(viewDto.getTargetType())) {
//                            if (StrUtil.isNotBlank(viewDto.getInterfaceId())) {
//                                CodeInterface codeInterface = interfaceMap.get(viewDto.getInterfaceId());
//                                if (codeInterface != null) {
//                                    viewDto.setUrl(codeInterface.getUrl());
//                                }
//                            }
//                        }
//                    }
//                }
//                sonPageMap = sonPageList.stream().collect(Collectors.groupingBy(LowerCodePageButtonViewDto::getParentButtonId));
//            }
//
//            buttonDtoList = buttonDtoList.stream().filter(i -> !ButtonType.SON_PAGE_BUTTON.getCode().equals(i.getButtonType())).toList();
//
//            for (LowerCodePageButtonViewDto dto : buttonDtoList) {
//                //获取每个按钮调用的API，因为根据按钮类型的不同，API写入的未知也是不同的，所以这里先用一个中间变量承接这个API
//                String url = "";
//                if (CollUtil.isNotEmpty(interfaceMap)) {
//                    if (TargetType.API.getCode().equals(dto.getTargetType())) {
//                        if (StrUtil.isNotBlank(dto.getInterfaceId())) {
//                            CodeInterface codeInterface = interfaceMap.get(dto.getInterfaceId());
//                            if (codeInterface != null) {
//                                url = codeInterface.getUrl();
//                            }
//                        }
//                    }
//                }
//                if (CollUtil.isNotEmpty(pageViewDtoMap)) {
//                    if (TargetType.PAGE.getCode().equals(dto.getTargetType())) {
//                        if (StrUtil.isNotBlank(dto.getPageId())) {
//                            LowerCodePageViewDto lowerCodePageViewDto = pageViewDtoMap.get(dto.getPageId());
//                            if (lowerCodePageViewDto != null) {
//                                url = lowerCodePageViewDto.getConfigUrl();
//                            }
//                        }
//                    }
//                }
//                //弹框表格
//                if (ButtonFunType.PAGE_MODAL_TABLE.getCode().equals(dto.getFunType()) || ButtonFunType.PAGE_MODAL.getCode().equals(dto.getFunType())) {
//                    JSONObject rootObj = JSONUtil.createObj();
//                    rootObj.set("title", dto.getTitle());
//                    rootObj.set("url", url);
//                    if (ButtonFunType.PAGE_MODAL_TABLE.getCode().equals(dto.getFunType())) {
//                        if (CollUtil.isNotEmpty(sonPageMap)) {
//                            List<LowerCodePageButtonViewDto> buttonViewDtoList = sonPageMap.get(dto.getPageId());
//                            if (CollUtil.isNotEmpty(buttonViewDtoList)) {
//                                rootObj.set("buttonsConfig", buttonViewDtoList);
//                            }
//                        }
//                    }
//                    dto.setModalConfig(rootObj);
//                } else if (ButtonFunType.PAGE_EXPORT.getCode().equals(dto.getFunType())) {
//                    JSONObject rootObj = JSONUtil.createObj();
//                    rootObj.set("title", dto.getTitle());
//                    if (CollUtil.isNotEmpty(templateMap)) {
//                        CodeTemplate codeTemplate = templateMap.get(dto.getTemplateId());
//                        if (codeTemplate != null) {
//                            rootObj.set("downloadUrl", codeTemplate.getTemplateUrl());
//                        }
//                    }
//                    dto.setModalConfig(rootObj);
//                    dto.setUrl(url);
//                } else {
//                    dto.setUrl(url);
//                }
//
//
//            }
//        }
        return buttonDtoList;
    }
}

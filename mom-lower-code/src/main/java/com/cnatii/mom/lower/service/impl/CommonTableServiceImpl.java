package com.cnatii.mom.lower.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.enums.lower.ButtonType;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageHeaderQueryDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageSearchQueryDto;
import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.*;
import com.cnatii.mom.lower.biz.LowerCodePageHeaderBiz;
import com.cnatii.mom.lower.entity.CodePageHeader;
import com.cnatii.mom.lower.mapper.LowerCodePageHeaderMapper;
import com.cnatii.mom.lower.service.CommonTableService;
import com.cnatii.mom.lower.service.LowerCodePageButtonService;
import com.cnatii.mom.lower.service.LowerCodePageSearchService;
import com.cnatii.mom.lower.service.LowerCodePageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公共逻辑表格逻辑实现类
 *
 * @author WangY
 * @date 2023/08/31
 */
@Service
public class CommonTableServiceImpl implements CommonTableService {

    private final LowerCodePageSearchService searchService;

    private final LowerCodePageHeaderBiz headerBiz;

    private final LowerCodePageButtonService buttonService;

    private final LowerCodePageService pageService;

    @Autowired
    public CommonTableServiceImpl(LowerCodePageSearchService searchService, LowerCodePageHeaderBiz headerBiz, LowerCodePageButtonService buttonService, LowerCodePageService pageService) {
        this.searchService = searchService;
        this.headerBiz = headerBiz;
        this.buttonService = buttonService;
        this.pageService = pageService;
    }


    /**
     * 公共表格-表头渲染实现类
     *
     * @param queryCommonTableDto 查询公共表dto
     * @return {@link ViewCommonTableDto}
     */
    @Override
    public ViewCommonTableDto initTable(QueryCommonTableDto queryCommonTableDto) {
        String pageId = queryCommonTableDto.getTableId();
        ViewCommonTableDto returnDto = new ViewCommonTableDto();

        //页面按钮，和行内按钮
        List<LowerCodePageButtonViewDto> buttonViewDtoList = buttonService.queryButtonList(LowerCodePageButtonQueryDto.builder().pageId(pageId).build());

        //页面按钮
        if (CollUtil.isNotEmpty(buttonViewDtoList)) {
            List<LowerCodePageButtonViewDto> pageButtonList = buttonViewDtoList.stream().filter(i -> ButtonType.PAGE_BUTTON.getCode().equals(i.getButtonType())).toList();
            returnDto.setButtonArea(pageButtonList);
        }
        //页面查询条件
        List<LowerCodePageSearchViewDto> viewDtoList = searchService.querySearchList(LowerCodePageSearchQueryDto.builder().pageId(pageId).build());
        returnDto.setSearchArea(viewDtoList);

        //页面设置
        JSONObject rootObj = JSONUtil.createObj();
        //页面设置写入行内按钮
        if (CollUtil.isNotEmpty(buttonViewDtoList)) {
            List<LowerCodePageButtonViewDto> rowButtonList = buttonViewDtoList.stream().filter(i -> ButtonType.ROW_BUTTON.getCode().equals(i.getButtonType())).toList();
            rootObj.set("buttonsConfig", rowButtonList);
        }
        //页面设置写入表头
        List<CodePageHeader> codePageHeaders = headerBiz.queryList(LowerCodePageHeaderQueryDto.builder().pageId(pageId).build());
        if (CollUtil.isNotEmpty(codePageHeaders)) {
            rootObj.set("columns", codePageHeaders);
        }

        returnDto.setTableConfig(rootObj);

        return returnDto;
    }

    @Override
    public ViewCommonListDto listTable(QueryCommonTableDto queryCommonTableDto) {
        String pageId = queryCommonTableDto.getTableId();

        //页面信息
        LowerCodePageViewDto pageViewDto = pageService.queryPageById(pageId);

        //表头信息
        List<CodePageHeader> codePageHeaderList = headerBiz.queryList(LowerCodePageHeaderQueryDto.builder().pageId(pageId).build());
        queryCommonTableDto.setHeaderList(LowerCodePageHeaderMapper.INSTANCE.entityList2ViewDtoList(codePageHeaderList));

        return null;
    }
}

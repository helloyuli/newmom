package com.cnatii.mom.lower.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.enums.lower.SearchLinkType;
import com.cnatii.mom.common.enums.lower.SearchValueType;
import com.cnatii.mom.common.enums.result.EnumModel;
import com.cnatii.mom.common.enums.result.EnumParam;
import com.cnatii.mom.common.enums.util.EnumUtil;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageSearchQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageSearchViewDto;
import com.cnatii.mom.lower.biz.LowerCodePageSearchBiz;
import com.cnatii.mom.lower.entity.CodeInterface;
import com.cnatii.mom.lower.entity.CodePageSearch;
import com.cnatii.mom.lower.mapper.LowerCodePageSearchMapper;
import com.cnatii.mom.lower.service.LowerCodePageSearchService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 页面选项表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Slf4j
@Service
public class LowerCodePageSearchServiceImpl implements LowerCodePageSearchService {

    private final LowerCodePageSearchBiz searchBiz;

    private final LowerCodeCommonLogic lowerCodeCommonLogic;

    @Autowired
    public LowerCodePageSearchServiceImpl(LowerCodePageSearchBiz searchBiz, LowerCodeCommonLogic lowerCodeCommonLogic) {
        this.searchBiz = searchBiz;
        this.lowerCodeCommonLogic = lowerCodeCommonLogic;
    }


    /**
     * 查询选项列表结果，并根据相应的规则整理数据    实现类
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageSearchViewDto}>
     */
    @Override
    public List<LowerCodePageSearchViewDto> querySearchList(LowerCodePageSearchQueryDto queryDto) {

        List<CodePageSearch> codePageSearches = searchBiz.queryList(queryDto);

        if (CollUtil.isNotEmpty(codePageSearches)) {
            return null;
        }
        List<LowerCodePageSearchViewDto> viewDtoList = LowerCodePageSearchMapper.INSTANCE.entityList2ViewDtoList(codePageSearches);

        initListResult(viewDtoList);

        return viewDtoList;
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<LowerCodePageSearchViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

            //获得接口键值对
            List<String> interfaceIdList = viewDtoList.stream().map(LowerCodePageSearchViewDto::getInterfaceId).filter(StrUtil::isNotBlank).toList();
            Map<String, CodeInterface> interfaceMap = lowerCodeCommonLogic.getInterfaceMap(interfaceIdList);


            for (LowerCodePageSearchViewDto viewDto : viewDtoList) {
                //选项属性赋值
                JSONObject rootObj = this.getRootJsonObj(viewDto.getFieldPropsStr());
                rootObj.set("placeholder", viewDto.getPlaceholder());
                //判断是否存在加载码表的动作
                if (viewDto.getLinkType() != null) {
                    if (SearchLinkType.INTERFACES.getCode().equals(viewDto.getLinkType())) {
                        if (CollUtil.isNotEmpty(interfaceMap) && StrUtil.isNotBlank(viewDto.getInterfaceId())) {
                            CodeInterface codeInterface = interfaceMap.get(viewDto.getInterfaceId());
                            if (codeInterface != null) {
                                rootObj.set("url", codeInterface.getUrl());
                            }
                        }
                    }
                    if (SearchLinkType.ENUMS.getCode().equals(viewDto.getLinkType())) {
                        if (StrUtil.isNotBlank(viewDto.getEnumCode())) {
                            String[] split = viewDto.getEnumCode().split(",");
                            List<EnumModel> enumModelList = EnumUtil.getByName(new EnumParam(split[0], split[1]));
                            JSONArray jsonArray = JSONUtil.parseArray(enumModelList);
                            rootObj.set("option", jsonArray);
                        }
                    }
                }


                viewDto.setFieldProps(rootObj);

                //规则对象赋值
                JSONObject ruleObj = JSONUtil.createObj();
                ruleObj.set("required", viewDto.getRequired());
                if (SearchValueType.UPLOAD.getCode().equals(viewDto.getValueType())) {
                    ruleObj.set("message", viewDto.getRequiredMsg());
                }
                JSONArray ruleArray = JSONUtil.createArray();
                ruleArray.add(ruleObj);
                viewDto.setRules(ruleArray);

                //关联对象转换
                if (StrUtil.isBlank(viewDto.getDependenciesStr())) {
                    if (viewDto.getDependenciesStr().contains(",")) {
                        viewDto.setDependencies(Arrays.stream(viewDto.getDependenciesStr().split(",")).toList());
                    } else {
                        viewDto.setDependencies(CollUtil.newArrayList(viewDto.getDependenciesStr()));
                    }

                }
            }

        }
    }

    /**
     * 获取根节点公共方法
     *
     * @param rootStr 根str
     * @return {@link JSONObject}
     */
    private JSONObject getRootJsonObj(String rootStr) {
        JSONObject rootObj;
        if (StrUtil.isBlank(rootStr)) {
            rootObj = JSONUtil.createObj();
        } else {
            rootObj = JSONUtil.parseObj(rootStr);
        }

        return rootObj;
    }

}

package com.cnatii.mom.common.entity.util;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.enums.common.SortFlag;

import java.sql.Struct;
import java.util.ArrayList;
import java.util.List;

/**
 * 排序工具类
 *
 * @author WangY
 * @date 2023/10/25
 */
public class SortUtil {


    /**
     * 解析排序字符串为排序列表
     *
     * @param sortStr 排序str
     * @return {@link List}<{@link CommonSortDto}>
     */
    public static List<CommonSortDto> resolveSortList(String sortStr){
        if (StrUtil.isBlank(sortStr)) {
            return null;
        }
        List<CommonSortDto> sortList = new ArrayList<>();
        if (sortStr.contains(",")) {
            for (String tmpSort : sortStr.split(",")) {
                sortList.add(getCommonSortDto(tmpSort));
            }
        }else {
            sortList.add(getCommonSortDto(sortStr));
        }
        return sortList;
    }

    private static CommonSortDto getCommonSortDto(String tmpSort) {
        CommonSortDto sortDto = new CommonSortDto();
        if (tmpSort.contains(SortFlag.ASC.getAscFlag())) {
            sortDto.setAscFlag(Boolean.TRUE);
        } else if (tmpSort.contains(SortFlag.DESC.getAscFlag())) {
            sortDto.setAscFlag(Boolean.FALSE);
        }else {
            sortDto.setAscFlag(Boolean.TRUE);
        }
        sortDto.setSortStr(convertToSnakeCase(tmpSort.substring(1)));
        return sortDto;
    }


    /**
     * 驼峰格式转换为下划线格式
     *
     * @param camelCase 骆驼风格
     * @return {@link String}
     */
    public static String convertToSnakeCase(String camelCase) {
        String regex = "([a-z])([A-Z]+)";
        String replacement = "$1_$2";
        return camelCase.replaceAll(regex, replacement).toLowerCase();
    }


}

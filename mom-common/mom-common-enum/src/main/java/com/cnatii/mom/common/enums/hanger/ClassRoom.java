package com.cnatii.mom.common.enums.hanger;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Description: 产线分组
 * @Author: sxm
 * @Date: 2024/4/7 16:24
 */
@Getter
@AllArgsConstructor
public enum ClassRoom {
    /**
     * 产线分组
     */
    A(1,"生产A区", Arrays.asList("1728672084166332417", "1728672213212483586", "1728672317457715202", "1728672521011482626", "1728672660153323521")),
    B(2,"生产B区", Arrays.asList("1728672760552378370", "1728672857931534338", "1728672941050056705", "1728673034226520065", "1728673156339486722")),
    C(3,"生产C区", Arrays.asList("1728673244008828930", "1728673336501620737", "1728673501522317314", "1728673669453930498", "1728673821883326466", "1728673929651773441"));

    /**
     * code
     */
    private final Integer code;

    /**
     * name
     */
    private final String name;

    /**
     * 产线id集合
     */
    private final List<String> lineIdList;

    /**
     * 根据code获取产线id集合
     *
     * @param code 产线code
     * @return 产线id集合
     */
    public static List<String> getLineIdListByCode(Integer code) {
        for (ClassRoom line : ClassRoom.values()) {
            if (line.getCode().equals(code)) {
                return line.lineIdList;
            }
        }
        return null;
    }

    /**
     * 获取所有产线id集合
     *
     * @return 所有产线id集合
     */
    public static List<String> getAllLineId() {
        return ClassRoom.getLineIdList();
    }

    /**
     * 根据code集合获取产线id集合
     *
     * @param code 产线code集合
     * @return 产线id集合
     */
    public static List<String> getLineIdListByCodeList(List<Integer> code) {
        List<String> LineIdList = new ArrayList<>();
        for (ClassRoom line : ClassRoom.values()) {
            if (code.contains(line.getCode())) {
                LineIdList.addAll(line.lineIdList);
            }
        }
        return LineIdList;
    }


    /**
     * Gets line id list by code list.
     *
     * @return the line id list by code list
     */
    public static List<String> getLineIdList() {
        List<String> LineIdList = new ArrayList<>();
        for (ClassRoom line : ClassRoom.values()) {
            LineIdList.addAll(line.lineIdList);
        }
        return LineIdList;
    }


    /**
     * 根据产线id获取产线名称
     *
     * @param lineId 产线id
     * @return 产线名称
     */
    public static String getClassRoomByLineId(String lineId) {
        for (ClassRoom line : ClassRoom.values()) {
            if (line.getLineIdList().contains(lineId)) {
                return line.name;
            }
        }
        return null;
    }

    public static Integer getClassRoomCodeByLineId(String lineId) {
        for (ClassRoom line : ClassRoom.values()) {
            if (line.getLineIdList().contains(lineId)) {
                return line.code;
            }
        }
        return null;
    }
}

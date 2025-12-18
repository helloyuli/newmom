package com.cnatii.mom.common.hanger.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * @Description: 品质管理报表VO
 * @Author: sxm
 * @Date: 2024/4/12 13:20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OverhaulFlawAssistQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * @Description: 日期
     * @Author: sxm
     * @Date: 2024/7/19 10:19
     */
    private LocalDate day;
    /**
     * @Description: 月份
     * @Author: sxm
     * @Date: 2024/8/1 17:54
     */
    private LocalDate month;
    /**
     * @Description: 排序(排名默认倒叙) 1：倒序 2：升序
     * @Author: sxm
     * @Date: 2024/8/1 17:54
     */
    private Integer sort;
    /**
     * @Description: 课室编码集合
     * @Author: sxm
     * @Date: 2024/7/19 10:19
     */
    private List<Integer> classRoomCodeList;
    /**
     * @Description: 课室编码
     * @Author: sxm
     * @Date: 2024/8/8 14:34
     */
    private Integer classRoomCode;
    /**
     * @Description: 班组主键
     * @Author: sxm
     * @Date: 2024/7/19 10:19
     */
    private String lineId;

    /**
     * 线路名称
     */
    private String lineName;

    /**
     * @Description: 检修类型
     * @Author: sxm
     * @Date: 2024/7/30 11:10
     */
    private Integer overhaulType;


    /**
     * 产线主键列表
     * */
    private List<String> lineIdList;
}
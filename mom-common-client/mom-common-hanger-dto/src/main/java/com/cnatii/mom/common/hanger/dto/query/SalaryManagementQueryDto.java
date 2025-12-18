package com.cnatii.mom.common.hanger.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/** 
* @Description: 件资管理报表VO
* @Author: sxm
* @Date: 2024/4/12 13:20
*/
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SalaryManagementQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 班组
     */
    private List<Integer> classRoomList;

    /**
     * 线别
     */
    private List<String> lineIdList;

    /**
     * 工号
     */
    private List<String> userIdList;

    /**
     * 报表类型
     */
    private Integer repostType;

    /**
     * 查询类型
     */
    private Integer queryType;

    /**
     * 用户id
     */
    private String userId;

    /**
     * 天
     */
    private LocalDate day;

    /**
     * code
     */
    private String modelCode;
}

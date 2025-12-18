package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @description: 获取物料主数据-请求参数
 * @author: zhuangwj
 * @date: 2023/10/19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdSapGetMaterialParam {

    /**
     * 当前页
     */
    @JSONField(name = "CURRENT_PAGE")
    private Integer currentPage;

    /**
     * 分页大小
     */
    @JSONField(name = "PAGE_SIZE")
    private Integer pageSize;

    /**
     * 是否全量
     */
    @JSONField(name = "IS_TOTAL")
    private String isTotal;

    /**
     * 开始日期
     */
    @JSONField(name = "BEGDATE")
    private String begDate;

    /**
     * 结束日期
     */
    @JSONField(name = "ENDDATE")
    private String endDate;
}

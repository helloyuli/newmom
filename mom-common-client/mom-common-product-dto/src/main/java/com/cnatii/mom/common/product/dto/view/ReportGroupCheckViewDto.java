package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 总检报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportGroupCheckViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;
    /**
     * 款号
     */
    private String modelCode;               // 款号
    /**
     * 颜色
     */
    private String color;                   // 颜色
    /**
     * 工序名称
     */
    private String processLibName;          // 工序名称
    /**
     * 工序代码
     */
    private String processLibCode;          // 工序代码
    /**
     * 组检总数
     */
    private Integer groupCount;             // 组检总数
    /**
     * 总检已报数
     */
    private Integer totalCheckCount;        // 总检已报数
    /**
     * 剩余可报数
     */
    private Integer remainingCount;         // 剩余可报数
    /**
     * 各尺码报工情况
     */
    private List<SizeCount> sizeCounts;     // 各尺码报工情况
    /**
     * 数量
     */
    @Data
    public static class SizeCount {
        private String size;
        private Integer groupCount;
        private Integer totalCheckCount;
        private Integer remainingCount;
        private Boolean selected = false;
        // 剩余数量
        public SizeCount(String size, Integer groupCount, Integer totalCheckCount, Integer remainingCount) {
            this.size = size;
            this.groupCount = groupCount;
            this.totalCheckCount = totalCheckCount;
            this.remainingCount = remainingCount;
        }
    }

}

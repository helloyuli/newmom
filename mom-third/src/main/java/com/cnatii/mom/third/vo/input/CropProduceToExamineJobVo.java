package com.cnatii.mom.third.vo.input;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropProduceToExamineJobVo {

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 工段code
     */
    private String workshopNo;


    /**
     * 工段ID
     */
    private String workshopId;


}

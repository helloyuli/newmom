package com.cnatii.mom.common.product.dto.view.other;

import lombok.Data;

import java.util.List;

/**
 * 款式条件项VO
 * @author
 */
@Data
public class ModelConditionDto {
    /**
     * 季度
     */
   private List<CommonSelectDto> quarlist;
    /**
     * 阶段
     */
   private List<CommonSelectDto> staglist;
    /**
     * 款式品类
     */
   private List<CommonSelectDto> classlist;
    /**
     * 部位代码
     */
   private List<CommonSelectDto> partlist;
}

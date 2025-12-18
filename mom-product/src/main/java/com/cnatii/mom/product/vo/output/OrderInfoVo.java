package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName OrderInfoVo
 * @Description
 * @Author fyname
 * @Date 2023-09-25 14:23
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Schema(description = "订单信息列表动态")
public class OrderInfoVo {

    //货号+颜色组装
    private String title;
    //货号
    private String articleNo;

    /**
     * 车间类型(1-户外车间  2-大货车间)
     */
    private Integer workshopType;

    /**
     * 车间类型(1-户外车间  2-大货车间)
     */
    private String workshopTypeName;

    private List<Header> columns;

    private List<DataSource> dataSource;

}

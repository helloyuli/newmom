package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


/**
 * 类名称：$CLASSNAME$
 * <p>
 * 描述：扫描码查询vo
 * 创建人: lifuhao
 * 创建时间: 2024/07/25 20:43:37
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "仓储公共扫码接口")
public class ScanCodeQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "二维码code")
    private String qrCode;

    @Schema(description = "类型 1-收货 2-入库 3-松布 4-出库 5-退货")
    private Integer type;

    @Schema(description = "收货单据id")
    private String deliveryId;

    @Schema(description = "入库单据id")
    private String inReceiptId;

    @Schema(description = "松布单据id")
    private String relaxClothId;

    @Schema(description = "出库单id")
    private String outReceiptId;

}

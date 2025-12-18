package com.cnatii.mom.third.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "VO")
@AllArgsConstructor
@NoArgsConstructor
public class RBMDAGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private String dm;
    private String mc;
    private String allmc;
    private String managers;
    private Integer companyId;
    private String higherHIdSt;
    private String address;
    private Integer isqy;
    private String ghdm;
    private Integer isDelete;
    private String delReason;
    private String lastUpdate;
    private String rowVersion;
    private Integer rowVer;
    private Integer rRowVer;
    private Integer rowId;


}

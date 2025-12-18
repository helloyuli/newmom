package com.cnatii.mom.third.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RBMDAQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    private String dm;
    /**
     * 精准匹配
     */
    private String eqDm;
    private String mc;
    /**
     * 精准匹配
     */
    private String eqMc;
    private String allmc;
    /**
     * 精准匹配
     */
    private String eqAllmc;
    private String managers;
    /**
     * 精准匹配
     */
    private String eqManagers;
    private Integer companyId;
    private String higherHIdSt;
    /**
     * 精准匹配
     */
    private String eqHigherHIdSt;
    private String address;
    /**
     * 精准匹配
     */
    private String eqAddress;
    private Integer isqy;
    private String ghdm;
    /**
     * 精准匹配
     */
    private String eqGhdm;
    private Integer isDelete;
    private String delReason;
    /**
     * 精准匹配
     */
    private String eqDelReason;
    private String lastUpdate;
    /**
     * 精准匹配
     */
    private String eqLastUpdate;
    private String rowVersion;
    /**
     * 精准匹配
     */
    private String eqRowVersion;
    private Integer rowVer;
    private Integer rRowVer;
    private Integer rowId;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

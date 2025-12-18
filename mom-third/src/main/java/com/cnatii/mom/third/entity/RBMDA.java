package com.cnatii.mom.third.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 部门
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(value = "Jzgz.rBMDA")
public class RBMDA implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 部门代码
     */
    private String dm;
    /**
     * 部门名称
     */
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

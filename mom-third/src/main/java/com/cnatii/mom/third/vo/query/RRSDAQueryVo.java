package com.cnatii.mom.third.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class RRSDAQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;
    private String gh;
    private String xm;
    private Integer xbID;
    private String xbname;
    private LocalDateTime csrq;
    private LocalDateTime bzrq;
    private Integer bzlbid;
    private String bzlbname;
    private Integer hfid;
    private String hfname;
    private Integer dtid;
    private String dtname;
    private String sfzh;
    private String lxdh;
    private Integer mzid;
    private String mzname;
    private Integer jgid;
    private String jgname;
    private String jtzz;
    private String yb;
    private String byyx;
    private String zy;
    private Integer xlid;
    private String xlname;
    private Integer zcid;
    private String zcname;
    private LocalDateTime bysj;
    private LocalDateTime rcrq;
    private Integer bmid;
    private String bmname;
    private String bmallname;
    private Integer zlid;
    private String zlname;
    private String xl;
    private String iskq;
    private String kqkh;
    private Integer sslbid;
    private String sslbname;
    private LocalDateTime ssrq;
    private LocalDateTime ldhtsrq;
    private LocalDateTime ldhterq;
    private LocalDateTime sbrq;
    private String by1;
    private String by2;
    private String by3;
    private String bz;
    private String llr;
    private String shr;
    private LocalDateTime deltime;
    private String deluser;
    private Boolean delete;
    private LocalDateTime lastUpdate;
    private String rowVersion;
    private transient Object rowVer;
    private transient Object rRowVer;
    private Integer rowId;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}

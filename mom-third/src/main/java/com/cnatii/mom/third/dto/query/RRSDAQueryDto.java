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
public class RRSDAQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    private String gh;
    /**
     * 精准匹配
     */
    private String eqGh;
    private String xm;
    /**
     * 精准匹配
     */
    private String eqXm;
    private Integer xbID;
    private String xbname;
    /**
     * 精准匹配
     */
    private String eqXbname;
    private LocalDateTime csrq;
    private LocalDateTime bzrq;
    private Integer bzlbid;
    private String bzlbname;
    /**
     * 精准匹配
     */
    private String eqBzlbname;
    private Integer hfid;
    private String hfname;
    /**
     * 精准匹配
     */
    private String eqHfname;
    private Integer dtid;
    private String dtname;
    /**
     * 精准匹配
     */
    private String eqDtname;
    private String sfzh;
    /**
     * 精准匹配
     */
    private String eqSfzh;
    private String lxdh;
    /**
     * 精准匹配
     */
    private String eqLxdh;
    private Integer mzid;
    private String mzname;
    /**
     * 精准匹配
     */
    private String eqMzname;
    private Integer jgid;
    private String jgname;
    /**
     * 精准匹配
     */
    private String eqJgname;
    private String jtzz;
    /**
     * 精准匹配
     */
    private String eqJtzz;
    private String yb;
    /**
     * 精准匹配
     */
    private String eqYb;
    private String byyx;
    /**
     * 精准匹配
     */
    private String eqByyx;
    private String zy;
    /**
     * 精准匹配
     */
    private String eqZy;
    private Integer xlid;
    private String xlname;
    /**
     * 精准匹配
     */
    private String eqXlname;
    private Integer zcid;
    private String zcname;
    /**
     * 精准匹配
     */
    private String eqZcname;
    private LocalDateTime bysj;
    private LocalDateTime rcrq;
    private Integer bmid;
    private String bmname;
    /**
     * 精准匹配
     */
    private String eqBmname;
    private String bmallname;
    /**
     * 精准匹配
     */
    private String eqBmallname;
    private Integer zlid;
    private String zlname;
    /**
     * 精准匹配
     */
    private String eqZlname;
    private String xl;
    /**
     * 精准匹配
     */
    private String eqXl;
    private String iskq;
    /**
     * 精准匹配
     */
    private String eqIskq;
    private String kqkh;
    /**
     * 精准匹配
     */
    private String eqKqkh;
    private Integer sslbid;
    private String sslbname;
    /**
     * 精准匹配
     */
    private String eqSslbname;
    private LocalDateTime ssrq;
    private LocalDateTime ldhtsrq;
    private LocalDateTime ldhterq;
    private LocalDateTime sbrq;
    private String by1;
    /**
     * 精准匹配
     */
    private String eqBy1;
    private String by2;
    /**
     * 精准匹配
     */
    private String eqBy2;
    private String by3;
    /**
     * 精准匹配
     */
    private String eqBy3;
    private String bz;
    /**
     * 精准匹配
     */
    private String eqBz;
    private String llr;
    /**
     * 精准匹配
     */
    private String eqLlr;
    private String shr;
    /**
     * 精准匹配
     */
    private String eqShr;
    private LocalDateTime deltime;
    private String deluser;
    /**
     * 精准匹配
     */
    private String eqDeluser;
    private Boolean delete;
    private LocalDateTime lastUpdate;
    private String rowVersion;
    /**
     * 精准匹配
     */
    private String eqRowVersion;
    private transient Object rowVer;
    private transient Object rRowVer;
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

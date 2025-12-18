package com.cnatii.mom.third.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 人员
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
@TableName(value = "Jzgz.rRSDA")
public class RRSDA implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 工号
     */
    private String gh;
    /**
     * 姓名
     */
    private String xm;
    /**
     * 性别id
     */
    private Integer xbID;
    /**
     * 性别
     */
    private String xbname;
    /**
     * 出生日期
     */
    private LocalDateTime csrq;
    /**
     * 标记日期
     */
    private LocalDateTime bzrq;
    /**
     * 标记类别id
     */
    private Integer bzlbid;
    /**
     * 标记类别
     */
    private String bzlbname;
    /**
     * 婚否id
     */
    private Integer hfid;
    /**
     * 婚否
     */
    private String hfname;
    /**
     * 党团ID
     */
    private Integer dtid;
    /**
     * 党团
     */
    private String dtname;
    /**
     * 身份证号
     */
    private String sfzh;
    /**
     * 联系方式
     */
    private String lxdh;
    /**
     * 民族id
     */
    private Integer mzid;
    /**
     * 民族
     */
    private String mzname;
    /**
     * 籍贯id
     */
    private Integer jgid;
    /**
     * 籍贯
     */
    private String jgname;
    /**
     * 家庭住址
     */
    private String jtzz;
    /**
     * 邮编
     */
    private String yb;
    /**
     * 毕业院校
     */
    private String byyx;
    /**
     * 专业
     */
    private String zy;
    /**
     * 学历id
     */
    private Integer xlid;
    /**
     * 学历
     */
    private String xlname;
    /**
     * 职称id
     */
    private Integer zcid;
    /**
     * 职称
     */
    private String zcname;
    /**
     * 毕业时间
     */
    private LocalDateTime bysj;
    /**
     * 入职日期
     */
    private LocalDateTime rcrq;
    /**
     * 部门ID
     */
    private Integer bmid;
    /**
     * 部门名称
     */
    private String bmname;
    /**
     * 部门全名
     */
    private String bmallname;
    /**
     * 职类ID
     */
    private Integer zlid;
    /**
     * 职类名称
     */
    private String zlname;
    /**
     * 薪类
     */
    private String xl;
    /**
     * 是否要考勤
     */
    private String iskq;
    /**
     * 考勤卡号
     */
    private String kqkh;
    /**
     * 宿舍类别ID
     */
    private Integer sslbid;
    /**
     * 宿舍类别
     */
    private String sslbname;
    /**
     * 住/退宿日期
     */
    private LocalDateTime ssrq;
    /**
     * 劳动合同起始日期
     */
    private LocalDateTime ldhtsrq;
    /**
     * 劳动合同终止日期
     */
    private LocalDateTime ldhterq;
    /**
     * 社保起始日期
     */
    private LocalDateTime sbrq;
    /**
     * 最后更新时间
     */
    private LocalDateTime lastUpdate;
    /**
     * 员工类别ID
     */
    private String YGLBID;

}

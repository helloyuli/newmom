package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂衣架信息
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class Carrier extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 编号
     */
    private String code;

    /**
     * 当前产线
     */
    private String currentLineId;

    /**
     * 状态(0:在途|1:在轨|2:异常)
     */
    private Integer status;

    /**
     * 当前站位
     */
    private String currentStationId;

    /**
     * 上一站
     */
    private String prevStationId;

    /**
     * 下一站
     */
    private String nextStationId;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 顺序号
     */
    private Integer sort;

    /**
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 单件流code
     */
    private String singleFlowCode;

    /**
     * 锁定状态(1:已锁定指已经绑定单件流|默认0:未锁定)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean lockStatus;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 吊挂品牌(默认:INA)(字典code)
     */
    private String hangerBrandCode;

    /**
     * 吊挂品牌(默认:INA)(字典name)
     */
    private String hangerBrandName;

    /**
     * 站位进轨id
     */
    private String stationOrbitId;

    /**
     * 进轨编号
     */
    private String inOrbitCode;

    /**
     * 下一站的进轨编号
     */
    private String nextOrbitCode;
    

    /**
     * 下一工序顺序
     */
    private Integer nextOprnSortnum;

    /**
     * 上一站轨道id
     */
    private String prevStationOrbitId;

    /**
     * 上一站轨道编号
     */
    private String prevInOrbitCode;
    
    /**
     * 任务主表id
     */
    private String hangerStorageTaskId;
    /**
     * 关联鸟勾存储站位库存id
     */
    private String birdStorageId;

    /**
     * 排序队列值
     */
    private Long trainSort;
    
    /**
     * 国家
     */
    private String countryName;
    
    /**
     * 尺码
     */
    private String singleFlowMeasures;
    
    /**
     * 组别
     */
    private String singleFlowLineName;

    /**
     * 下一个工序的code
     */
    private String nextProcessCode;

    /**
     * 人机排位id
     */
    private String rankId;

}

package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 设备类型表DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataDeviceTypeQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 设备类型主键
     */
    private String id;

    /**
     * 设备类型主键列表
     */
    private List<String> idList;

    /**
     * 类型编号
     */
    private String typeCode;
    /**
    * 精准匹配
    */
    private String  eqTypeCode;

    /**
     * 类型名称
     */
    private String typeName;
    /**
     * 线迹类型
     */
    private String stitchType;

    /**
     * 设备类型简称
     */
    private String shortName;
    /**
    * 精准匹配
    */
    private String  eqTypeName;

    /**
     * 类型名称列表
     * */
    private List<String> typeNameList;

    /**
     * 类型状态(0:关闭|1:开启)
     */
    private Boolean typeStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

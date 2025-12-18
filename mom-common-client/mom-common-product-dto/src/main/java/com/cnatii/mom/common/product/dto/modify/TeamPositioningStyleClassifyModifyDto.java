package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 班组定位VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TeamPositioningStyleClassifyModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */
    private String id;


    /**
     * 款式品类主键
     */
    private String teamPositioningId;


    /**
     * 款式品类主键
     */
    private List<String> styleClassifyIdList;


    /**
     * 季度代码
     */
    private String quarterDictionaryDetailCode;

    /**
     * 顺序
     */
    private Integer sort;

}

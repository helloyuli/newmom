package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 班组定位DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TeamPositioningStyleClassifyQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 班组定位主键
     */
    private String id;

    /**
     * 班组定位主键列表
     */
    private List<String> idList;

    /**
     * 班组定位主键
     */
    private String teamPositioningId;

    /**
     * 班组定位主键
     */
    private List<String> teamPositioningIdList;

}

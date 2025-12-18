package com.cnatii.mom.common.product.dto.view;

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
public class TeamPositioningStyleClassifyViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    private String id;

    private String teamPositioningId;

    private String key;

    private List<String> styleClassifyIdList;

    private String quarterDictionaryDetailCode;

    private Integer sort;
}

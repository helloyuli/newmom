package com.cnatii.mom.common.data.dto.view;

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
 * 跳码配置基础码表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DataJumpYardSizeHeaderDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String title;

    private String dataIndex;

    @Builder.Default
    private int width = 120;

    private String valueType;

    @Builder.Default
    private List<DataJumpYardSelectOptionDto> selectOptions = List.of();
    
}

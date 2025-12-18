package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪指令单包次打印记录DTO
 * </p>
 *
 * @author fyname
 * @since 2023-11-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormPrintViewMaxDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 大包id
     */
    private String id;

    /**
     * 小码集合
     */
    private List<InstructFormPrintViewDto>  minCodeList;

}

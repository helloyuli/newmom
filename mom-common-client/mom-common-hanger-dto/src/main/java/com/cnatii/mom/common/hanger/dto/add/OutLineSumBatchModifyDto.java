package com.cnatii.mom.common.hanger.dto.add;

import com.cnatii.mom.common.hanger.dto.modify.OutlineSumModifyDto;
import lombok.Data;

import java.util.List;

/**
 * 线外报工统计表批量修改
 *
 * @author WangY
 * @date 2025/03/22
 */
@Data
public class OutLineSumBatchModifyDto {


    /**
     * 添加列表
     */
    private List<OutlineSumAddDto> addList;


    /**
     * 修改列表
     */
    private List<OutlineSumModifyDto> modifyDtoList;
}

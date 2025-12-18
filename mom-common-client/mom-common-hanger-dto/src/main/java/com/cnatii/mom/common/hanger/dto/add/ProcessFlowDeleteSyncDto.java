package com.cnatii.mom.common.hanger.dto.add;

import lombok.Data;

/**
 * 款式工序删除出工序同步对象
 *
 * @author WangY
 * @date 2023/11/26
 */
@Data
public class ProcessFlowDeleteSyncDto {


    /**
     * 款式主键
     * */
    private String modelId;

    /**
     * 货号
     * */
    private String articleNo;

    /**
     * 工序主键
     * */
    private String processId;

}

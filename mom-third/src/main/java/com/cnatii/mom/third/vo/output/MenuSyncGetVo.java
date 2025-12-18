package com.cnatii.mom.third.vo.output;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 菜单同步响应VO
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MenuSyncGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 同步结果
     */
    private String message;

    /**
     * 同步成功的菜单数量
     */
    private Integer successCount;

    /**
     * 同步失败的菜单数量
     */
    private Integer failCount;
}





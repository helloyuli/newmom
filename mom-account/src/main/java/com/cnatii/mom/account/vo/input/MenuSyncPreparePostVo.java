package com.cnatii.mom.account.vo.input;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 菜单同步准备请求VO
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
public class MenuSyncPreparePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜单ID列表
     */
    @NotNull(message = "菜单ID列表不能为空")
    private List<String> menuIdList;
}


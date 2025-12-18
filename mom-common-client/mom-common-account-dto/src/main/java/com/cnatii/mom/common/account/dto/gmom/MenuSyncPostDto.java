package com.cnatii.mom.common.account.dto.gmom;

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
 * 菜单同步请求DTO（跨服务模型）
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
public class MenuSyncPostDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜单同步数据包列表
     */
    private List<MenuSyncDataViewDto> menuSyncDataList;
}


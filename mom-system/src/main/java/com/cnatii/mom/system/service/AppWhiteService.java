package com.cnatii.mom.system.service;

import com.cnatii.mom.system.vo.input.AppWhiteBatchPostVo;

/**
 * <p>
 * 应用接口白名单 服务类
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
public interface AppWhiteService {

    Boolean batchAdd(AppWhiteBatchPostVo appWhiteBatchPostVo);
}

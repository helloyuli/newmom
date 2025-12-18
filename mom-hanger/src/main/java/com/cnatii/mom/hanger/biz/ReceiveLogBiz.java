package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.hanger.entity.ReceiveLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 领裁日志 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
public interface ReceiveLogBiz extends IService<ReceiveLog> {


    /**
     * 获取领裁数量 货号集合
     *
     * @param lineId        产线id
     * @param articleNoList 货号集合
     * @return {@link Integer }
     * @author lifuhao
     * @date 2024/10/29 15:54:21
     */
    Integer queryArticleNoListSum(@Param("lineId") String lineId, @Param("articleNoList") List<String> articleNoList);
}

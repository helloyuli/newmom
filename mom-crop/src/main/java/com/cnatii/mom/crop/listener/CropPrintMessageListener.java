package com.cnatii.mom.crop.listener;

import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.constant.Constants;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.crop.service.CropInstructFormService;
import com.cnatii.mom.crop.vo.input.CropInfoPostVo;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;
import org.redisson.api.listener.MessageListener;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName CropPlanMessageListener
 * @Description 菲票打印订阅
 * @Author fyname
 * @Date 2023-11-12 15:28
 * @Version 1.0
 */
@Slf4j
@Configuration
public class CropPrintMessageListener {

    @Resource
    private RedissonClient redissonClient;

    @Resource
    private CropInstructFormService cropInstructFormService;

    @PostConstruct
    public void initListener() {

        String tp = GlobalConstants.GLOBAL_REDIS_KEY + Constants.TOPIC_CROP_PRINT;
        RTopic rTopic = redissonClient.getTopic(tp);
        rTopic.addListenerAsync(CropInfoPostVo.class, new MessageListener<CropInfoPostVo>() {
            @Override
            public void onMessage(CharSequence channel, CropInfoPostVo cropInfoPostVo) {

                log.info("监听新增下发裁剪非票打印开始");
                log.info("下发数据:{}", JSONUtil.toJsonStr(cropInfoPostVo));
                log.info("调用裁剪入参:{}", JSONUtil.toJsonStr(cropInfoPostVo));

//                boolean add = cropInstructFormService.createPrint(cropInfoPostVo);
//                if (!add) {
//                    throw new ServiceException("生成菲票失败");
//                }
                log.info("监听新增下发非票打印完成");

            }
        });
    }
}

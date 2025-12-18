package com.cnatii.mom.third.mapper;


import com.cnatii.mom.common.third.dto.dingtalk.DingTalkResp;
import com.dingtalk.api.response.OapiMessageCorpconversationAsyncsendV2Response;
import com.dingtalk.api.response.OapiMessageCorpconversationRecallResponse;
import com.dingtalk.api.response.OapiRobotSendResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * ding-talk映射器
 *
 * @author WangY
 * @date 2024/07/04
 */
@Mapper
public interface DingTalkMapper {
    DingTalkMapper INSTANCE = Mappers.getMapper(DingTalkMapper.class);

    /**
     * 异步vo2语音应答
     *
     * @param response 回答
     * @return {@link DingTalkResp }
     */
    @Mapping(source = "errcode", target = "errCode")
    @Mapping(source = "errmsg", target = "errMsg")
    DingTalkResp AsyncsendVo2DingTalkResp(OapiMessageCorpconversationAsyncsendV2Response response);

    /**
     * 机器人发送语音应答
     *
     * @param response 回答
     * @return {@link DingTalkResp }
     */
    @Mapping(source = "errcode", target = "errCode")
    @Mapping(source = "errmsg", target = "errMsg")
    DingTalkResp RobotSendVo2DingTalkResp(OapiRobotSendResponse response);


    /**
     * 恢复通话
     *
     * @param response 回答
     * @return {@link DingTalkResp }
     */
    DingTalkResp recall2DingTalkResp(OapiMessageCorpconversationRecallResponse response);
}

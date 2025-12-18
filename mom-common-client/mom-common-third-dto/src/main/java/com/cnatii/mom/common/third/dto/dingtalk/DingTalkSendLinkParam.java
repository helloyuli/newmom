package com.cnatii.mom.common.third.dto.dingtalk;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @className: DingTalkSendLinkParam
 * @description: DingTalkSendLinkParam
 * @author: zhuangwj
 * @date: 2024/3/19
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DingTalkSendLinkParam {

    /**
     * 消息标题
     */
    private String title;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 消息链接
     */
    private String url;

    /**
     * 消息图片
     */
    private String picUrl;

    /**
     * 消息接收人
     */
    private List<String> userList;

}

package com.cnatii.mom.common.third.dto.dingtalk;

import lombok.Data;

import java.util.List;

/**
 * 钉钉发送文本参数对象
 *
 * @author WangY
 * @date 2024/06/26
 */
@Data
public class DingTalkSendTextParam {


    /**
     * 正文
     */
    private String content;


    /**
     * 用户列表
     */
    private List<String> userList;
}

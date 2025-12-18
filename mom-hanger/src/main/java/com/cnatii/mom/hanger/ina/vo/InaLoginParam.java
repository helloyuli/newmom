package com.cnatii.mom.hanger.ina.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 衣拿登录实体
 * @author liyang
 */
@Data
public class InaLoginParam implements Serializable {

    private String seq;

    /**
     * 用户名
     */
    private String user_name;
    /**
     * 密码
     */
    private String password;
    /**
     * 位置编号
     */
    private String postion_code;
    /**
     * 登陆方式
     */
    private String login_type;

}

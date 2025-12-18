package com.cnatii.mom.auth.dto;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY, getterVisibility = JsonAutoDetect.Visibility.NONE)
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class AntaUserInfo implements Serializable {

    private List<String> email;
    /**
     * 旧的工号
     */
    private List<String> employeeId;
    /**
     * 登录帐号，可能是工号，手机号码，邮箱
     */
    private List<String> loginName;

    private List<String> mobilephone;

    private List<String> name;

    private List<String> preEmail;
}

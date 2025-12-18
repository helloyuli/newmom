package com.cnatii.mom.common.role.properties;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@RefreshScope
@ConfigurationProperties(prefix = "interface-role")
public class InterfaceRoleProperties {

    /**
     * 接口角色开关(true = 开启权限校验   false = 不开启权限校验) 全局
     */
    private Boolean interfaceRoleSwitch;

    /**
     * 模型列表 （开启校验的模块，基于interfaceRoleSwitch=true ,如account配置，则开启校验account来的接口）
     */
    private List<String> modelNameList;

    /**
     * 角色列表  （跳过校验的角色，基于interfaceRoleSwitch=true ,角色 = 超级管理员 访问则不权限校验）
     */
    private List<String> skipRoleNameList;


    /**
     * 客户端列表  （开启校验的客户端，基于interfaceRoleSwitch=true ,如 ：PC，过来的客户端做权限校验）
     */
    private List<String> clientNameList;

    /**
     * 接口列表（不需要权限校验的接口 列表，基于interfaceRoleSwitch=true ,只要包含不做校验，主要是gateway白名单的接口）
     */
    private List<String> skipInterfaceList;

    /**
     * 用户id列表（需要校验的用户工号列表 列表，基于interfaceRoleSwitch=true ,只要包含不做校验）
     */
    private List<String> userNoList;


}

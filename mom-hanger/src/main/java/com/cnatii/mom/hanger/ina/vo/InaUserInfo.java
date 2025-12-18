package com.cnatii.mom.hanger.ina.vo;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;


@Builder
@Data
public class InaUserInfo implements Serializable {

    private String image_url;
    private String user_name;
    private String employee_name;
    private String employee_code;
    private String job;
    private String attendanceid;

}

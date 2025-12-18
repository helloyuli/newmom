package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 下拉渲染对象
 *
 * @author WangY
 * @date 2023/10/08
 */
@Data
public class CommonSelectDto {


    private String code;

    private String name;

    private List<CommonSelectDto> children;
}

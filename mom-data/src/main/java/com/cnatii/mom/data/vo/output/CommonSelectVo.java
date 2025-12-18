package com.cnatii.mom.data.vo.output;

import lombok.Data;

import java.util.List;

/**
 * 公共下拉返回对象
 *
 * @author WangY
 * @date 2023/09/12
 */
@Data
public class CommonSelectVo {

    private String code;

    private String name;

    private List<CommonSelectVo>  children;
}

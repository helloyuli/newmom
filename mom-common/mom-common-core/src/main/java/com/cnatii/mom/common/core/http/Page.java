package com.cnatii.mom.common.core.http;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 分页信息
 *
 * @author duo.lei
 * @date 2021/9/8 16:09
 */
@Data
@Accessors(chain = true)
@Builder
public class Page implements Serializable {

    private static final long serialVersionUID = -5095930797748968146L;

    /**
     * 页码
     */
    private int index;

    /**
     * 每页大小
     */
    private int size;

    /**
     * 总数目
     */
    private long count;

    /**
     * 总页码
     */
    private long total;

    /**
     * 自定义数据
     */
    private transient Object customize;
}

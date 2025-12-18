package com.cnatii.mom.common.mybatis.core.page;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.ResultCode;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 表格分页数据对象
 *
 * @author Lion Li
 */

@Data
@NoArgsConstructor
public class TableDataInfo<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 总记录数
     */
    //  private long total;

    /**
     * 列表数据
     */
    private transient List<T> body;

    /**
     * 消息状态码
     */
    private int code;

    /**
     * 消息内容
     */
    private String msg;

    /**
     * 页码相关
     */
    private Page page;

    /**
     * 分页
     *
     * @param list  列表数据
     * @param total 总记录数
     */
    public TableDataInfo(List<T> list, long total) {
        this.body = list;
    }

    public static <T> TableDataInfo<T> build(IPage<T> page) {

        TableDataInfo<T> rspData = new TableDataInfo<>();
        rspData.setCode(ResultCode.SUCCESS.getValue());
        rspData.setMsg("查询成功");
        rspData.setBody(page.getRecords());
        //    rspData.setTotal(page.getTotal());
        Page e = Page.builder().count(page.getTotal()).index((int) page.getCurrent())
                .size((int) page.getSize()).total(page.getPages()).build();
        rspData.setPage(e);
        return rspData;
    }

    public static <T> TableDataInfo<T> build(List<T> list) {
        TableDataInfo<T> rspData = new TableDataInfo<>();
        rspData.setCode(ResultCode.SUCCESS.getValue());
        rspData.setMsg("查询成功");
        rspData.setBody(list);
        return rspData;
    }

    public static <T> TableDataInfo<T> build() {
        TableDataInfo<T> rspData = new TableDataInfo<>();
        rspData.setCode(ResultCode.SUCCESS.getValue());
        rspData.setMsg("查询成功");
        return rspData;
    }

}
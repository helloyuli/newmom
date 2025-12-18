package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @ClassName ColumnList
 * @Description
 * @Author fyname
 * @Date 2023-10-10 10:49
 * @Version 1.0
 */
@Data
@Builder
@Accessors(chain = true)
@Schema(description = "字典集合")
public class ColumnList {

    //季度
    @Schema(description = "季度")
    private List<Column> jduList;

    //阶段
    @Schema(description = "阶段")
    private List<Column> jdList;

    //品名
    @Schema(description = "品名")
    private List<Column> pmList;

    //布种
    @Schema(description = "布种")
    private List<Column> partList;

    //领料
    @Schema(description = "领料状态")
    private List<Column> llList;

    //裁剪
    @Schema(description = "裁剪状态")
    private List<Column> cjList;

    //裁剪
    @Schema(description = "拉布状态")
    private List<Column> lbList;
}

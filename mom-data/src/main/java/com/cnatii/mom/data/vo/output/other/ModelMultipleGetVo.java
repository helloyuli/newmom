package com.cnatii.mom.data.vo.output.other;

import com.cnatii.mom.data.vo.output.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.List;

/**
 * 款式综合接口返回vo
 * @author hcy
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "业务模块-款式综合接口返回vo")
public class ModelMultipleGetVo {


    @Schema(description = "款式品类集合")
    private List<CommonSelectVo> styleClassifyList;

//    @Schema(description = "品牌集合")
//    private List<CommonSelectVo>  brandList;
//
//    @Schema(description = "业务")
//    private List<CommonSelectVo> businessPieceList;
//
//    @Schema(description = "系列")
//    private List<CommonSelectVo> seriesList;
//
//    @Schema(description = "主题")
//    private List<CommonSelectVo> topicList;

    @Schema(description = "字典表数据map集合")
    private HashMap<String,List<CommonSelectVo>> dictionaryMap;
}

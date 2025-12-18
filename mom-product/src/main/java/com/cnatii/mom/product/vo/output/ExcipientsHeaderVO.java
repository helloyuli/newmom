package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;

/**
 * @ClassName ExcipientsHeaderVO
 * @Description
 * @Author fyname
 * @Date 2023-09-24 17:41
 * @Version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Schema(description = "工作指令单辅料报表表头")
public class ExcipientsHeaderVO {

    //序号
    private String id;

    //颜色
    private String color;

    //尺码
    private String measures;

    //件数
    private String quality;

    //物料名称
    private List<String> materialName;

    //规格
    private Map<String, String> specifications;

    //使用量
    private Map<String, String> userd;
}

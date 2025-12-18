package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @ClassName MapObject
 * @Description 处理前端特殊对象解析
 * @Author fyname
 * @Date 2023-10-24 18:42
 * @Version 1.0
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪查询信息VO")
public class FabricObject {

    private List<String>  idList;

    private List<CropInstructFormPostVo> cropinstructformpost;

    private LocalDate pickingTime;

}

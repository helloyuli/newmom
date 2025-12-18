package com.cnatii.mom.hanger.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.mapper.LineMapper;
import com.cnatii.mom.hanger.vo.output.LineGetVo;
import com.cnatii.mom.hanger.vo.query.LineQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 吊挂产线管理 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/line")
@Tag(name = "APP-吊挂产线管理")
public class OutLineController {

    private final LineBiz biz;

    public OutLineController(LineBiz biz) {
        this.biz = biz;
    }

    /**
     * 查询吊挂产线管理列表
     *
     * @param queryLineVo 查询吊挂产线管理vo
     * @return 吊挂产线管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂产线管理列表")
    public RestResult<List<LineGetVo>> queryList(@RequestBody @Valid LineQueryVo queryLineVo) {
        log.info("LineController#queryList,请求参数信息为queryLineVo:{}", JsonUtils.toJsonString(queryLineVo));

        //1、信息转换处理
        HangerLineQueryDto queryLineDto = LineMapper.INSTANCE.queryVo2Dto(queryLineVo);

        //2、查询处理
        List<Line> lines = biz.queryList(queryLineDto);

        if (CollUtil.isEmpty(lines)) {
            return RestResult.success(null);
        }

        //3、实体类型转换
        List<LineGetVo> getVoList = LineMapper.INSTANCE.entityList2VoList(lines);

        //4、初始化返回前端内容
        for (LineGetVo lineGetVo : getVoList) {
            if (lineGetVo.getLineStatus()) {
                lineGetVo.setLineStatusName("已启用");
            } else {
                lineGetVo.setLineStatusName("未启用");
            }
        }

        return RestResult.success(getVoList);
    }


}

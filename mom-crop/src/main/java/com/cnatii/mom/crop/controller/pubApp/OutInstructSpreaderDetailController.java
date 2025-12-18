package com.cnatii.mom.crop.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.crop.service.InstructSpreaderDetailService;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * <p>
 * 拉布详情 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/instruct-spreader-detail")
@Tag(name = "APP-拉布详情")
public class OutInstructSpreaderDetailController {
    private final InstructSpreaderDetailService instructSpreaderDetailService;

    @Autowired(required = false)
    public OutInstructSpreaderDetailController(InstructSpreaderDetailService instructSpreaderDetailService) {
        this.instructSpreaderDetailService = instructSpreaderDetailService;
    }

    /**
     * 查询拉布详情信息
     *
     * @param id 查询拉布详情信息
     * @return 查询拉布详情信息
     */
    @GetMapping({"/querySpreaderDetailInfo/{id}"})
    @Operation(summary = "根据裁剪单主键查询拉布详情历史信息")
    public RestResult<InstructSpreaderDetailVo> querySpreaderDetailInfo(@PathVariable String id) {

        InstructSpreaderDetailVo instructSpreaderDetailGetVoList = instructSpreaderDetailService.querySpreaderDetail(id);

        return RestResult.success(instructSpreaderDetailGetVoList);
    }
}

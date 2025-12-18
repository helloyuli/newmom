package com.cnatii.mom.system.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.system.dto.query.AppVersionReplaceQueryDto;
import com.cnatii.mom.system.biz.AppVersionReplaceBiz;
import com.cnatii.mom.system.entity.AppVersionReplace;
import com.cnatii.mom.system.mapper.AppVersionReplaceMapper;
import com.cnatii.mom.system.vo.output.AppVersionReplaceGetVo;
import com.cnatii.mom.system.vo.query.AppVersionReplaceQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * <p>
 * 应用版本更新表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/appVersionReplace")
@Tag(name = "APP-应用版本更新表")
public class OutAppVersionReplaceController {

    @Resource
    private AppVersionReplaceBiz biz;

    /**
     * 查询应用版本更新表详情
     *
     * @param queryVo 客户端
     * @return 应用版本更新表信息
     */
    @PostMapping({"/queryByReplace"})
    @Operation(summary = "查询应用版本更新表详情")
    public RestResult<AppVersionReplaceGetVo> queryByReplace(@RequestBody AppVersionReplaceQueryVo queryVo) {
        //转换对象
        AppVersionReplaceQueryDto queryDto = AppVersionReplaceMapper.INSTANCE.queryVo2Dto(queryVo);

        //1、查询处理
        AppVersionReplace viewAppVersionReplaceDto = biz.queryByModel(queryDto);
        if (viewAppVersionReplaceDto == null) {
            return RestResult.success(null);
        }
        AppVersionReplaceGetVo getAppVersionReplaceVo = AppVersionReplaceMapper.INSTANCE.entity2Vo(viewAppVersionReplaceDto);
        return RestResult.success(getAppVersionReplaceVo);
    }

}

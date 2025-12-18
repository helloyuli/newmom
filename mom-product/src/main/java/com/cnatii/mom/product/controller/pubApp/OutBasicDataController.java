package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.vo.output.ModelColourGroupBasicVo;
import com.cnatii.mom.product.vo.query.ModelColourGroupQueryVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 基础数据 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/basicData")
@Tag(name = "基础信息，控件使用")
public class OutBasicDataController {

    @Resource
    private ModelColourGroupBiz biz;

    /**
     * 查询款式货号
     */
    @PostMapping(value = "/queryArticleNo")
    public RestResult<List<ModelColourGroupBasicVo>> queryArticleNo(@RequestBody @Valid ModelColourGroupQueryVo queryVo) {
        if (CommonStringUtils.isEmpty(queryVo.getModelId())) {
            return RestResult.fail("参数异常，款式不存在");

        }
        List<ModelColourGroup> list = biz.list(new LambdaQueryWrapper<ModelColourGroup>()
                .eq(ModelColourGroup::getModelId, queryVo.getModelId())
                .select(ModelColourGroup::getColourArticleNo,
                        ModelColourGroup::getColourDetails,
                        ModelColourGroup::getSuit));
        if (CollUtil.isEmpty(list)) {
            return RestResult.fail("参数异常，款式不存在");
        }
        List<ModelColourGroupBasicVo> re = list.stream().map(s -> ModelColourGroupBasicVo.builder()
                .articleNo(s.getColourArticleNo())
                .color(StringUtils.isNotBlank(s.getSuit()) ? s.getColourDetails() + s.getSuit() : s.getColourDetails())
                .build()).toList();
        return RestResult.success(re);
    }
}

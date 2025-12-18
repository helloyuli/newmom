package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropArticleNoMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePostVo;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePutVo;
import com.cnatii.mom.product.vo.query.MarkerPropArticleNoMergeQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 唛架配比货号合并裁剪主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
public interface MarkerPropArticleNoMergeService {

    /**
     * 查询多色合裁货号
     *
     */
    List<CommonSelectDto> queryMergeArticleNo(MarkerPropArticleNoMergeQueryVo queryVo);

    /**
     * 保存货号合裁
     * @param postVo
     * @return
     */
    Boolean createMerge(MarkerPropArticleNoMergePostVo postVo);

    /**
     * 查询唛架货号车间
     * @param queryVo
     * @return
     */
    JSONArray queryArticleNoWorkshopType(@Valid MarkerPropArticleNoMergeQueryVo queryVo);

    /**
     * 保存裁剪车间
     * @param putVo
     * @return
     */
    boolean saveWorkshopType(MarkerPropArticleNoMergePutVo putVo);
}

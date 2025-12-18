
package com.cnatii.mom.product.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.biz.MarkerPropArticleNoMergeBiz;
import com.cnatii.mom.product.biz.MarkerPropBiz;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.entity.MarkerPropArticleNoMerge;
import com.cnatii.mom.product.mapper.MarkerPropArticleNoMergeMapper;
import com.cnatii.mom.product.mapper.MarkerPropMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * @Description:
 * @Author: sxm
 * @Date: 2024/4/26 10:40
 */
@RestController
@RequestMapping("/remote/product_marker_prop_article_no_merge")
public class MarkerPropArticleNoMergeRemote {
    @Resource
    private MarkerPropArticleNoMergeBiz markerPropArticleNoMergeBiz;

    @PostMapping("/queryList")
    List<MarkerPropArticleNoMergeViewDto> queryList(@RequestBody MarkerPropArticleNoMergeQueryDto mergeQueryDto){

        List<MarkerPropArticleNoMerge> propArticleNoMerges = markerPropArticleNoMergeBiz.queryList(mergeQueryDto);
        return MarkerPropArticleNoMergeMapper.INSTANCE.entityList2ViewDtoList(propArticleNoMerges);

    }

    @PostMapping("/queryOneModel")
    MarkerPropArticleNoMergeViewDto queryOneModel(@RequestBody MarkerPropArticleNoMergeQueryDto mergeQueryDto){
        MarkerPropArticleNoMerge propArticleNoMerge = markerPropArticleNoMergeBiz.queryByModel(mergeQueryDto);
        return MarkerPropArticleNoMergeMapper.INSTANCE.entity2ViewDto(propArticleNoMerge);
    }

}

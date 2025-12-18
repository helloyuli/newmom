package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.vo.input.ModelDispatchBatchPostVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetNewVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式信息-派工 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
public interface ModelDispatchService {

    List<ModelProcessLibGetNewVo> queryListDispatch(String modelId);

    Boolean add(ModelDispatchBatchPostVo vo);

    PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto);
}

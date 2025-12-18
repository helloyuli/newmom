package com.cnatii.mom.data.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.vo.output.CommonSelectVo;
import com.cnatii.mom.data.vo.query.DataDictionaryDetailQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 数据字典详情表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/dataDictionaryDetail")
@Tag(name = "APP-数据字典详情表")
public class OutDataDictionaryDetailController {

    private final DataDictionaryDetailBiz biz;

    @Autowired(required = false)
    public OutDataDictionaryDetailController(DataDictionaryDetailBiz biz) {
        this.biz = biz;
    }


    /**
     * 根据字典主键查询字典详情并转换为下拉框指定格式
     *
     * @param queryVo dict id
     * @return {@link RestResult}<{@link List}<{@link CommonSelectVo}>>
     */
    @PostMapping({"/common/queryByDict"})
    @Operation(summary = "根据字段主键查询字典详情并转换为下拉指定格式")
    public RestResult<List<CommonSelectVo>> querySelectDict(@RequestBody DataDictionaryDetailQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getDictionaryCode())) {
            return RestResult.success(null);
        }
        List<DictionaryDetail> viewDtoList = getDictDetail(queryVo.getDictionaryCode());

        List<CommonSelectVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DictionaryDetail detail : viewDtoList) {
                CommonSelectVo selectVo = new CommonSelectVo();
                selectVo.setCode(detail.getDictCode());
                selectVo.setName(detail.getDictName());
                returnList.add(selectVo);
            }
        }
        return RestResult.success(returnList);
    }

    /**
     * 通过字典主键获取字典详情列表
     *
     * @param dictId dict id
     * @return {@link List}<{@link DictionaryDetail}>
     */
    private List<DictionaryDetail> getDictDetail(String dictId) {
        DataDictionaryDetailQueryDto queryDataDictionaryDetailDto = new DataDictionaryDetailQueryDto();
        queryDataDictionaryDetailDto.setDictionaryCode(dictId);
        queryDataDictionaryDetailDto.setSortColumn("+dictSort");
        //3、查询处理
        return biz.queryList(queryDataDictionaryDetailDto);
    }
}

package com.cnatii.mom.hanger.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.mapper.SingleFlowMapper;
import com.cnatii.mom.hanger.service.LineService;
import com.cnatii.mom.hanger.vo.output.SingleFlowGetVo;
import com.cnatii.mom.hanger.vo.query.SingleFlowQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


/**
 * <p>
 * 描述：裁片上架单件流表 远程
 * 创建人: lifuhao
 * 创建时间: 2024/07/18 11:02:35
 */
@RestController
@Slf4j
@RequestMapping("/remote/singleFlow")
public class SingleFlowRemote {

    @Resource
    private SingleFlowBiz singleFlowBiz;

    /**
     * 查询裁片上架单件流表列表（不分页）
     *
     * @param querySingleFlowVo 查询裁片上架单件流表vo
     * @return 裁片上架单件流表列表
     */
    @PostMapping("/queryList")
    public List<HangerSingleFlowViewDto> queryList(@RequestBody @Valid HangerSingleFlowQueryDto querySingleFlowVo) {
        log.info("SingleFlowController#queryList,请求参数信息为querySingleFlowVo:{}", JsonUtils.toJsonString(querySingleFlowVo));
        //2、查询处理
        List<SingleFlow> viewDtoList = singleFlowBiz.queryList(querySingleFlowVo);
        if (CollUtil.isEmpty(viewDtoList)) {
            return new ArrayList<>();
        }
        return SingleFlowMapper.INSTANCE.entityList2ViewDtoList(viewDtoList);
    }


}

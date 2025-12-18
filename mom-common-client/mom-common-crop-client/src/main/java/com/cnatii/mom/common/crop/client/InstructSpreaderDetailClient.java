package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructSpreaderDetailClientFallback;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 拉布详情 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_spreader_detail", contextId = "InstructSpreaderDetailClient", fallback = InstructSpreaderDetailClientFallback.class)
public interface InstructSpreaderDetailClient {

    /**
     * 查询列表
     *
     * @param build 建筑
     * @return {@link List }<{@link InstructSpreaderDetailViewDto }>
     */
    @PostMapping("/queryList")
    List<InstructSpreaderDetailViewDto> queryList(@RequestBody InstructSpreaderDetailQueryDto build);

    /**
     * 更新报告状态
     *
     * @param spreaderDetailIdList 吊具详细id列表
     * @return {@link Boolean }
     */
    @PostMapping("/updateReportStatus")
    Boolean updateReportStatus(@RequestBody List<String> spreaderDetailIdList);
}

package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 品牌表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/basicInfoConfig", contextId = "DataBasicInfoConfigClient")
public interface DataBasicInfoConfigClient {

    /**
     * 按父id查询列表
     *
     * @param parentId 父id
     * @return {@link List }<{@link BasicInfoConfigDto }>
     */
    @GetMapping("/queryListByParentId")
    List<BasicInfoConfigDto> queryListByParentId(@RequestParam("tenantId") String tenantId, @RequestParam("parentId") String parentId);

    /**
     * 按父代码查询列表
     *
     * @param parentCode 父代码
     * @return {@link List }<{@link BasicInfoConfigDto }>
     */
    @GetMapping("/queryListByParentCode")
    List<BasicInfoConfigDto> queryListByParentCode(@RequestParam("tenantId") String tenantId, @RequestParam("parentCode") String parentCode);

    /**
     *
     */
    @GetMapping("/queryDataByCode")
    public BasicInfoConfigDto queryDataByCode(@RequestParam("tenantId") String tenantId, @RequestParam("code") String code);
}

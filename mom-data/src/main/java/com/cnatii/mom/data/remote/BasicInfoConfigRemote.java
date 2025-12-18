package com.cnatii.mom.data.remote;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.data.dao.BasicInfoConfigDao;
import com.cnatii.mom.data.entity.BasicInfoConfig;
import com.cnatii.mom.data.mapper.BasicInfoConfigMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 基础信息配置
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/basicInfoConfig")
public class BasicInfoConfigRemote {

    @Resource
    private BasicInfoConfigDao dao;

    /**
     *
     */
    @GetMapping("/queryListByParentId")
    public List<BasicInfoConfigDto> queryListByParentId(@RequestParam("tenantId") String tenantId, @RequestParam("parentId") String parentId) {
        List<BasicInfoConfig> entityList = dao.queryListByParentId(tenantId, parentId);
        return BasicInfoConfigMapper.INSTANCE.entityList2ViewDtoList(entityList);
    }

    /**
     *
     */
    @GetMapping("/queryListByParentCode")
    public List<BasicInfoConfigDto> queryListByParentCode(@RequestParam("tenantId") String tenantId, @RequestParam("parentCode") String parentCode) {
        List<BasicInfoConfig> entityList = dao.queryListByParentCode(tenantId, parentCode);
        return BasicInfoConfigMapper.INSTANCE.entityList2ViewDtoList(entityList);
    }

    /**
     *
     */
    @GetMapping("/queryDataByCode")
    public BasicInfoConfigDto queryDataByCode(@RequestParam("tenantId") String tenantId, @RequestParam("code") String code) {
        BasicInfoConfig entity = dao.selectOne(new LambdaQueryWrapper<BasicInfoConfig>()
                .eq(BasicInfoConfig::getTenantId, tenantId)
                .eq(BasicInfoConfig::getCode, code));
        return BasicInfoConfigMapper.INSTANCE.entity2ViewDto(entity);
    }

}

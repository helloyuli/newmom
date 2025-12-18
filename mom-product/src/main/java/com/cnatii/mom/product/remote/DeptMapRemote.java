package com.cnatii.mom.product.remote;

import com.cnatii.mom.product.biz.DeptMapBiz;
import com.cnatii.mom.common.product.dto.view.DeptMapViewDto;
import com.cnatii.mom.product.entity.DeptMap;
import com.cnatii.mom.product.mapper.DeptMapMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName DeptMapRemote
 * @Description
 * @Author zhuangwj
 * @Date 2023-10-15 11:19
 * @Version 1.0
 */

@RestController
@RequestMapping("/remote/deptMap")
public class DeptMapRemote {

    @Resource
    private DeptMapBiz deptMapBiz;

    /**
     * 查询所有款式部位信息
     *
     * @return
     */
    @GetMapping(value = "/queryALL")
    List<DeptMapViewDto> queryALL() {
        List<DeptMap> list = deptMapBiz.list();
        return DeptMapMapper.INSTANCE.entityList2ViewDtoList(list);
    }

}

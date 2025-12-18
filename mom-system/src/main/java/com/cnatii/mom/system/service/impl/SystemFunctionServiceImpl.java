package com.cnatii.mom.system.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.system.biz.SystemFunctionBiz;
import com.cnatii.mom.system.biz.SystemFunctionMenuMapBiz;
import com.cnatii.mom.system.entity.SystemFunction;
import com.cnatii.mom.system.entity.SystemFunctionMenuMap;
import com.cnatii.mom.system.mapper.SystemFunctionMapper;
import com.cnatii.mom.system.service.SystemFunctionService;
import com.cnatii.mom.system.vo.input.poi.EasyPoiSystemFunctionVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@Service
@Slf4j
public class SystemFunctionServiceImpl implements SystemFunctionService {

    @Resource
    private SystemFunctionBiz biz;
    @Resource
    private SystemFunctionMenuMapBiz menuMapBiz;

    @Override
    public Boolean delete(String id) {
        menuMapBiz.remove(new LambdaQueryWrapper<SystemFunctionMenuMap>().eq(SystemFunctionMenuMap::getFunctionId, id));
        return biz.delete(id);
    }

    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiSystemFunctionVo> importList = null;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiSystemFunctionVo.class, params);
        } catch (Exception e) {
            log.error("款式导入失败：{}", e.getMessage());
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getFunctionPath())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        List<SystemFunction> addList = new ArrayList<>();
        List<SystemFunction> updateList = new ArrayList<>();
        for (EasyPoiSystemFunctionVo data : importList) {
            data.setFunctionPath(data.getFunctionPath().replaceAll(":", "/"));
            if (!data.getFunctionPath().startsWith("/")) {
                data.setFunctionPath("/" + data.getFunctionPath());
            }
            SystemFunction one = biz.getOne(new LambdaQueryWrapper<SystemFunction>()
                    .eq(SystemFunction::getFunctionPath, data.getFunctionPath()), false);
            if (one == null) {
                one = SystemFunctionMapper.INSTANCE.easypoi2entity(data);
                one.setModuleType(one.getFunctionPath().split("/")[0]);
                addList.add(one);
            } else {
                one.setFunctionName(data.getFunctionName());
                updateList.add(one);
            }
        }
        if (!addList.isEmpty()) {
            VOUtil.fillCreateList(addList);
            biz.saveBatch(addList);
        }
        if (!updateList.isEmpty()) {
            VOUtil.fillUpdateList(updateList);
            biz.updateBatchById(updateList);
        }
    }
}

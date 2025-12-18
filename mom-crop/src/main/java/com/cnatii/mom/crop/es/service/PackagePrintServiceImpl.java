package com.cnatii.mom.crop.es.service;

import com.cnatii.mom.crop.es.dao.PackagePrintMapper;
import com.cnatii.mom.crop.es.entity.PackagePrint;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @ClassName DocumentPrintServiceImpl
 * @Description
 * @Author fyname
 * @Date 2023-11-05 10:40
 * @Version 1.0
 */

@Service
public class PackagePrintServiceImpl implements PackagePrintService {

    @Resource
    private PackagePrintMapper packagePrintMapper;


    @Override
    public Integer insertBatch(List<PackagePrint> packagePrintList) {
        return packagePrintMapper.insertBatch(packagePrintList);
    }

    @Override
    public PackagePrint selectById(String id) {
        return packagePrintMapper.selectById(id);
    }

    @Override
    public List<PackagePrint> selectBatchById(List<String> ids) {
        return packagePrintMapper.selectBatchIds(ids);
    }

    @Override
    public Integer updateBatchById(List<PackagePrint> packagePrintList) {
        return packagePrintMapper.updateBatchByIds(packagePrintList);
    }

}

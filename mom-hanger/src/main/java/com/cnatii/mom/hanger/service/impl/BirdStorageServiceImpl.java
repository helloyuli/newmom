package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.SystemUtils;
import com.cnatii.mom.common.enums.wms.Coefficient;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageDetailsQueryDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageViewDto;
import com.cnatii.mom.hanger.biz.BirdStorageBiz;
import com.cnatii.mom.hanger.biz.BirdStorageDetailsBiz;
import com.cnatii.mom.hanger.entity.BirdStorage;
import com.cnatii.mom.hanger.entity.BirdStorageDetails;
import com.cnatii.mom.hanger.mapper.BirdStorageMapper;
import com.cnatii.mom.hanger.service.BirdStorageService;
import com.cnatii.mom.hanger.vo.output.BirdStorageExportGetVo;
import com.cnatii.mom.hanger.vo.output.BirdStorageGetVo;
import com.cnatii.mom.hanger.vo.output.BirdStorageOutPutExportGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.cnatii.mom.common.mybatis.core.mapper.BaseMapperPlus.log;

/**
 * <p>
 * 鸟勾存储站位库存 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@Service
public class BirdStorageServiceImpl implements BirdStorageService {

    private final BirdStorageBiz biz;

    private final BirdStorageDetailsBiz birdStorageDetailsBiz;

    public BirdStorageServiceImpl(BirdStorageBiz biz, BirdStorageDetailsBiz birdStorageDetailsBiz) {
        this.biz = biz;
        this.birdStorageDetailsBiz = birdStorageDetailsBiz;
    }

    /**
     * 库存管理导出
     *
     * @param queryBirdStorageDto
     * @param response
     */
    @Override
    public void exportReport(BirdStorageQueryDto queryBirdStorageDto, HttpServletResponse response) {
        //导出的数据
        List<BirdStorage> birdStorages = new ArrayList<>();
        if (CollUtil.isNotEmpty(queryBirdStorageDto.getBridStorageIds())){
            birdStorages = biz.queryList(new BirdStorageQueryDto()
                    .builder()
                    .idList(queryBirdStorageDto.getBridStorageIds())
                    .build());
        }else {
            birdStorages = biz.queryList(new BirdStorageQueryDto());
        }

        PageInfo<BirdStorage> srcPageInfo = new PageInfo<>(birdStorages);

        List<BirdStorageExportGetVo> getVoList = new ArrayList<>();
        for (BirdStorage birdStorage : srcPageInfo.getList()) {
            BirdStorageExportGetVo birdStorageExportGetVo = new BirdStorageExportGetVo()
                    .builder()
                    .bridStorageSum(birdStorage.getBridStorageSum())
                    .countryName(birdStorage.getCountryName())
                    .color(birdStorage.getColor())
                    .style(birdStorage.getStyle())
                    .stationName(birdStorage.getStationName())
                    .articleNo(birdStorage.getArticleNo())
                    .lineName(birdStorage.getLineName())
                    .measures(birdStorage.getMeasures())
                    .stationCode(birdStorage.getStationCode())
                    .build();
            getVoList.add(birdStorageExportGetVo);
        }

        try {
            String path = getPath("/xls");
            //将Excel写到服务器本地
            String fileNamea = (path + "/ngcarrier.xls").toString();
            String fileName = "birdstorage.xls";
            fileName = new String(fileName.getBytes("gbk"), "iso8859-1");
            ExcelWriter excelWriter = EasyExcel.write(fileNamea).build();
            WriteSheet mainSheet = EasyExcel.writerSheet(0, "库存管理").head(BirdStorageExportGetVo.class).build();
            excelWriter.write(getVoList, mainSheet);
            excelWriter.finish();
            // 下载本地文件
            // 读到流中
            InputStream inStream = new FileInputStream(fileNamea);
            // 文件的存放路径
            // 设置输出的格式
            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            // 循环取出流中的数据
            byte[] b = new byte[100];
            int len;

            while ((len = inStream.read(b)) > 0) {
                response.getOutputStream().write(b, 0, len);
            }
            inStream.close();
        } catch (Exception e) {
            log.error("库存管理信息列表导出失败:", e);
            throw new CheckedException("库存管理信息列表导出失败");
        }
    }

    /**
     * 出入库汇总统计查询
     *
     * @param queryBirdStorageDto
     * @return
     */
    @Override
    public PageInfo<BirdStorageViewDto> queryOutPutBound(BirdStorageQueryDto queryBirdStorageDto) {

        List<BirdStorage> birdStorages = biz.queryList(queryBirdStorageDto);

        // 根据款号 + 货号 + 尺码进行分组  定义一个函数Function，该函数将元素对象映射到一个键的集合里
        Function<BirdStorage, List<Object>> compositeKey = birdStorage ->
                Arrays.asList(birdStorage.getStyle(), birdStorage.getArticleNo(), birdStorage.getMeasures());

        Map<List<Object>, List<BirdStorage>> birdStorageViewDtoMap = birdStorages
                .stream()
                .collect(Collectors.groupingBy(compositeKey, Collectors.toList()));

        List<BirdStorageViewDto> birdStorageViewDtoList = new ArrayList<>();

        // 计算库存数量
        int inventory=0;
        int putInventory=0;
        int outInventory=0;
        for (List<Object> objectList : birdStorageViewDtoMap.keySet()) {
            List<BirdStorage> birdStorageList = birdStorageViewDtoMap.get(objectList);
            // 计算库存数量
            inventory = birdStorageList.stream().mapToInt(BirdStorage::getBridStorageSum).sum();

            for (BirdStorage birdStorage : birdStorageList) {
                List<BirdStorageDetails> birdStorageDetails = birdStorageDetailsBiz
                        .queryList(new BirdStorageDetailsQueryDto().builder().birdStorageId(birdStorage.getId()).build());
            // 计算入库数量
            putInventory = birdStorageDetails.size();

            if (putInventory>inventory){
                // 计算出库数量
                outInventory = putInventory-inventory;
            }
        }
            BirdStorageViewDto birdStorageViewDto = new BirdStorageViewDto()
                    .setId(UUID.randomUUID().toString())
                    .setColor("")
                    .setStyle(StrUtil.isNotBlank(objectList.get(0).toString())?objectList.get(0).toString():"")
                    .setArticleNo(StrUtil.isNotBlank(objectList.get(1).toString())?objectList.get(1).toString():"")
                    .setMeasures(StrUtil.isNotBlank(objectList.get(2).toString())?objectList.get(2).toString():"")
                    .setInventory(inventory)
                    .setPutInventory(putInventory)
                    .setOutInventory(outInventory);

            birdStorageViewDtoList.add(birdStorageViewDto);
        }

        PageInfo<BirdStorageViewDto> srcPageInfo = new PageInfo<>(birdStorageViewDtoList);

        return srcPageInfo;
    }

    /**
     * 出入库汇总统计导出
     *
     * @param queryBirdStorageDto 请求数据
     * @param response 响应
     */
    @Override
    public void outPutBoundeExport(BirdStorageQueryDto queryBirdStorageDto, HttpServletResponse response) {

        // 查询处理
        PageInfo<BirdStorageViewDto> birdStorageViewDtoPageInfo = queryOutPutBound(queryBirdStorageDto);

        List<BirdStorageOutPutExportGetVo> getVoList = new ArrayList<>();
        if (birdStorageViewDtoPageInfo != null) {
            getVoList = BirdStorageMapper.INSTANCE.viewDtoListOutPutExport2Vo(birdStorageViewDtoPageInfo.getList());
        }

        try {
            String path = getPath("/xls");
            //将Excel写到服务器本地
            String fileNamea = (path + "/birdstorageOutPut.xls").toString();
            String fileName = "birdstorageOutPut.xls";
            fileName = new String(fileName.getBytes("gbk"), "iso8859-1");
            ExcelWriter excelWriter = EasyExcel.write(fileNamea).build();
            WriteSheet mainSheet = EasyExcel.writerSheet(0, "出入库统计").head(BirdStorageOutPutExportGetVo.class).build();
            excelWriter.write(getVoList, mainSheet);
            excelWriter.finish();
            // 下载本地文件
            // 读到流中
            InputStream inStream = new FileInputStream(fileNamea);
            // 文件的存放路径
            // 设置输出的格式
            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            // 循环取出流中的数据
            byte[] b = new byte[100];
            int len;

            while ((len = inStream.read(b)) > 0) {
                response.getOutputStream().write(b, 0, len);
            }
            inStream.close();
        } catch (Exception e) {
            log.error("出入库统计信息列表导出失败:", e);
            throw new CheckedException("出入库统计信息列表导出失败");
        }

    }


    public String getPath(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {

            path = Coefficient.WPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }

        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }

}

package com.cnatii.mom.report.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.mapper.ReceiveLogMapper;
import com.cnatii.mom.report.service.HangerReceiveSummaryService;
import com.cnatii.mom.report.service.ReceiveLogService;
import com.cnatii.mom.report.vo.input.poi.EasyReceiveLogViewDto;
import com.github.pagehelper.PageInfo;
import com.github.xiaoymin.knife4j.core.util.StrUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂产量上报汇总表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Service
@Slf4j
public class ReceiveLogServiceImpl implements ReceiveLogService {
    @Resource
    private ReceiveLogBiz receiveLogBiz;
    @Resource
    private HangerLineClient lineClient;
    @Resource
    private AccountDeptClient deptClient;
    @Resource
    private HangerReceiveSummaryService hangerReceiveSummaryService;
    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ProductModelColourGroupClient colourGroupClient;

    @Override
    public Boolean add(ReceiveLogViewDto vo) {
        vo.setId(null);
        // 1、新增处理
        ReceiveLog add = ReceiveLogMapper.INSTANCE.view2EntityDto(vo);
        checkModel(add);
        checkData(Collections.singletonList(add));
        receiveLogBiz.save(add);
        hangerReceiveSummaryService.updateReceiveCount(vo.getLineId(), vo.getLineCode(), vo.getLineName(), vo.getArticleNo());
        return true;
    }

    /**
     * 校验款式数据
     *
     * @param add 新增
     */
    private void checkModel(ReceiveLog add) {
        if (StrUtil.isBlank(add.getModelId())) {
            throw new CheckedException("请选择款式");
        }
        ModelViewDto modelViewDto = modelClient.queryById(add.getModelId());
        if (modelViewDto == null) {
            throw new CheckedException("款式不存在,检查参数款式ID");
        }

        // 查询货号信息
        ModelColourGroupViewDto colourGroupViewDto = colourGroupClient.queryModel(ModelColourGroupQueryDto.builder().modelId(add.getModelId())
                .articleNo(add.getArticleNo()).build());
        if (colourGroupViewDto == null) {
            throw new CheckedException("款式货号不存在,检查参数货号");
        }
        // 颜色信息
        add.setColor(colourGroupViewDto.getColourDetails());
    }


    @Override
    public Boolean delete(String id) {
        ReceiveLog data = receiveLogBiz.getById(id);
        if (data == null) {
            throw new CheckedException("数据不存在,检查参数ID");
        }
        if (data.getIsProduction()) {
            throw new CheckedException("已扫描生产的数据不允许删除");
        }
        receiveLogBiz.removeById(id);
        hangerReceiveSummaryService.updateReceiveCount(data.getLineId(), data.getLineCode(), data.getLineName(), data.getArticleNo());
        return true;
    }

    @Override
    public Boolean modify(ReceiveLogViewDto vo) {
        ReceiveLog data = receiveLogBiz.getById(vo.getId());
        if (data == null) {
            throw new CheckedException("数据不存在,检查参数ID");
        }
        ReceiveLog newData = ReceiveLogMapper.INSTANCE.view2EntityDto(vo);
        if (!data.getSerialNumber().equals(newData.getSerialNumber())) {
            checkData(Collections.singletonList(newData));
        }
        if (StringUtils.isEmpty(newData.getDeptName()) && StringUtils.isNotEmpty(newData.getDeptId())) {
            AccountDeptViewDto accountDeptViewDto = deptClient.queryById(AccountDeptQueryDto.builder().id(newData.getDeptId()).build());
            if (accountDeptViewDto == null) {
                throw new CheckedException("部门不存在,检查参数部门ID");
            }
            newData.setDeptName(accountDeptViewDto.getName());
            newData.setDeptCode(accountDeptViewDto.getDeptCode());
        }
        if (data.getIsProduction()) {
            newData.setIsProduction(true);
            newData.setProductionDate(data.getProductionDate());
        }
        receiveLogBiz.updateById(newData);
        hangerReceiveSummaryService.updateReceiveCount(newData.getLineId(), newData.getLineCode(), newData.getLineName(), newData.getArticleNo());
        if (!data.getLineId().equals(newData.getLineId())) {
            hangerReceiveSummaryService.updateReceiveCount(data.getLineId(), data.getLineCode(), data.getLineName(), data.getArticleNo());
        }
        return true;
    }

    @Override
    public String importData(MultipartFile file) {
        List<ReceiveLog> dataList = getImportDataList(file);
        List<HangerLineViewDto> lineList = lineClient.queryList(new HangerLineQueryDto());
        List<LineDeptViewDto> deptList = new ArrayList<>();
        //合并产线班组数据
        for (HangerLineViewDto hangerLineViewDto : lineList) {
            deptList.addAll(hangerLineViewDto.getLineDeptList());
        }
        List<ReceiveLog> addList = new ArrayList<>();
        List<ReceiveLog> updateList = new ArrayList<>();
        int skipNum = 0;
        StringBuilder sb = new StringBuilder();
        for (ReceiveLog data : dataList) {
            if (data.getNum() == null || data.getNum() < 1 || StringUtils.isEmpty(data.getLineName())) {
                throw new CheckedException("导入领裁数不可为0;产线:" + data.getLineName() + "货号:" + data.getArticleNo() + "顺序:" + data.getSerialNumber());
            }
            //获取生产的货号 todo 解决返单款得货号问题
            data.setArticleNo(getRealArticleNo(data.getArticleNo()));
            ReceiveLog oldData = receiveLogBiz.getOne(new LambdaQueryWrapper<ReceiveLog>().eq(ReceiveLog::getArticleNo, data.getArticleNo()).eq(ReceiveLog::getSerialNumber, data.getSerialNumber()));
            if (oldData != null) {
                if (oldData.getNum().equals(0)) {
                    data.setId(oldData.getId());
                    data.setIsProduction(oldData.getIsProduction());
                    data.setProductionDate(oldData.getProductionDate());
                    data.setCreator(oldData.getCreator());
                    data.setCreateName(oldData.getCreateName());
                    data.setCreateTime(oldData.getCreateTime());
                    updateList.add(data);
                } else if (!oldData.getNum().equals(data.getNum())) {
                    sb.append("货号:").append(data.getArticleNo()).append("顺序:").append(data.getSerialNumber()).append("系统数：").append(oldData.getNum()).append("导入数：").append(data.getNum()).append("数据不一致，已存在不可更改;\n");
                    skipNum++;
                } else {
                    sb.append("货号:").append(data.getArticleNo()).append("顺序:").append(data.getSerialNumber()).append("数据一致，跳过;\n");
                    skipNum++;
                }
            } else {
                data.setIsProduction(false);
                addList.add(data);
            }

            LineDeptViewDto dept = deptList.stream().filter(s -> s.getDeptName().equals(data.getLineName() + "组")).findFirst().orElse(null);
            if (dept == null) {
                dept = deptList.stream().filter(s -> s.getDeptName().equals(data.getLineName() + "-1组")).findFirst().orElse(null);
            }
            if (dept == null) {
                throw new CheckedException("导入失败，部门不存在:部门名称:" + data.getLineName() + "货号:" + data.getArticleNo() + "顺序:" + data.getSerialNumber());
            }
            data.setDeptName(dept.getDeptName());
            data.setDeptCode(dept.getDeptCode());
            data.setDeptId(dept.getDeptId());
            String hangerLineId = dept.getHangerLineId();
            HangerLineViewDto line = lineList.stream().filter(s -> s.getId().equals(hangerLineId)).findFirst().orElse(null);
            assert line != null;
            data.setLineId(line.getId());
            data.setLineCode(line.getLineCode());
            data.setLineName(line.getLineName());
        }

        if (CollUtil.isNotEmpty(addList)) {
            VOUtil.fillCreateList(addList);
            receiveLogBiz.saveBatch(addList);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            VOUtil.fillUpdateList(updateList);
            receiveLogBiz.updateBatchById(updateList);
        }

        dataList.stream().collect(Collectors.groupingBy(s -> s.getLineId() + "-" + s.getArticleNo())).forEach((k, v) -> {
            hangerReceiveSummaryService.updateReceiveCount(v.get(0).getLineId(), v.get(0).getLineCode(), v.get(0).getLineName(), v.get(0).getArticleNo());
        });
        return "导入条数：" + dataList.size() + ";新增条数:" + addList.size() + ";更新条数:" + updateList.size() + ";跳过条数:" + skipNum + ";跳过信息:\n" + sb;
    }


    private static List<ReceiveLog> getImportDataList(MultipartFile file) {
        List<EasyReceiveLogViewDto> list;
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        try {
            list = ExcelImportUtil.importExcel(fileStream, EasyReceiveLogViewDto.class, params);
            list = list.stream().filter(s -> StringUtils.isNotEmpty(s.getArticleNo())).toList();
        } catch (Exception e) {
            log.error("款式工序分析导入已存在的工序失败:{}", e.getMessage());
            throw new CheckedException("款式工序分析导入已存在的工序失败");
        }
        for (EasyReceiveLogViewDto dto : list) {
            dto.setArticleNo(dto.getArticleNo().trim());
            dto.setSerialNumber(dto.getSerialNumber().trim());
            //顺序号去除中文
            dto.setSerialNumber(dto.getSerialNumber().replaceAll("[^0-9]", ""));
            if (StringUtils.isBlank(dto.getSerialNumber())) {
                dto.setSerialNumber("0");
            }
        }
        //同货号+顺序号做数据汇总
        list = list.stream().collect(Collectors.groupingBy(s -> s.getArticleNo() + "-" + s.getSerialNumber())).entrySet().stream().map(s -> {
            EasyReceiveLogViewDto fistData = s.getValue().get(0);
            if (s.getValue().size() != 1) {
                int num = 0;
                for (EasyReceiveLogViewDto dto : s.getValue()) {
                    num = num + dto.getNum();
                }
                fistData.setNum(num);
            }
            return fistData;
        }).toList();
        Map<String, List<EasyReceiveLogViewDto>> collect = list.stream().collect(Collectors.groupingBy(s -> s.getArticleNo() + "-" + s.getSerialNumber()));
        List<List<EasyReceiveLogViewDto>> checkList = collect.values().stream().filter(s -> s.size() > 1).toList();
        if (CollUtil.isNotEmpty(checkList)) {
            StringBuilder sb = new StringBuilder();
            for (List<EasyReceiveLogViewDto> easyReceiveLogViewDtos : checkList) {
                EasyReceiveLogViewDto dto = easyReceiveLogViewDtos.get(0);
                sb.append(dto.getArticleNo()).append("-").append(dto.getSerialNumber()).append(";");
            }
            throw new CheckedException("导入数据有重复,请检查:" + sb);
        }
        return ReceiveLogMapper.INSTANCE.viewList2EntityListDto(list);
    }

    @Override
    public void export(ReceiveLogQueryDto param, HttpServletResponse response) {
        if (StringUtils.isEmpty(param.getLineId()) && StringUtils.isEmpty(param.getArticleNo()) && param.getReceiveDate() == null) {
            throw new CheckedException("导出必需要有一个查询条件");
        }
        //查询数据
        List<ReceiveLog> dataList = receiveLogBiz.queryList(param);
        if (CollUtil.isEmpty(dataList)) {
            throw new CheckedException("无数据导出");
        }
        List<EasyReceiveLogViewDto> list = BeanUtil.copyToList(dataList, EasyReceiveLogViewDto.class);
        //导出数据
        ExcelUtil.exportExcel(list, "领裁日志", EasyReceiveLogViewDto.class, response);
    }

    private void checkData(List<ReceiveLog> list) {
        for (ReceiveLog data : list) {
            if (data.getNum() == null || data.getNum() < 1) {
                throw new CheckedException("导入领裁数不可为0;产线:" + data.getLineName() + "货号:" + data.getArticleNo() + "顺序:" + data.getSerialNumber());
            }
            //获取生产的货号 todo 解决返单款得货号问题
            data.setArticleNo(getRealArticleNo(data.getArticleNo()));
            data.setIsProduction(false);

            LambdaQueryWrapper<ReceiveLog> lambdaQueryWrapper = new LambdaQueryWrapper<ReceiveLog>()
                    .eq(ReceiveLog::getArticleNo, data.getArticleNo())
                    .eq(ReceiveLog::getSerialNumber, data.getSerialNumber());
            // 兼容以往数据
            if (StrUtil.isNotBlank(data.getModelId())) {
                lambdaQueryWrapper.eq(ReceiveLog::getModelId, data.getModelId());
            }
            long count = receiveLogBiz.count(lambdaQueryWrapper);
            if (count > 0) {
                throw new CheckedException("产线:" + data.getLineName() + "货号:" + data.getArticleNo() + "顺序:" + data.getSerialNumber() + "已存在数据，无法导入");
            }
        }
    }

    /**
     * 获取生产的货号
     *
     * @param articleNo 文章编号
     * @return {@link String }
     */
    private String getRealArticleNo(String articleNo) {
        //{"code":"旧货号","name":"新货号"}
        //备用方案  返单货号

        List<BasicInfoConfigDto> articleNoChangeList = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.HANGERARTICLENOCHANGE.getCode());
        //处理翻单货号
        if (CollUtil.isNotEmpty(articleNoChangeList)) {
            for (BasicInfoConfigDto configDto : articleNoChangeList) {
                if (configDto.getCode().equals(articleNo)) {
                    return configDto.getName();
                }
            }
        }
        return articleNo;
    }

    @Override
    public PageInfo<ReceiveLogViewDto> queryReceiveLogPage(ReceiveLogQueryDto queryDto) {
        return receiveLogBiz.queryPage(queryDto);
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReceiveLogViewDto }>
     * @author lifuhao
     * @date 2025/05/20 14:18:06
     */
    @Override
    public List<ReceiveLogViewDto> queryList(ReceiveLogQueryDto queryDto) {
        List<ReceiveLog> receiveLogs = receiveLogBiz.queryList(queryDto);
        if (CollUtil.isEmpty(receiveLogs)) {
            return null;
        }
        return ReceiveLogMapper.INSTANCE.entityList2ViewList(receiveLogs);
    }
}

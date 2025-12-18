package com.cnatii.mom.data.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.dto.add.DataSupplierAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSupplierModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.data.biz.CustomerBiz;
import com.cnatii.mom.data.biz.DataSupplierBiz;
import com.cnatii.mom.data.entity.Customer;
import com.cnatii.mom.data.entity.Supplier;
import com.cnatii.mom.data.service.DataSupplierService;
import com.cnatii.mom.data.vo.input.EasyDataSupplierPutVo;
import com.cnatii.mom.data.vo.output.DataSupplierExportGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.cnatii.mom.common.mybatis.core.mapper.BaseMapperPlus.log;

/**
 * <p>
 * 供应商信息维护 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Service
public class DataSupplierServiceImpl implements DataSupplierService {

    private final DataSupplierBiz biz;
    private final CustomerBiz customerBiz;

    public DataSupplierServiceImpl(DataSupplierBiz biz, CustomerBiz customerBiz) {
        this.biz = biz;
        this.customerBiz = customerBiz;
    }

    /**
     * 查询供应商信息 分页
     *
     * @param queryDataSupplierDto
     * @return
     */
    @Override
    public PageInfo<DataSupplierViewDto> queryDataSupplierPage(DataSupplierQueryDto queryDataSupplierDto) {

        // 查询客商档案信息
        List<Customer> customersList = new ArrayList<>();
        if (StrUtil.isNotBlank(queryDataSupplierDto.getSupplierCode())|| StrUtil.isNotBlank(queryDataSupplierDto.getSupplierName())) {
            customersList = customerBiz.queryList(DataCustomerQueryDto
                    .builder()
                    .code(queryDataSupplierDto.getSupplierCode())
                    .name(queryDataSupplierDto.getSupplierName())
                    .build());

            if (CollUtil.isEmpty(customersList)) {
                return null;
            }
        }

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryDataSupplierDto.getCreateTimeList())) {
            List<String> dayDates = queryDataSupplierDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryDataSupplierDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDataSupplierDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        queryDataSupplierDto.setContactName(queryDataSupplierDto.getContactName());

        List<String> customerIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(customersList)) {
            customerIdList = customersList.stream().map(Customer::getId).collect(Collectors.toList());
        }
        PageInfo<DataSupplierViewDto> dataSupplierViewDtoPageInfo = biz.queryDataSupplierPage(queryDataSupplierDto.setCustomerIdList(customerIdList).setDelFlag(false));

        if (Objects.isNull(dataSupplierViewDtoPageInfo)) {
            return null;
        }

        List<String> customerids = dataSupplierViewDtoPageInfo.getList().stream().map(DataSupplierViewDto::getCustomerId).distinct().collect(Collectors.toList());

        // 查询客商档案信息 根据id分组 组装所需信息
        Map<String, Customer> customerMap = customerBiz
                .queryList(DataCustomerQueryDto.builder().idList(customerids).build()).stream().collect(Collectors.toMap(Customer::getId, Function.identity()));

        dataSupplierViewDtoPageInfo.getList().forEach(dto -> {

            if (StrUtil.isNotBlank(dto.getContactName()) && StrUtil.isNotBlank(dto.getEmail())){
                dto.setNameEmail(dto.getContactName() + "_" + dto.getEmail());
            }
            if (StrUtil.isNotBlank(dto.getCustomerId())) {
                if (customerMap.containsKey(dto.getCustomerId())) {
                    dto.setSupplierCode(customerMap.get(dto.getCustomerId()).getCode());
                    dto.setSupplierName(customerMap.get(dto.getCustomerId()).getName());
                    dto.setSupplierAddress(customerMap.get(dto.getCustomerId()).getRegisterAddress());
                }
            }
        });

        return dataSupplierViewDtoPageInfo;
    }

    /**
     * 新增供应商信息
     *
     * @param file
     * @return
     */
    @Override
    public RestResult<String> importExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyDataSupplierPutVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyDataSupplierPutVo.class, params);
        } catch (Exception e) {
            log.error("供应商导入失败：" + e.getMessage());
            return RestResult.fail("供应商导入Excel出错");
        }
        importList.remove(0);
        saveImportData(importList);
        return RestResult.success("导入成功");
    }

    /**
     * 导出供应商信息
     *
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void export(DataSupplierQueryDto queryVo2Dto, HttpServletResponse response) {

        List<Supplier> entityList = biz.queryList(queryVo2Dto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }
        List<String> customerIdList = entityList.stream().map(Supplier::getCustomerId).distinct().collect(Collectors.toList());

        // 查询客商档案信息 根据id分组
        Map<String, Customer> customerMap = customerBiz
                .queryList(DataCustomerQueryDto.builder().idList(customerIdList).build())
                .stream()
                .collect(Collectors.toMap(Customer::getId, Function.identity()));

        List<DataSupplierExportGetVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (Supplier supplier : entityList) {
            DataSupplierExportGetVo deliveryReceiptExportVo = new DataSupplierExportGetVo();

            deliveryReceiptExportVo.setContactName(supplier.getContactName());
            deliveryReceiptExportVo.setContactPhone(supplier.getContactPhone());
            deliveryReceiptExportVo.setEmail(supplier.getEmail());
            deliveryReceiptExportVo.setRemark(supplier.getRemark());
            deliveryReceiptExportVo.setCreateTime(supplier.getCreateTime());
            deliveryReceiptExportVo.setCreateName(supplier.getCreateName());
            deliveryReceiptExportVo.setUpdateTime(supplier.getUpdateTime());
            deliveryReceiptExportVo.setUpdateName(supplier.getUpdateName());

            if (StrUtil.isNotBlank(supplier.getCustomerId()) && customerMap.containsKey(supplier.getCustomerId())) {
                deliveryReceiptExportVo.setSupplierCode(customerMap.get(supplier.getCustomerId()).getCode());
                deliveryReceiptExportVo.setSupplierName(customerMap.get(supplier.getCustomerId()).getName());
                deliveryReceiptExportVo.setSupplierAddress(customerMap.get(supplier.getCustomerId()).getRegisterAddress());
            }

            list.add(deliveryReceiptExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "供应商信息导出", DataSupplierExportGetVo.class, response);
    }

    /**
     * 新增供应商信息
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(DataSupplierAddDto addDto) {
        List<Customer> customers = customerBiz.queryList(DataCustomerQueryDto.builder().id(addDto.getCustomerId()).build());
        if (CollUtil.isEmpty(customers)) {
            throw new ServiceException("客商档案信息为空，请检查");
        }

        if (StrUtil.isNotBlank(addDto.getContactName()) && StrUtil.isNotBlank(addDto.getEmail())){
            addDto.setNameEmail(addDto.getContactName() + "_" + addDto.getEmail());
        }

        List<Supplier> suppliers = biz.queryList(DataSupplierQueryDto.builder().contactPhone(addDto.getContactPhone()).delFlag(false).build());

        if (CollUtil.isNotEmpty(suppliers)) {
            throw new ServiceException("手机号已存在，请检查");
        }
        return biz.add(addDto);
    }

    /**
     * 修改供应商信息
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(DataSupplierModifyDto modifyDto) {
        List<Customer> customers = customerBiz.queryList(DataCustomerQueryDto.builder().id(modifyDto.getCustomerId()).build());
        if (CollUtil.isEmpty(customers)) {
            throw new ServiceException("客商档案信息为空，请检查");
        }
        if (StrUtil.isNotBlank(modifyDto.getContactName()) && StrUtil.isNotBlank(modifyDto.getEmail())){
            modifyDto.setNameEmail(modifyDto.getContactName() + "_" + modifyDto.getEmail());
        }

        // 重复数据校验
        checkcode(modifyDto);

        return biz.update(modifyDto);
    }

    /**
     * 校验码
     *
     * @param modifyDto 修改dto
     * @author lifuhao
     * @date 2024/05/20 20:23:04
     */
    private void checkcode(DataSupplierModifyDto modifyDto) {
        List<Supplier> suppliers = biz.queryList(DataSupplierQueryDto.builder().contactPhone(modifyDto.getContactPhone()).neId(modifyDto.getId()).delFlag(false).build());
        if (CollUtil.isNotEmpty(suppliers)) {
            throw new ServiceException("手机号已存在，请检查");
        }
    }

    /**
     * 导入的数据统一处理
     *
     * @param importList
     */
    private void saveImportData(List<EasyDataSupplierPutVo> importList) {

        List<String> checkedField = new ArrayList<>();

        // 供应商名称集合
        List<String> customerNames = importList
                .stream()
                .map(EasyDataSupplierPutVo::getCustomerName)
                .distinct()
                .collect(Collectors.toList());

        // 联系人手机号集合
        List<String> contactPhones = importList
                .stream()
                .map(EasyDataSupplierPutVo::getContactPhone)
                .distinct()
                .collect(Collectors.toList());

        Map<String, List<EasyDataSupplierPutVo>> contactPhoneMap = importList
                .stream().collect(Collectors.groupingBy(EasyDataSupplierPutVo::getContactPhone));

        List<Customer> customers = customerBiz.queryList(DataCustomerQueryDto.builder().nameList(customerNames).build());

        if (CollUtil.isEmpty(customers)) {
            throw new ServiceException("导入数据中，没有找到对应的客商档案信息，请检查");
        }

        // 查询已存在的手机号
        List<Supplier> suppliers = biz.queryList(DataSupplierQueryDto.builder().contactPhoneList(contactPhones).build());
        Map<String, List<Supplier>> stringListMap = new HashMap<>();
        if (CollUtil.isNotEmpty(suppliers)) {
            stringListMap = suppliers.stream().collect(Collectors.groupingBy(Supplier::getContactPhone));
        }


        Map<String, Customer> customerMap = customers.stream().collect(Collectors.toMap(Customer::getName, Function.identity()));

        List<DataSupplierAddDto> addDataSupplierDtoList = new ArrayList<>();
        int count = 0;
        for (EasyDataSupplierPutVo easyDataSupplierPutVo : importList) {
            count++;

            List<String> changedField = new ArrayList<>();

            if (StrUtil.isBlank(easyDataSupplierPutVo.getCustomerName())) {
                changedField.add("供应商名称");
            }
            if (StrUtil.isBlank(easyDataSupplierPutVo.getContactName())) {
                changedField.add("联系人");
            }
            if (StrUtil.isBlank(easyDataSupplierPutVo.getContactPhone())) {
                changedField.add("电话");
            }
            if (StrUtil.isBlank(easyDataSupplierPutVo.getEmail())) {
                changedField.add("有效邮箱");
            }
            if (CollUtil.isNotEmpty(changedField)) {
                checkedField.add("第" + count + "行(" + String.join(",", changedField) + ")列为空");
            }

            if (StrUtil.isBlank(easyDataSupplierPutVo.getCustomerName())) {
                continue;
            }
            if (!customerMap.containsKey(easyDataSupplierPutVo.getCustomerName())) {
                checkedField.add("第" + count + "行供应商不存在，请检查");
                continue;
            }

            if (stringListMap.containsKey(easyDataSupplierPutVo.getContactPhone())) {
                checkedField.add("第" + count + "行手机号已存在，请检查");
                continue;
            }
            if (contactPhoneMap.containsKey(easyDataSupplierPutVo.getContactPhone())){
                if (contactPhoneMap.get(easyDataSupplierPutVo.getContactPhone()).size() > 1){
                    checkedField.add("第" + count + "表内手机号重复，请检查");
                    continue;
                }

            }

            DataSupplierAddDto dataSupplierAddDto = new DataSupplierAddDto();
            dataSupplierAddDto.setCustomerId(customerMap.get(easyDataSupplierPutVo.getCustomerName()).getId());
            dataSupplierAddDto.setContactName(easyDataSupplierPutVo.getContactName());
            dataSupplierAddDto.setContactPhone(easyDataSupplierPutVo.getContactPhone());
            dataSupplierAddDto.setEmail(easyDataSupplierPutVo.getEmail());
            dataSupplierAddDto.setRemark(easyDataSupplierPutVo.getRemark());
            addDataSupplierDtoList.add(dataSupplierAddDto);
        }

        if (CollUtil.isNotEmpty(checkedField)) {
            throw new CheckedException(String.join(",", checkedField) + ",请补齐数据");
        }

        biz.batchAdd(addDataSupplierDtoList);
    }
}

package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.extra.mail.MailAccount;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.core.utils.email.EmailUtils;
import com.cnatii.mom.common.core.vo.EmailPutVo;
import com.cnatii.mom.common.data.client.DataSupplierClient;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.cnatii.mom.common.enums.product.DetailStatusEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.dto.add.EmailRecordAddDto;
import com.cnatii.mom.common.product.dto.query.EmailRecordQueryDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.EmailRecordViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
import com.cnatii.mom.product.biz.EmailRecordBiz;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.entity.EmailRecord;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.service.EmailRecordService;
import com.cnatii.mom.product.vo.output.EmailRecordExportVo;
import com.github.pagehelper.PageInfo;
import com.github.xiaoymin.knife4j.core.util.StrUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


/**
 * <p>
 * 采购订单邮件记录表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
@Slf4j
public class EmailRecordServiceImpl implements EmailRecordService {


    private final EmailRecordBiz biz;

    private final PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private DataSupplierClient dataSupplierClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private MessageClient messageClient;



    public EmailRecordServiceImpl(EmailRecordBiz biz, PurchaseOrderDetailBiz purchaseOrderDetailBiz) {
        this.biz = biz;
        this.purchaseOrderDetailBiz = purchaseOrderDetailBiz;
    }


    /**
     * 导出采购订单邮件记录表
     *
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void export(EmailRecordQueryDto queryVo2Dto, HttpServletResponse response) {
        List<EmailRecord> entityList = biz.queryList(queryVo2Dto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }

        List<EmailRecordExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (EmailRecord emailRecord : entityList) {

            EmailRecordExportVo emailRecordExportVo = EmailRecordExportVo
                    .builder()
                    .recipientName(emailRecord.getRecipientName())
                    .email(emailRecord.getEmail())
                    .ccEmail(emailRecord.getCcEmail())
                    .ccRecipientName(emailRecord.getCcRecipientName())
                    .customer(emailRecord.getCustomer())
                    .sender(emailRecord.getSender())
                    .sendingTime(emailRecord.getSendingTime())
                    .build();

            list.add(emailRecordExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "采购订单邮件记录表导出", EmailRecordExportVo.class, response);
    }

    /**
     * 查询最近联系人
     *
     * @param queryEmailRecordDto
     * @return
     */
    @Override
    public PageInfo<EmailRecordViewDto> queryRecentContacts(EmailRecordQueryDto queryEmailRecordDto) {

        List<EmailRecord> emailRecords = biz.queryList(queryEmailRecordDto);

        // 根据收件人频次倒叙
        Map<String, List<EmailRecord>> emailRecordMap = emailRecords.stream().collect(Collectors.groupingBy(EmailRecord::getRecipientName));
        LinkedHashMap<String, List<EmailRecord>> emailRecordLinkedHashMap = new LinkedHashMap<>();
        if (CollUtil.isNotEmpty(emailRecordMap)) {
            emailRecordLinkedHashMap = emailRecordMap.entrySet().stream()
                    .sorted(Map.Entry.<String, List<EmailRecord>>comparingByValue(Comparator.comparingInt(List::size)).reversed())
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
        }

        List<String> emailRecordList = new ArrayList<>();
        if (CollUtil.isNotEmpty(emailRecordLinkedHashMap)) {
            emailRecordLinkedHashMap.forEach((k, v) -> {
                emailRecordList.add(v.get(0).getId());
            });
        }

        PageInfo<EmailRecordViewDto> emailRecordViewDtoPageInfo = biz.queryEmailRecordPage(queryEmailRecordDto.setIdList(emailRecordList));

        return emailRecordViewDtoPageInfo;
    }

    /**
     * 采购订单邮箱记录表 不分页
     *
     * @param queryEmailRecordDto
     * @return
     */
    @Override
    public List<EmailRecord> queryList(EmailRecordQueryDto queryEmailRecordDto) {

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryEmailRecordDto.getSendingTimeList())) {
            List<String> dayDates = queryEmailRecordDto.getSendingTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryEmailRecordDto.setStartSendingTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryEmailRecordDto.setEndSendingTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        } else {
            //无时间区间 默认查询当天
            queryEmailRecordDto.setStartSendingTime(LocalDateTimeUtil.getDayStart(LocalDate.now().atStartOfDay()));
            queryEmailRecordDto.setEndSendingTime(LocalDateTimeUtil.getDayEnd(LocalDate.now().atStartOfDay()));
        }

        return biz.queryList(queryEmailRecordDto);
    }

    /**
     * 发送电子邮件确认
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/16 18:52:48
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean sendingEmailConfirm(EmailRecordAddDto addDto) {
        checkParam(addDto);

        List<DataSupplierViewDto> dataSupplierViewDtos = dataSupplierClient.queryList(DataSupplierQueryDto.builder().build());
        Map<String, List<DataSupplierViewDto>> dataSupplierMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataSupplierViewDtos)) {
            dataSupplierMap = dataSupplierViewDtos.stream().filter(item -> StrUtil.isNotBlank(item.getEmail())).collect(Collectors.groupingBy(DataSupplierViewDto::getEmail));
        }

        // 收件人邮箱列表
        List<String> osemailList = addDto.getOsemailList().stream().filter(item -> StrUtil.isNotBlank(item)).collect(Collectors.toList());
        //处理一下收件人
        handleOsemailList(addDto, osemailList, dataSupplierMap);
        // 抄送人邮箱列表
        List<String> ccemailList = getCcemailList(addDto, dataSupplierMap);


        List<EmailPutVo> emailPutVos = new ArrayList<>();
        for (String uploadFile : addDto.getUploadFiles()) {
            if (StrUtil.isNotBlank(uploadFile)) {
                EmailPutVo emailPutVo = new EmailPutVo();
                emailPutVo.setFilePath(uploadFile);
                String fileName = uploadFile.substring(uploadFile.lastIndexOf('/') + 1);
                emailPutVo.setFileName(fileName);
                emailPutVos.add(emailPutVo);
            }
        }

        Map<String, String> purchaseOrderNumberMap = new HashMap<>();
        List<String> MaterialsFactoryList = new ArrayList<>();
        List<PurchaseOrderDetail> purchaseOrderDetails = new ArrayList<>();
        if (CollUtil.isNotEmpty(addDto.getPurchaseOrderIdList())) {
            purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().idList(addDto.getPurchaseOrderIdList()).build());

            if (CollUtil.isNotEmpty(purchaseOrderDetails)) {

                MaterialsFactoryList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getMaterialsFactory).distinct().collect(Collectors.toList());

                if (MaterialsFactoryList.size() > 1) {
                    throw new CheckedException("请选择同一供应商的采购订单操作");
                }
                purchaseOrderNumberMap = purchaseOrderDetails.stream().collect(Collectors.toMap(p -> p.getId(), p -> p.getPurchaseOrderNumber()));
            }
            // 更新采购订单状态
            for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {
                purchaseOrderDetail.setOrderStatus(DetailStatusEnum.ORDER_PASS.getCode());
            }
        }

        try {
            EmailMessageParameter emailMessageParameter = new EmailMessageParameter();
            emailMessageParameter.setToEmailList(osemailList);
            emailMessageParameter.setCcEmailList(ccemailList);
            emailMessageParameter.setSubject(addDto.getTheme());
            emailMessageParameter.setMsg(addDto.getText());
            emailMessageParameter.setCourseList(emailPutVos);
            messageClient.emailConfirm(emailMessageParameter);
        } catch (Exception e) {
            log.error("发送邮件失败!", e);
            throw new CheckedException("发送邮件失败!");
        }

        List<EmailRecordAddDto> emailRecordAddDtos = new ArrayList<>();

        // 保存邮件记录
        for (String purchaseOrderId : addDto.getPurchaseOrderIdList()) {
            EmailRecordAddDto emailRecordAddDto = getEmailRecordAddDto(addDto, purchaseOrderId, MaterialsFactoryList, purchaseOrderNumberMap);
            emailRecordAddDtos.add(emailRecordAddDto);
        }

        biz.batchAdd(emailRecordAddDtos);

        // 做更新
        if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
            purchaseOrderDetailBiz.updateBatchById(purchaseOrderDetails);
        }

        return Boolean.TRUE;
    }

    private static void checkParam(EmailRecordAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getOsemailList())) {
            throw new CheckedException("收件人邮箱不能为空!");
        }
        if (CollUtil.isEmpty(addDto.getUploadFiles())) {
            throw new CheckedException("文件集合不能为空!");
        }

        if (StrUtil.isBlank(addDto.getTheme())) {
            addDto.setTheme("无主题");
        }
        if (StrUtil.isBlank(addDto.getText())) {
            addDto.setText("无正文");
        }
        // /n 替换成换行符 <br>
        addDto.setText(addDto.getText().replace("\\n", "<br>"));
    }

    private static EmailRecordAddDto getEmailRecordAddDto(EmailRecordAddDto addDto, String purchaseOrderId, List<String> MaterialsFactoryList, Map<String, String> purchaseOrderNumberMap) {
        EmailRecordAddDto emailRecordAddDto = new EmailRecordAddDto();
        emailRecordAddDto.setRecipientName(addDto.getRecipientName());
        emailRecordAddDto.setEmail(addDto.getEmail());
        emailRecordAddDto.setCcEmail(addDto.getCcEmail());
        emailRecordAddDto.setCcRecipientName(addDto.getCcRecipientName());
        if (CollUtil.isNotEmpty(MaterialsFactoryList)) {
            emailRecordAddDto.setCustomer(MaterialsFactoryList.get(0));
        }
        if (purchaseOrderNumberMap.containsKey(purchaseOrderId)) {
            emailRecordAddDto.setPurchaseOrderNumber(purchaseOrderNumberMap.get(purchaseOrderId));
        }
        emailRecordAddDto.setSender(addDto.getSender());
        emailRecordAddDto.setSendingTime(LocalDateTime.now());
        if (StrUtil.isNotBlank(addDto.getRecipientName()) && StrUtil.isNotBlank(addDto.getEmail())) {
            emailRecordAddDto.setNameEmail(addDto.getRecipientName() + "_" + addDto.getEmail());
        }
        return emailRecordAddDto;
    }

    private List<String> getCcemailList(EmailRecordAddDto addDto, Map<String, List<DataSupplierViewDto>> dataSupplierMap) {
        List<String> ccemailList = new ArrayList<>();
        // 默认抄送登录用户
        AccountUserViewDto userViewDto = accountUserClient.getUserById(LoginHelper.getUserId());
        if (userViewDto != null) {
            if (StrUtil.isNotBlank(userViewDto.getEmail())) {
                ccemailList.add(userViewDto.getEmail());
            }
            if (StrUtil.isNotBlank(userViewDto.getEmailRemark())) {
                String emailReamrk = userViewDto.getEmailRemark().replace("\\n", "<br>");
                String s = addDto.getText() + "<br><br><br><br><br><br>" + "--------------------------------------" + "<br>" + emailReamrk;
                addDto.setText(s);
            }
        }
        if (CollUtil.isNotEmpty(addDto.getCcemailList())) {
            List<String> ccToEmailList = addDto.getCcemailList().stream().filter(item -> StrUtil.isNotBlank(item)).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(ccToEmailList)) {
                if (dataSupplierMap.containsKey(ccToEmailList.get(0))) {
                    if (StrUtil.isBlank(addDto.getCcEmail())) {
                        addDto.setCcEmail(ccToEmailList.get(0));
                    }
                    List<DataSupplierViewDto> dataSupplierViewDtoList = dataSupplierMap.get(ccToEmailList.get(0));
                    if (StrUtil.isBlank(addDto.getCcRecipientName()) && CollUtil.isNotEmpty(dataSupplierViewDtoList)) {
                        addDto.setCcRecipientName(dataSupplierViewDtoList.get(0).getContactName());
                    }
                } else {
                    if (StrUtil.isBlank(addDto.getCcEmail())) {
                        addDto.setCcEmail(ccToEmailList.get(0));
                    }
                    if (StrUtil.isBlank(addDto.getCcRecipientName())) {
                        addDto.setCcRecipientName(ccToEmailList.get(0));
                    }
                }

            }
            ccemailList.addAll(ccToEmailList);

        }
        return ccemailList;
    }

    private static void handleOsemailList(EmailRecordAddDto addDto, List<String> osemailList, Map<String, List<DataSupplierViewDto>> dataSupplierMap) {
        if (CollUtil.isNotEmpty(osemailList)) {
            if (dataSupplierMap.containsKey(osemailList.get(0))) {
                if (StrUtil.isBlank(addDto.getEmail())) {
                    addDto.setEmail(osemailList.get(0));
                }
                List<DataSupplierViewDto> dataSupplierViewDtoList = dataSupplierMap.get(osemailList.get(0));
                if (StrUtil.isBlank(addDto.getRecipientName()) && CollUtil.isNotEmpty(dataSupplierViewDtoList)) {
                    addDto.setRecipientName(dataSupplierViewDtoList.get(0).getContactName());
                }
            } else {
                if (StrUtil.isBlank(addDto.getEmail())) {
                    addDto.setEmail(osemailList.get(0));
                }
                if (StrUtil.isBlank(addDto.getRecipientName())) {
                    addDto.setRecipientName(osemailList.get(0));
                }
            }

        }
    }

    /**
     * 提取电子邮件
     *
     * @param input 输入
     * @return {@link String }
     * @author lifuhao
     * @date 2024/05/20 14:58:39
     */
    public String extractEmail(String input) {
        String[] parts = input.split("_");
        for (String part : parts) {
            if (part.contains("@") && part.contains(".")) {
                return part; // 返回包含 @ 和 . 的部分，即邮箱地址部分
            }
        }
        return null;
    }

    /**
     * 提取名称
     *
     * @param input 输入
     * @return {@link String }
     * @author lifuhao
     * @date 2024/05/20 15:04:44
     */
    public String extractName(String input) {
        String[] parts = input.split("_");
        for (String part : parts) {
            if (!part.contains("@") && !part.contains(".")) {
                return part; // 返回不包含 @ 和 . 的部分，即姓名部分
            }
        }
        return null;
    }


}

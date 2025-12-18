package com.cnatii.mom.wms.controller.pubApp;


import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.wms.service.ReturnTaskDetailsReceiptService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/outScanCode")
@RequiredArgsConstructor
@Tag(name = "仓储移动端扫码")
public class OutScanCodeController {










}

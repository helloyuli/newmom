package com.cnatii.mom.report.service.impl;

import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.UserStatusEnum;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.report.biz.YieldApproveBiz;
import com.cnatii.mom.report.biz.YieldApproveSummaryBiz;
import com.cnatii.mom.report.biz.YieldApproveUserSummaryBiz;
import com.cnatii.mom.report.dao.HangerReceiveSummaryDao;
import com.cnatii.mom.report.dao.YieldApproveDao;
import com.cnatii.mom.report.entity.HangerReceiveSummary;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.entity.YieldApproveSummary;
import com.cnatii.mom.report.service.BasicInfoConfigService;
import com.cnatii.mom.report.vo.input.YieldApproveAddVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class YieldApproveServiceImplTest {
    @InjectMocks
    private YieldApproveServiceImpl yieldApproveService;
    @Mock
    private YieldApproveBiz yieldApproveBiz;
    @Mock
    private YieldApproveDao yieldApproveDao;
    @Mock
    private YieldApproveSummaryBiz yieldApproveSummaryBiz;
    @Mock
    private ModelAnalysisProcessClient modelAnalysisProcessClient;
    @Mock
    private AccountUserClient userClient;
    @Mock
    private BasicInfoConfigService basicInfoConfigService;
    @Mock
    private HangerReceiveSummaryDao hangerReceiveSummaryDao;
    @Mock
    private YieldApproveUserSummaryBiz yieldApproveUserSummaryBiz;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddYieldApproveSuccess() {
        YieldApproveAddVo addVo = new YieldApproveAddVo();
        addVo.setLineId("L1");
        addVo.setArticleNo("A1");
        addVo.setProcessLibCode("P1");
        addVo.setProcessLibId("PID1");
        addVo.setProcessLibName("工序1");
        addVo.setUserId("U1");
        addVo.setPresentNum(10);
        addVo.setPresentDate(LocalDate.now());
        addVo.setRemark("test");

        YieldApprove modelData = YieldApprove.builder()
                .modelId("M1")
                .modelCode("MC1")
                .color("red")
                .deptId("D1")
                .deptCode("DC1")
                .deptName("Dept1")
                .build();
        modelData.setTenantId("tenant123");
        when(yieldApproveBiz.getOne(any(), eq(false))).thenReturn(modelData);

        ModelAnalysisProcessViewDto processDto = new ModelAnalysisProcessViewDto();
        when(modelAnalysisProcessClient.queryProcessList(any(ModelAnalysisProcessQueryDto.class)))
                .thenReturn(Collections.singletonList(processDto));

        AccountUserViewDto userDto = new AccountUserViewDto();
        userDto.setId("U1");
        userDto.setName("张三");
        userDto.setWorkNo("W001");
        userDto.setStatus(UserStatusEnum.NORMAL.getCode());
        userDto.setLeavingDate(LocalDate.now());
        when(userClient.queryList(any(AccountUserQueryDto.class)))
                .thenReturn(Collections.singletonList(userDto));

        YieldApproveSummary summary = YieldApproveSummary.builder()
                .lineId("L1")
                .lineCode("LC1")
                .lineName("产线1")
                .reportType(1)
                .build();
        when(yieldApproveSummaryBiz.getOne(any(), eq(false))).thenReturn(summary);

        // mock HangerReceiveSummaryDao
        HangerReceiveSummary mockHangerReceiveSummary = new HangerReceiveSummary();
        mockHangerReceiveSummary.setNum(100);
        when(hangerReceiveSummaryDao.selectOne(any())).thenReturn(mockHangerReceiveSummary);
        when(yieldApproveUserSummaryBiz.list(any())).thenReturn(Collections.emptyList());
        // mock YieldApproveSummaryBiz.list
        when(yieldApproveSummaryBiz.list(any())).thenReturn(Collections.emptyList());

        try (MockedStatic<LoginHelper> mockedLoginHelper = mockStatic(LoginHelper.class)) {
            LoginUser mockUser = new LoginUser();
            mockUser.setTenantId("tenant123");
            mockUser.setUserId("U1");
            mockUser.setNickname("TestUser");
            mockedLoginHelper.when(LoginHelper::getLoginUser).thenReturn(mockUser);
            when(yieldApproveBiz.save(any(YieldApprove.class))).thenReturn(true);
            boolean result = yieldApproveService.addYieldApprove(addVo);
            assertTrue(result);
        }
    }

    @Test
    void testAddYieldApproveThrowsWhenModelDataNull() {
        YieldApproveAddVo addVo = new YieldApproveAddVo();
        addVo.setLineId("L1");
        addVo.setArticleNo("A1");
        addVo.setPresentDate(LocalDate.now());
        when(yieldApproveBiz.getOne(any(), eq(false))).thenReturn(null);
        CheckedException ex = assertThrows(CheckedException.class, () -> yieldApproveService.addYieldApprove(addVo));
        assertTrue(ex.getMessage().contains("小组不存在该货号报工"));
    }

    @Test
    void testAddYieldApproveThrowsWhenProcessListEmpty() {
        YieldApproveAddVo addVo = new YieldApproveAddVo();
        addVo.setLineId("L1");
        addVo.setArticleNo("A1");
        addVo.setProcessLibCode("P1");
        addVo.setPresentDate(LocalDate.now());
        YieldApprove modelData = YieldApprove.builder().modelId("M1").build();
        modelData.setTenantId("tenant123");
        when(yieldApproveBiz.getOne(any(), eq(false))).thenReturn(modelData);
        when(modelAnalysisProcessClient.queryProcessList(any(ModelAnalysisProcessQueryDto.class)))
                .thenReturn(Collections.emptyList());
        CheckedException ex = assertThrows(CheckedException.class, () -> yieldApproveService.addYieldApprove(addVo));
        assertTrue(ex.getMessage().contains("款式工序不存在"));
    }

    @Test
    void testAddYieldApproveThrowsWhenUserNotFound() {
        YieldApproveAddVo addVo = new YieldApproveAddVo();
        addVo.setLineId("L1");
        addVo.setArticleNo("A1");
        addVo.setProcessLibCode("P1");
        addVo.setUserId("U1");
        addVo.setPresentDate(LocalDate.now());
        YieldApprove modelData = YieldApprove.builder().modelId("M1").build();
        modelData.setTenantId("tenant123");
        when(yieldApproveBiz.getOne(any(), eq(false))).thenReturn(modelData);
        ModelAnalysisProcessViewDto processDto = new ModelAnalysisProcessViewDto();
        when(modelAnalysisProcessClient.queryProcessList(any(ModelAnalysisProcessQueryDto.class)))
                .thenReturn(Collections.singletonList(processDto));
        when(userClient.queryList(any(AccountUserQueryDto.class)))
                .thenReturn(Collections.emptyList());
        CheckedException ex = assertThrows(CheckedException.class, () -> yieldApproveService.addYieldApprove(addVo));
        assertTrue(ex.getMessage().contains("所选用户不存在"));
    }

    @Test
    void testAddYieldApproveThrowsWhenUserForbidden() {
        YieldApproveAddVo addVo = new YieldApproveAddVo();
        addVo.setLineId("L1");
        addVo.setArticleNo("A1");
        addVo.setProcessLibCode("P1");
        addVo.setUserId("U1");
        addVo.setPresentDate(LocalDate.now());
        YieldApprove modelData = YieldApprove.builder().modelId("M1").build();
        modelData.setTenantId("tenant123");
        when(yieldApproveBiz.getOne(any(), eq(false))).thenReturn(modelData);
        ModelAnalysisProcessViewDto processDto = new ModelAnalysisProcessViewDto();
        when(modelAnalysisProcessClient.queryProcessList(any(ModelAnalysisProcessQueryDto.class)))
                .thenReturn(Collections.singletonList(processDto));
        AccountUserViewDto userDto = new AccountUserViewDto();
        userDto.setId("U1");
        userDto.setStatus(UserStatusEnum.FORBID.getCode());
        userDto.setLeavingDate(LocalDate.now().minusMonths(2));
        when(userClient.queryList(any(AccountUserQueryDto.class)))
                .thenReturn(Collections.singletonList(userDto));
        CheckedException ex = assertThrows(CheckedException.class, () -> yieldApproveService.addYieldApprove(addVo));
        assertTrue(ex.getMessage().contains("所选用户离职超过1个月"));
    }
}

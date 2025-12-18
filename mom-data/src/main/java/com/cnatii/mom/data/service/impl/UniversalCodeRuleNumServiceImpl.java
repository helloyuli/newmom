package com.cnatii.mom.data.service.impl;


import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.data.biz.UniversalCodeRuleBiz;
import com.cnatii.mom.data.dao.UniversalCodeRuleNumDao;
import com.cnatii.mom.data.entity.UniversalCodeRule;
import com.cnatii.mom.data.entity.UniversalCodeRuleNum;
import com.cnatii.mom.data.service.UniversalCodeRuleNumService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 单号记录 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@Service
@Slf4j
public class UniversalCodeRuleNumServiceImpl implements UniversalCodeRuleNumService {
    @Resource
    private UniversalCodeRuleBiz universalCodeRuleBiz;

    @Resource
    private UniversalCodeRuleNumDao universalCodeRuleNumDao;
    @Resource
    private RedissonClient redissonClient;

    /**
     * 获取编码规则并创建元数据
     *
     * @param code 编码规则的代码
     * @return 生成的编码列表
     */
    @Override
    public String getGeneralCode(String code, int num) {
        String resultCode;

        RLock lock = redissonClient.getLock(code);
        lock.lock();
        try {
            UniversalCodeRuleNum codeRuleNum = universalCodeRuleNumDao.selectOne(new LambdaQueryWrapper<UniversalCodeRuleNum>()
                    .eq(UniversalCodeRuleNum::getCodeRuleId, code)
                    .eq(UniversalCodeRuleNum::getCodeMk, "generalCode"));

            long serialNumber = getSerialNumber(code, "generalCode", codeRuleNum);
            // 流水号格式
            resultCode = NumberUtil.decimalFormat("0".repeat(Math.max(0, num)), serialNumber);
            resultCode = code + resultCode;

        } finally {
            if (lock.isLocked() && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
        return resultCode;
    }

    /**
     * 获取一个自增序列
     *
     * @param codeRuleId 编码规则的ID
     * @param codeMk     编码序列标识号
     * @return 自增序列的值
     */
    private long getSerialNumber(String codeRuleId, String codeMk, UniversalCodeRuleNum codeRuleNum) {
        return getSerialNumber(codeRuleId, codeMk, codeRuleNum, 1)
                .stream()
                .findFirst()
                .orElseThrow(() -> new ServiceException("生成自增序列失败"));
    }

    /**
     * 获取一个自增序列
     */
    private List<Long> getSerialNumber(String codeRuleId, String codeMk, int num) {
        UniversalCodeRuleNum codeRuleNum = universalCodeRuleNumDao.selectOne(new LambdaQueryWrapper<UniversalCodeRuleNum>()
                .eq(UniversalCodeRuleNum::getCodeRuleId, codeRuleId)
                .eq(UniversalCodeRuleNum::getCodeMk, codeMk));

        return getSerialNumber(codeRuleId, codeMk, codeRuleNum, num);
    }

    private List<Long> getSerialNumber(String codeRuleId, String codeMk, UniversalCodeRuleNum codeRuleNum, int num) {
        long seqStart;
        if (codeRuleNum == null) {
            seqStart = 1L;
            codeRuleNum = new UniversalCodeRuleNum();
            codeRuleNum.setCodeRuleId(codeRuleId);
            codeRuleNum.setCodeMk(codeMk);
            codeRuleNum.setNum((long) num);
            universalCodeRuleNumDao.insert(codeRuleNum);
        } else {
            seqStart = codeRuleNum.getNum() + 1;
            codeRuleNum.setNum(codeRuleNum.getNum() + num);
            universalCodeRuleNumDao.updateById(codeRuleNum);
        }
        List<Long> codes = new ArrayList<>();
        for (long i = 0; i < num; i++) {
            codes.add(seqStart + i);
        }
        return codes;
    }


    @Override
    public List<String> getCodeList(String code, int num) {
        return createBCodes(code, num);
    }

    @Override
    public String getCode(String code) {
        List<String> codes = createBCodes(code, 1);
        return codes.get(0);
    }

    /**
     * 生成指定数量的编号
     */
    private List<String> createBCodes(String code, int num) {
        // 1.获取编码规则
        UniversalCodeRule codeRule = universalCodeRuleBiz.getOne(new LambdaQueryWrapper<UniversalCodeRule>()
                .eq(UniversalCodeRule::getCode, code));

        if (log.isDebugEnabled()) {
            log.debug("取得编码规则 = {}", JSONUtil.toJsonStr(codeRule));
        }

        // 创建元数据
        String[] metadata = new String[4];

        // 前缀
        metadata[0] = codeRule.getPrefixSymbol();

        // 时间
        String dateFormat = codeRule.getDateFormat();
        String date = LocalDateTimeUtil.format(LocalDateTime.now(), dateFormat);
        metadata[1] = date;

        // 流水号格式
        StringBuilder serialNumberFormat = new StringBuilder();
        serialNumberFormat.append("0".repeat(Math.max(0, codeRule.getNoDigit())));
        // 暂时不产生流水号，所以这里保持 null
        metadata[2] = null;

        metadata[3] = codeRule.getPostfixSymbol();

        if (log.isDebugEnabled()) {
            log.debug("编码元数据 = {}", JSONUtil.toJsonStr(metadata));
        }

        // 编码生成模板解析
        char[] placeholders = codeRule.getCodeTemplate().toCharArray();

        // 生成编码序列标识号,用于查询自增序列
        StringBuilder codeMk = new StringBuilder();
        for (char placeholder : placeholders) {
            int point = Integer.parseInt(String.valueOf(placeholder));
            if (point == 3) {
                continue;
            }
            codeMk.append(metadata[point - 1] == null ? "" : metadata[point - 1]);
        }

        if (log.isDebugEnabled()) {
            log.debug("生成编码序列标识号 = {}", codeMk);
        }
        RLock lock = redissonClient.getLock(codeMk.toString());
        lock.lock();
        try {
            return getSerialNumber(codeRule.getId(), codeMk.toString(), num)
                    .stream()
                    .map(serialNumber -> {
                        // 格式化流水号
                        metadata[2] = NumberUtil.decimalFormat(serialNumberFormat.toString(), serialNumber);

                        // 根据编码生成模板，生成最终的编号
                        StringBuilder resultCode = new StringBuilder();
                        for (char placeholder : placeholders) {
                            int point = Integer.parseInt(String.valueOf(placeholder));
                            resultCode.append(metadata[point - 1]);
                        }

                        if (log.isDebugEnabled()) {
                            log.debug("生成编码 = {}", resultCode);
                        }
                        return resultCode.toString();
                    }).collect(Collectors.toList());
        } finally {
            if (lock.isLocked() && lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}

package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.HumanBillClient;
import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 手工打菲
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@Component
public class HumanBillClientFallback implements HumanBillClient {

    /**
     * 批量新增手工菲票
     *
     * @param humanBillAddDtos
     * @return
     */
    @Override
    public Boolean batchAdd(List<HumanBillAddDto> humanBillAddDtos) {
        throw new RuntimeException();
    }

    /**
     * 查询手工菲票列表
     *
     * @param billQueryDto
     * @return
     */
    @Override
    public List<HumanBillViewDto> queryList(HumanBillQueryDto billQueryDto) {
        throw new RuntimeException();
    }

    /**
     * 批量删除手工菲票
     *
     * @param idList
     * @return
     */
    @Override
    public Boolean deleteBatch(List<String> idList) {
        throw new RuntimeException();
    }
}

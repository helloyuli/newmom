package com.cnatii.mom.third.controller.api;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.enums.common.RestResponseCode;
import com.cnatii.mom.third.service.MdmService;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmRes;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmResult;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmUserVo;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.function.Function;

/**
 * @className: MdmController
 * @description:
 * @author: qiuguochao
 * @date: 2023/3/2
 **/
@RestController
@RequestMapping(GlobalConstants.INNER_API_ROUTE + "/mdm")
public class MdmController {

    @Resource
    private MdmService mdmService;

    private static final Integer MAXDATACOUNT = 5000;

    @PostMapping("/pushUserData")
    public MdmRes<List<MdmResult>> pushUserData(@RequestBody MdmRes<List<MdmUserVo>> req) {
        return common(list -> mdmService.saveOrUpdateUserList(list), req);
    }

    public <T> MdmRes<List<MdmResult>> common(Function<List<T>, List<MdmResult>> func, MdmRes<List<T>> req) {
        try {
            List<T> list = req.getEsb().getData().getDataInfos().getDataInfo();
            if (CollectionUtils.isEmpty(list)) {
                return MdmRes.fail(RestResponseCode.EXP_DATA.getMsg());
            }
            if (list.size() > MAXDATACOUNT) {
                return MdmRes.fail(RestResponseCode.DATA_OUT_RANGE.getMsg());
            }
            List<MdmResult> mdmResList = func.apply(list);
            return MdmRes.success(mdmResList);
        } catch (Exception ex) {
            return MdmRes.fail(RestResponseCode.REQ_FAIL.getMsg());
        }
    }
}

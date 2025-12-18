package com.cnatii.mom.third.thirdparty.mdm.model;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.cnatii.mom.third.thirdparty.mdm.MdmSessionHolder;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Optional;

/**
 * @className: MdmRes
 * @description:
 * @author: qiuguochao
 * @date: 2023/3/2
 **/
@Data
public class MdmRes<T> {

    @JsonProperty("ESB")
    @JSONField(name = "ESB")
    private MdmEsb<T> esb;

    public static <T> MdmRes<T> fail(T data, String desc) {
        MdmRes<T> response = init();
        response.getEsb().getData().setDesc(desc);
        response.getEsb().getData().setResult(MdmData.FAIL_SUCCESS_CODE);
        response.getEsb().getData().getDataInfos().setDataInfo(data);
        return response;
    }

    public static <T> MdmRes<T> success(T data) {
        MdmRes<T> response = init();
        response.getEsb().getData().getDataInfos().setDataInfo(data);
        return response;
    }

    public static <T> MdmRes<T> fail(String message) {
        MdmRes<T> response = init();
        response.getEsb().getData().setDesc(message);
        response.getEsb().getData().setResult(MdmData.FAIL_SUCCESS_CODE);
        return response;
    }

    public static <T> MdmRes<T> init() {
        MdmRes<T> response = new MdmRes<>();
        var mdmEsb = new MdmEsb<T>();
        var mdmData = new MdmData<T>();
        var mdmDataInfos = new MdmDataInfos<T>();
        mdmEsb.setData(mdmData);
        mdmData.setDataInfos(mdmDataInfos);
        Optional.ofNullable(MdmSessionHolder.getMdmSession())
                .map(MdmRes::getEsb)
                .map(MdmEsb::getData)
                .map(MdmData::getDataInfos)
                .map(MdmDataInfos::getPUuid)
                .ifPresent(e -> mdmDataInfos.setPUuid(e));
        response.setEsb(mdmEsb);
        return response;
    }

    public String toJson() {
        return JSON.toJSONString(this);
    }

}

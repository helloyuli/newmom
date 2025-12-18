package com.cnatii.mom.third.thirdparty.mdm;

import com.alibaba.ttl.TransmittableThreadLocal;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmRes;
import lombok.experimental.UtilityClass;

/**
 * @className: MdmSessionHolder
 * @description: Mdm会话缓存
 * @author: laiweifeng
 * @date: 2021/12/1
 **/
@UtilityClass
public class MdmSessionHolder {

    private static final ThreadLocal<MdmRes> DELEGATE_MDM = new TransmittableThreadLocal<>();

    public void setMdmSession(MdmRes thirdSession) {
        DELEGATE_MDM.set(thirdSession);
    }

    public MdmRes getMdmSession() {
        return DELEGATE_MDM.get();
    }

    public void unload() {
        DELEGATE_MDM.remove();
    }

}

package com.cnatii.mom.auth.form;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.cnatii.mom.common.core.domain.model.LoginBody;

/**
 * 用户注册对象
 *
 * @author Lion Li
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RegisterBody extends LoginBody {

    private String userType;

}

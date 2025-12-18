package com.cnatii.mom.common.core.utils;

@FunctionalInterface
public interface ListBeanUtilCallBack<S, T> {

    void callBack(S t, T s);
}
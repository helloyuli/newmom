package com.cnatii.mom.common.log.util;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @className: IpUtil
 * @description: Ip 工具类
 * @author: laiweifeng
 * @date: 2021/11/24
 **/
public class IpUtil {

	private IpUtil() {
	}

	public static String getIP() {
		try {
			InetAddress adder = InetAddress.getLocalHost();
			return adder.getHostAddress();
		}
		catch (UnknownHostException e) {
			return "";
		}
	}

	public static String getHostAndIp() {
		try {
			InetAddress adder = InetAddress.getLocalHost();
			return adder.getHostName() + ":" + adder.getHostAddress();
		}
		catch (UnknownHostException e) {
			return "";
		}
	}

}

package com.cnatii.mom.third.util;

import com.github.rholder.retry.Retryer;
import com.github.rholder.retry.RetryerBuilder;
import com.github.rholder.retry.StopStrategies;
import com.github.rholder.retry.WaitStrategies;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.rmi.ServerException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * @className: HttpUtil
 * @description: HTTP 工具类
 * @author: laiweifeng
 * @date: 2021/7/12
 **/
@Slf4j
public class HttpUtil {

	private HttpUtil() {
		throw new IllegalStateException("Utility class");
	}

	/**
	 * 提交json数据格式的post请求
	 * @param url
	 * @param requestBody
	 * @return
	 * @throws Exception
	 */
	public static String doPost(String url, String requestBody) throws Exception {
		return doPost(url, requestBody, null);
	}

	public static String doPost(String url, String requestBody, Map<String, String> headMaps) throws Exception {
		Retryer<String> retriever = RetryerBuilder.<String>newBuilder()
			.retryIfExceptionOfType(SocketTimeoutException.class)
			.retryIfResult(Objects::isNull)
			.withWaitStrategy(WaitStrategies.fixedWait(5, TimeUnit.SECONDS))
			.withStopStrategy(StopStrategies.stopAfterAttempt(3))
			.build();
		// 重试器调用
		return retriever
			.call(() -> doPost(url, requestBody, "application/json; charset=UTF-8", "POST", "UTF-8", headMaps));

	}

	/**
	 * 处理post请求
	 * @param url
	 * @param requestBody
	 * @param contentType
	 * @param requestMethod
	 * @param charset
	 * @return
	 * @throws Exception
	 */
	public static String doPost(String url, String requestBody, String contentType, String requestMethod,
			String charset, Map<String, String> map) throws IOException {
		StringBuilder buffer = new StringBuilder();
		InputStream inputStream = null;
		OutputStream outputStream = null;
		BufferedReader reader = null;
		OutputStreamWriter writer = null;
		URL urlObject = null;
		HttpURLConnection connection = null;
		String resp = null;
		urlObject = new URL(url);
		connection = (HttpURLConnection) urlObject.openConnection();
		connection.setRequestMethod(requestMethod);
		connection.setRequestProperty("Accept", contentType);
		connection.setRequestProperty("Charset", charset);
		connection.setRequestProperty("Content-type", contentType);
		if (map != null && !map.isEmpty()) {
			for (Map.Entry<String, String> entry : map.entrySet()) {
				connection.setRequestProperty(entry.getKey(), entry.getValue());
			}
		}
		connection.setDoInput(true);
		connection.setDoOutput(true);
		connection.setConnectTimeout(60000);
		connection.setReadTimeout(72000000);
		connection.setAllowUserInteraction(true);
		connection.connect();// 建立连接

		outputStream = connection.getOutputStream();
		writer = new OutputStreamWriter(outputStream, charset);
		writer.write(requestBody);
		writer.flush();
		writer.close();
		int resultCode = connection.getResponseCode();
		if (HttpURLConnection.HTTP_OK == resultCode) {
			inputStream = connection.getInputStream();
			StringBuilder sb = new StringBuilder();
			String readLine = null;
			reader = new BufferedReader(new InputStreamReader(inputStream, charset));
			while ((readLine = reader.readLine()) != null) {
				buffer.append(readLine);
				sb.append(readLine).append("\n");
			}
			resp = sb.toString();
		}
		else {

			// todo 记得删掉
			// 构建完整的请求信息日志
			StringBuilder requestInfo = new StringBuilder();
			requestInfo.append("\n======= HTTP请求详细信息 =======\n");
			requestInfo.append("请求URL: ").append(url).append("\n");
			requestInfo.append("请求方法: ").append(requestMethod).append("\n");
			requestInfo.append("请求内容类型: ").append(contentType).append("\n");
			requestInfo.append("字符编码: ").append(charset).append("\n");

			// 打印请求头信息
			requestInfo.append("请求头信息:\n");
			requestInfo.append("  Accept: ").append(contentType).append("\n");
			requestInfo.append("  Charset: ").append(charset).append("\n");
			requestInfo.append("  Content-type: ").append(contentType).append("\n");

			if (map != null && !map.isEmpty()) {
				for (Map.Entry<String, String> entry : map.entrySet()) {
					requestInfo.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
				}
			}

			// 打印请求体
			requestInfo.append("请求体内容: ").append(requestBody).append("\n");

			// 打印响应信息
			requestInfo.append("响应状态码: ").append(resultCode).append("\n");
			try {
				requestInfo.append("响应消息: ").append(connection.getResponseMessage()).append("\n");
			} catch (IOException e) {
				requestInfo.append("获取响应消息失败: ").append(e.getMessage()).append("\n");
			}

			// 尝试获取响应体内容
			try {
				InputStream errorStream = connection.getErrorStream();
				if (errorStream != null) {
					StringBuilder errorResponse = new StringBuilder();
					BufferedReader errorReader = new BufferedReader(new InputStreamReader(errorStream, charset));
					String errorLine;
					while ((errorLine = errorReader.readLine()) != null) {
						errorResponse.append(errorLine).append("\n");
					}
					requestInfo.append("错误响应内容: ").append(errorResponse.toString()).append("\n");
				}
			} catch (Exception e) {
				requestInfo.append("读取错误响应内容失败: ").append(e.getMessage()).append("\n");
			}

			requestInfo.append("======= 请求信息结束 =======");

			// 打印完整日志
			log.error(requestInfo.toString());

			throw new ServerException("Http请求错误,Url:" + url + ",请求体:" + requestBody + ",返回码:" + resultCode + ",返回信息:"
					+ connection.getResponseMessage());
		}

		return resp;
	}

	/**
	 * 提交带参数的get请求
	 * @param url
	 * @return
	 * @throws Exception
	 */
	public static String doGet(String url) throws Exception {
		String charset = "utf-8";
		return doGet(url, "application/json; charset=" + charset, charset);
	}

	/**
	 * 处理get请求
	 * @param url
	 * @param contentType
	 * @param charset
	 * @return
	 * @throws Exception
	 */
	public static String doGet(String url, String contentType, String charset) throws Exception {
		BufferedReader in = null;
		HttpURLConnection conn = null;

		try {
			url = dealUrlParameter(url, charset);
			URL realUrl = new URL(url);
			conn = (HttpURLConnection) realUrl.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Accept", "*/*");
			conn.setRequestProperty("Charset", charset);
			conn.setRequestProperty("Accept-Charset", charset);
			conn.setRequestProperty("Connection", "Keep-Alive");
			conn.setRequestProperty("User-Agent", "Mozilla/5.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
			conn.setRequestProperty("Content-Type", contentType);
			conn.setConnectTimeout(300000);
			conn.setReadTimeout(300000);
			conn.setUseCaches(false);
			in = new BufferedReader(new InputStreamReader(conn.getInputStream(), charset));
			StringBuilder builderLine = new StringBuilder();

			String line;
			while ((line = in.readLine()) != null) {
				builderLine.append(line);
			}

			return builderLine.toString();
		}
		catch (Exception var17) {
			throw var17;
		}
		// Java 7 introduced the try-with-resources statement, which guarantees that the
		// resource in question will be closed. Since the new syntax is closer to
		// bullet-proof, it should be preferred over the older try/catch/finally version.
		/**
		 * finally { try { if (conn != null) { conn.disconnect(); }
		 *
		 * if (in != null) { in.close(); } } catch (IOException var16) {
		 * log.error(var16.getMessage(),var16); }
		 *
		 * }
		 */
	}

	/**
	 * 处理get请求传递的参数
	 * @param url
	 * @param charset
	 * @return
	 * @throws IOException
	 */
	public static String dealUrlParameter(String url, String charset) throws IOException {
		int parameterIndex = url.indexOf('?');
		if (parameterIndex == -1) {
			return url;
		}
		else {
			String parameter = url.substring(parameterIndex + 1);
			String[] parameterArray = parameter.split("&");
			StringBuilder newParameter = new StringBuilder();
			String[] var6 = parameterArray;
			int var7 = parameterArray.length;

			for (int var8 = 0; var8 < var7; ++var8) {
				String kv = var6[var8];
				String[] keyValue = kv.split("=");
				String vlaue = keyValue.length == 2 && keyValue[1] != null ? URLEncoder.encode(keyValue[1], charset)
						: "";
				if (newParameter.length() == 0) {
					newParameter.append(keyValue[0]).append("=").append(vlaue);
				}
				else {
					newParameter.append("&").append(keyValue[0]).append("=").append(vlaue);
				}
			}

			return url.substring(0, parameterIndex) + "?" + newParameter;
		}
	}

}

1. 创建key
	在MOM平台中`系统管理-授权管理-三方API密钥`中创建密钥。
	![[Pasted image 20250403090114.png]]
2. 创建成功后会弹出一个提示框，保存好其中的appId,appSecret。
	![[Pasted image 20250403090233.png]]
3. 如果appId，appSecret忘记可以通过查看密钥功能查询对应的密钥
	![[Pasted image 20250403090354.png]]
4. 以下为使用appId，appSecret来调用公共API平台接口的示例。
```java
package com.cnatii.mom.third.controller.api;  
  
import cn.hutool.core.date.LocalDateTimeUtil;  
import cn.hutool.crypto.SecureUtil;  
import cn.hutool.http.HttpRequest;  
import cn.hutool.http.HttpResponse;  
import com.alibaba.fastjson2.JSON;  
import com.alibaba.fastjson2.JSONObject;  
import lombok.extern.slf4j.Slf4j;  
import org.junit.jupiter.api.Test;  
import org.springframework.boot.test.context.SpringBootTest;  
  
import java.time.LocalDateTime;  
  
  
@SpringBootTest  
@Slf4j  
class SyncUserControllerTest {  
  
  
    private static final String APP_ID = "1877898484231626752";  
  
    private static final String APP_SECRET = "MTg3Nzg5ODQ4NDIzMTYyNjc1Mg==";  
  
    private static final String url = "http://localhost:8000/third/api/syncUser/getSyncUserInfo";  
  
    @Test  
    void getSyncUserInfo() {  
        //获取当前时间戳  
        String timestamp = String.valueOf(System.currentTimeMillis());  
        //组装鉴权头部  
        String apiSign = SecureUtil.md5(APP_ID + APP_SECRET + timestamp);  
        //组装报文  
        String startTime = LocalDateTimeUtil.format(LocalDateTimeUtil.beginOfDay(LocalDateTime.now()), "yyyy-MM-dd HH:mm:ss");  
        String endTime = LocalDateTimeUtil.format(LocalDateTimeUtil.endOfDay(LocalDateTime.now()), "yyyy-MM-dd HH:mm:ss");  
        JSONObject requestParam = new JSONObject();  
        requestParam.put("startTime", startTime);  
        requestParam.put("endTime", endTime);  
        //发送请求  
        HttpResponse httpResponse = HttpRequest.post(url)  
                .header("appId", APP_ID)  
                .header("timestamp", timestamp)  
                .header("apiSign", apiSign)  
                .body(JSON.toJSONString(requestParam)).execute();  
  
        if (httpResponse.isOk()) {  
            log.info("请求成功:{}, url:{}", httpResponse.body(), url);  
        }else {  
            log.error("请求失败:{}, url:{}", httpResponse.body(), url);  
        }  
    }  
}

```
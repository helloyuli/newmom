package com.cnatii.mom.common.log.config;

import com.cnatii.mom.common.log.util.AsyncManager;
import com.cnatii.mom.common.log.util.EsClientUtil;
import com.cnatii.mom.common.log.util.EsLogger;
import com.cnatii.mom.common.log.util.MesLogger;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.elasticsearch.client.RestHighLevelClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import com.cnatii.mom.common.log.util.Slf4jLogger;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * @className: ElasticSearchConfig
 * @description: ElasticSearchConfig
 * @author: zhuangwj
 * @date: 2021/11/10
 **/
@Slf4j
@Configuration
@ComponentScan({"com.cnatii.mom.common.log"})
public class ElasticSearchConfig {

    private static final int ADDRESS_LENGTH = 2;

    private static final String HTTP_SCHEME = "http";

    @Resource
    private EsIndexConfig config;

    @Resource
    private AsyncManager asyncManager;

    @Bean("mesLogger")
    public MesLogger mesLogger() {
        MesLogger mesLogger;
        try {
            RestHighLevelClient client = restHighLevelClient();
            if (client == null) {
                mesLogger = new Slf4jLogger();
            } else {
                EsClientUtil esClientUtil = new EsClientUtil(client);
                mesLogger = new EsLogger(esClientUtil, asyncManager);
            }
        } catch (Exception e) {
            log.error("es 连接失败" + e.getMessage(), e);
            mesLogger = new Slf4jLogger();
        }
        return mesLogger;
    }

    /**
     * 注册 rest高级客户端
     *
     * @return
     */
    @Bean
    public RestHighLevelClient restHighLevelClient() {
        try {
            HttpHost[] hosts = Arrays.stream(config.getUris().split(","))
                    .map(String::trim)
                    .map(this::makeHttpHost)
                    .filter(Objects::nonNull)
                    .toArray(HttpHost[]::new);
            final CredentialsProvider credentialsProvider;
            if (StringUtils.isEmpty(config.getUsername()) || StringUtils.isEmpty(config.getPassword())) {
                credentialsProvider = null;
            } else {
                credentialsProvider = new BasicCredentialsProvider();
                credentialsProvider.setCredentials(AuthScope.ANY,
                        new UsernamePasswordCredentials(config.getUsername(), config.getPassword()));
            }

            RestClientBuilder builder = RestClient.builder(hosts);
            builder.setHttpClientConfigCallback(requestConfig -> {
                requestConfig.setKeepAliveStrategy((response, context) -> TimeUnit.MINUTES.toMillis(3));
                if (credentialsProvider != null) {
                    requestConfig.setDefaultCredentialsProvider(credentialsProvider);
                }
                return requestConfig;
            });
            RestHighLevelClient restHighLevelClient = new RestHighLevelClient(builder);
            boolean ping = restHighLevelClient.ping(RequestOptions.DEFAULT);
            if (ping) {
                log.info("es 连接成功");
                return restHighLevelClient;
            } else {
                log.error("es 连接失败,ping失败");
            }

        } catch (Exception e) {
            log.error("es 连接失败{}", e.getMessage(), e);
        }
        return null;
    }

    private HttpHost makeHttpHost(String s) {
        assert StringUtils.isNotEmpty(s);
        String[] address = s.split(":");
        if (address.length == ADDRESS_LENGTH) {
            String ip = address[0];
            int port = Integer.parseInt(address[1]);
            return new HttpHost(ip, port, HTTP_SCHEME);
        } else {
            return null;
        }
    }

}

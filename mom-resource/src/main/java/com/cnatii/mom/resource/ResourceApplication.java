package com.cnatii.mom.resource;

import com.cnatii.mom.common.core.config.CompositePropertySourceFactory;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.starter.register.EsMapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableAsync;

import java.net.InetAddress;

/**
 * 资源服务
 *
 * @author Lion Li
 */
@PropertySource(value = {"api-application.properties"}, factory = CompositePropertySourceFactory.class)
@EnableFeignClients(basePackages = {"com.cnatii.mom.common.*.client"})
@ComponentScan({
        "com.cnatii.mom.common",
        "com.cnatii.mom.resource"
})
@EsMapperScan("com.cnatii.mom.resource.es.dao")
@Slf4j
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableAsync
public class ResourceApplication implements CommandLineRunner {

    @Autowired
    private Environment environment;

    public static void main(String[] args) {
        SpringApplication.run(ResourceApplication.class, args);

        // 启动完成日志输出
        String content = "(♥◠‿◠)ﾉﾞ  资源服务**RESOURCE**启动成功   ლ(´ڡ`ლ)ﾞ";
        log.info(getFormatLogString(content, 33, 1));
    }

    /**
     * 启动日志颜色自定义
     *
     * @param colour  颜色代号：背景颜色代号(41-46)；前景色代号(31-36)
     * @param type    样式代号：0无；1加粗；3斜体；4下划线
     * @param content 要打印的内容
     */
    private static String getFormatLogString(String content, int colour, int type) {
        boolean hasType = type != 1 && type != 3 && type != 4;
        if (hasType) {
            return String.format("\033[%dm%s\033[0m", colour, content);
        } else {
            return String.format("\033[%d;%dm%s\033[0m", colour, type, content);
        }
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("""
                ----------------------------------------------------------
                Application '{}' is running! Access URLs:
                Local: \t\thttp://localhost:{}
                External: \thttp://{}:{}
                Doc: \thttp://{}:{}/doc.html
                ----------------------------------------------------------""",
                environment.getProperty("spring.application.name"),
                environment.getProperty("server.port"),
                InetAddress.getLocalHost().getHostAddress(),
                environment.getProperty("server.port"),
                InetAddress.getLocalHost().getHostAddress(),
                environment.getProperty("server.port"));
    }
}

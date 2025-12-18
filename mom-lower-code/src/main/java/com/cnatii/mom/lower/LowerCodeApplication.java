package com.cnatii.mom.lower;

import com.cnatii.mom.common.core.config.CompositePropertySourceFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import java.net.InetAddress;

/**
 * 低码应用启动类
 *
 * @author WangY
 * @date 2023/08/29
 */
@PropertySource(value = {"api-application.properties"}, factory = CompositePropertySourceFactory.class)
@EnableFeignClients(basePackages = {"com.cnatii.mom.*"})
@ComponentScan({"com.cnatii.mom.*"})
@SpringBootApplication
@Slf4j
public class LowerCodeApplication implements CommandLineRunner {

    @Autowired
    private Environment environment;

    public static void main(String[] args) {
        SpringApplication.run(LowerCodeApplication.class, args);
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

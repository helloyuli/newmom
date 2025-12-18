package com.cnatii.mom.common.core.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 配置文件预加载的时候处理一些配置文件
 *
 * @author WangY
 * @date 2023/09/12
 */
@Slf4j
public class CompositePropertySourceFactory implements PropertySourceFactory {

    /**
     * jar中存在重名的properties配置
     */
    private static final String DUPLICATION_PROPERTIES = "api-application.properties";

    /**
     * 创建属性源
     *
     * @param name     名称
     * @param resource 资源
     * @return {@link PropertySource}<{@link ?}>
     * @throws IOException IOException
     */
    @Override
    public PropertySource<?> createPropertySource(String name, EncodedResource resource) throws IOException {

        String fileName = resource.getResource().getFilename();
        if (DUPLICATION_PROPERTIES.equalsIgnoreCase(fileName)) {
            //将重名配置的内容合并
            Map<String, Object> map = new HashMap<>();
            getPackageInsideResourcesByPattern(fileName).forEach(res -> {
                try {
                    PropertiesPropertySource source = new ResourcePropertySource(res);
                    map.putAll(source.getSource());
                } catch (IOException e) {
                    log.error("", e);
                }
            });
            return new MapPropertySource(fileName, map);
        }
        return name != null ? new ResourcePropertySource(name, resource) : new ResourcePropertySource(resource);
    }


    private List<Resource> getPackageInsideResourcesByPattern(String resourceName) throws IOException {
        String resourcePathPattern = ResourcePatternResolver.CLASSPATH_ALL_URL_PREFIX + resourceName;
        return Arrays.asList(new PathMatchingResourcePatternResolver().getResources(resourcePathPattern));
    }
}

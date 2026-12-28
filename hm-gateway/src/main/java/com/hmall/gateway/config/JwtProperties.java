package com.hmall.gateway.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.Resource;

import java.time.Duration;

@Data
@ConfigurationProperties(prefix = "hm.jwt")
public class JwtProperties {
    private Resource location; // 秘钥地址
    private String password; // 秘钥密码
    private String alias; // 秘钥别名
    private Duration tokenTTL = Duration.ofMinutes(10); // token有效期，默认为10分钟
}

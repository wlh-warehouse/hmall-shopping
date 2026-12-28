package com.hmall.cart.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
// ：将配置文件中以 hm.cart 为前缀的属性，自动绑定到这个类的同名字段上。
@ConfigurationProperties(prefix = "hm.cart") // 配置属性前缀，
public class CartProperties {
    private Integer maxAmount;
}

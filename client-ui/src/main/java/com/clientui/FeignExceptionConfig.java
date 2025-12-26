package com.clientui;

import com.clientui.exceptions.CustomErrorDecoder;
import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;

import java.util.Arrays;
import java.util.List;

@Configuration
public class FeignExceptionConfig {
    @Bean
    public CustomErrorDecoder mCustomErrorDecoder(){
        return new CustomErrorDecoder();
    }

    //@Bean
    //public ServiceInstanceListSupplier serviceInstanceListSupplier() {
        /*return new ServiceInstanceListSupplier() {
            @Override
            public String getServiceId() {
                return "ms-produit";
            }

            @Override
            public Flux<List<ServiceInstance>> get() {
                return Flux.just(Arrays.asList(
                        new DefaultServiceInstance(
                                "ms-produit-1",
                                "ms-produit",
                                "localhost",
                                9001,
                                false
                        ),
                        new DefaultServiceInstance(
                                "ms-produit-2",
                                "ms-produit",
                                "localhost",
                                9011,
                                false
                        )
                ));
            }
        };*/
    //}
}

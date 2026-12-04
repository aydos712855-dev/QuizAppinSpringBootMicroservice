package com.baiburin.api_gateway;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class GatewayConfig {

    @Bean
    @LoadBalanced
    public RestClient.Builder loadBalancedRestClientBuilder() {
        return RestClient.builder()
                .requestFactory(new SimpleClientHttpRequestFactory());
    }

    @Bean
    public RouterFunction<ServerResponse> quizServiceRoute() {
        return GatewayRouterFunctions.route("quiz-service")
                .route(RequestPredicates.path("/quiz-service/**"),
                        HandlerFunctions.http())
                .before(BeforeFilterFunctions.adaptCachedBody())
                .before(BeforeFilterFunctions.uri("lb://QUIZ-SERVICE"))
                .before(BeforeFilterFunctions.stripPrefix(1))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> questionServiceRoute() {
        return GatewayRouterFunctions.route("question-service")
                .route(RequestPredicates.path("/question-service/**"),
                        HandlerFunctions.http())
                .before(BeforeFilterFunctions.adaptCachedBody())
                .before(BeforeFilterFunctions.uri("lb://QUESTION-SERVICE"))
                .before(BeforeFilterFunctions.stripPrefix(1))
                .build();
    }
}

package tn.esprit.gateway.config;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.cloud.loadbalancer.core.RandomLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ReactorLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.support.LoadBalancerClientFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

/** Atelier 4 – Q3 : stratégie Random appliquée UNIQUEMENT au service "candidat". */
@Configuration
@LoadBalancerClient(name = "candidat", configuration = CandidatLoadBalancerConfig.RandomConfig.class)
public class CandidatLoadBalancerConfig {

    // Classe interne SANS @Configuration : elle ne doit pas être scannée globalement.
    public static class RandomConfig {
        @Bean
        public ReactorLoadBalancer<ServiceInstance> randomLoadBalancer(
                Environment environment, LoadBalancerClientFactory factory) {
            String name = environment.getProperty(LoadBalancerClientFactory.PROPERTY_NAME);
            return new RandomLoadBalancer(
                    factory.getLazyProvider(name, ServiceInstanceListSupplier.class), name);
        }
    }
}

package tn.esprit.gateway.config;

import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Configuration;

/** Atelier 4 - Q3 : strategie Random appliquee UNIQUEMENT au service "candidat". */
@Configuration
@LoadBalancerClient(name = "candidat", configuration = RandomConfig.class)
public class CandidatLoadBalancerConfig {
}
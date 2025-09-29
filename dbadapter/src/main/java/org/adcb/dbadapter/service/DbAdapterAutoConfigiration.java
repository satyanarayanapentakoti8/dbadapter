package org.adcb.dbadapter.service;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@ComponentScan(basePackages = "org.adcb.dbaadapter")
@EnableJpaRepositories(basePackages = "org.adcb.dbadapter.repository")
@EntityScan(basePackages = "org.adcb.dbadapter.entity")
public class DbAdapterAutoConfigiration {

}

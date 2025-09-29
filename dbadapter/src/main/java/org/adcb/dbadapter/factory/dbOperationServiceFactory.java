package org.adcb.dbadapter.factory;


import org.adcb.dbadapter.entity.BaseEntity;
import org.adcb.dbadapter.repository.BaseRepository;
import org.adcb.dbadapter.service.DbOperationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.beans.Introspector;
@Component
public class DbOperationServiceFactory {

    public static final String REPOSITORY = "Repository";

    @Autowired
    private ApplicationContext applicationContext;

    public <T extends BaseEntity<Long>> DbOperationService<T> getDbOperationService(Class<T> entityClass) {
        return new DbOperationService<>(getBaseRepository(entityClass));
    }

    @SuppressWarnings("unchecked")
    public <T extends BaseEntity<Long>> BaseRepository<T, Long> getBaseRepository(Class<T> entityClass) {
        String repositoryBeanName = Introspector.decapitalize(entityClass.getSimpleName() + REPOSITORY);
        BaseRepository<T, Long> repository =
                (BaseRepository<T, Long>) applicationContext.getBean(repositoryBeanName);
        return repository;
    }
}
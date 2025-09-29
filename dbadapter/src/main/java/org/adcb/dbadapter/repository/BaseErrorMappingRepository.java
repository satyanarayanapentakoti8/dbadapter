package org.adcb.dbadapter.repository;



import org.adcb.dbadapter.entity.BaseErrorMapping;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface BaseErrorMappingRepository extends BaseRepository<BaseErrorMapping, Long> {
}

package org.adcb.dbadapter.repository;

import org.adcb.dbadapter.entity.BaseProperty;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface BasePropertyRepository extends BaseRepository<BaseProperty, Long> {

    public BaseProperty findByKeyName(String keyName);

    public BaseProperty findByKeyNameAndStatus(String keyName, String status);

    default BaseProperty findActiveByKeyName(String keyName) {
        return findByKeyNameAndStatus(keyName, "A");
    }
}

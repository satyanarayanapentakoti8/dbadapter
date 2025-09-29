package org.adcb.dbadapter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "RB_PROPERTY")
public class BaseProperty extends BaseEntity<Long> {

    private static final long serialVersionUID = -3980642872229531051L;

    @Id
    @Column(name = "KEY_NAME")
    private String keyName;

    @Column(name = "KEY_VALUE")
    private String keyValue;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "MAKER_KEY")
    private String makerKey;

    @Column(name = "MAKER_DATE")
    private Date makerDate;

    @Column(name = "CHECKER_KEY")
    private String checkerKey;

    @Column(name = "CHECKER_DATE")
    private Date checkerDate;

    @Column(name = "SEND_TO_CLIENT")
    private String sendToClient;

    @Column(name = "IS_APP_INIT")
    private String isAppInit;
}
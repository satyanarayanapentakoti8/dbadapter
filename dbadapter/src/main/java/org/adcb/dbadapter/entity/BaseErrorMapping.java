package org.adcb.dbadapter.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="RB_ERROR_MAPPING")
public class BaseErrorMapping extends BaseEntity<Long> {
  @Id
    @Column(name = "ERROR_CODE")
    private String errorCode;

    @Column(name = "ERROR_MESSAGE")
    private String errorMessage;

    @Column(name ="ERROR_MESSAGE_AR")
    private String errorMessageAr;

    @Column(name ="SEND_TO_CLIENT")
    private String sendToClient;

    @Column(name ="Remarks")
    private String remarks;

    @Column(name ="Maker_Date")
    private  String makerDate;

    @Column(name ="Checker_Key")
    private String checkerKey;

    @Column(name ="Checker_Date")
    private  String checkerdate;

}

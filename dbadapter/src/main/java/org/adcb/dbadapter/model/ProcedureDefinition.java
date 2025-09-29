package org.adcb.dbadapter.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class ProcedureDefinition {
    private String name;
    private String packageName;
    private String transactional;
    private String suppressErrorCode;
    private Map<String, String> input;
    private Map<String, String> output;

}

package com.fullstack.LearningSpringConfigMakeBeanAndQualifier.config.Controllers;

import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class SubjectB {
    private SubjectA subjectA;

    public SubjectB(SubjectA subjectA){
        this.subjectA=subjectA;
    }

}

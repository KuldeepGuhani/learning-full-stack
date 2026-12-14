package com.fullstack.LearningSpringConfigMakeBeanAndQualifier.config.Controllers;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class SubjectA {

    private SubjectB subjectB;

    public SubjectA(@Lazy  SubjectB subjectB){
        this.subjectB=subjectB;
    }
}

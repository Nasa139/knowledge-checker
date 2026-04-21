package com.epam.assessment.knowledge.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeBank {
    private List<KnowledgeElement> elements;

}

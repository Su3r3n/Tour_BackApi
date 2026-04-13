package com.backapi.tour_backapi.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AiQueryResponse {
    private String answer; // Текстовый ответ от ИИ
    private String advice; // Бизнес-совет (Recommendation)
    // private String generatedSql; // Можно добавить для отладки, чтобы видеть, какой SQL сгенерировала нейронка
}
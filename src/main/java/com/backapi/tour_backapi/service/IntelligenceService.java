package com.backapi.tour_backapi.service;

import com.backapi.tour_backapi.dto.AiQueryRequest;
import com.backapi.tour_backapi.dto.AiQueryResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class IntelligenceService {

    // В будущем здесь будет:
    // private final ChatClient chatClient;
    // private final JdbcTemplate jdbcTemplate;

    private static final String SYSTEM_SCHEMA_PROMPT = """
            Ты - RAG-Аналитик для Министерства Туризма. Твоя задача - отвечать на вопросы на основе базы данных.
            У нас есть следующие таблицы:
            1. transactions (id, license_plate, people_count, amount, status, payment_token) - въезды через шлагбаум.
            2. tourist_profiles (id, payment_token, license_plate, people_count) - профили туристов.
            3. rest_point_orders (id, item_name, amount, tourist_profile_id) - покупки внутри маршрута.
            
            Проанализируй запрос пользователя, сгенерируй SQL (в уме), "выполни" его и дай:
            1. Точный ответ с цифрами.
            2. Бизнес-совет для увеличения прибыли.
            """;

    public AiQueryResponse processStateOfficialQuery(AiQueryRequest request) {
        log.info("Получен запрос в аналитику от государства: {}", request.getQuestion());

        // ТУТ БУДЕТ ВАША ИНТЕГРАЦИЯ СО SPRING AI:
        // 1. Отправляем SYSTEM_SCHEMA_PROMPT + request.getQuestion() в LLM.
        // 2. LLM генерирует SQL (Text-to-SQL).
        // 3. Выполняем SQL через jdbcTemplate.queryForList(...).
        // 4. Отправляем результаты обратно в LLM с просьбой "Сделай красивый вывод".

        // А пока мы делаем заглушку (Mock), имитирующую работу LLM для вашего UI:
        String mockAnswer = String.format("По вашему запросу '%s': За сегодня зафиксировано 145 машин через шлагбаум. " +
                "Суммарная базовая выручка составила 217,500 сом. В Rest Points совершено 40 покупок на сумму 35,000 сом. " +
                "Узнаваемость туристов (склейка профилей) составила 65%%.", request.getQuestion());
                
        String mockAdvice = "Спрос в Rest Points превышает предложение в обеденное время. " +
                "Рекомендуем запустить push-уведомления через PWA о скидке 15% на аренду лошадей после 16:00, чтобы разгрузить пиковые часы.";

        return AiQueryResponse.builder()
                .answer(mockAnswer)
                .advice(mockAdvice)
                .build();
    }
}
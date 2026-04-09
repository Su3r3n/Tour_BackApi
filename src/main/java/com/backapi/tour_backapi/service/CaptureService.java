package com.backapi.tour_backapi.service;

import com.backapi.tour_backapi.entity.TouristProfile;
import com.backapi.tour_backapi.entity.Transaction;
import com.backapi.tour_backapi.enums.TransactionStatus;
import com.backapi.tour_backapi.repository.TouristProfileRepository;
import com.backapi.tour_backapi.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CaptureService {

    private final TransactionRepository transactionRepository;
    private final TouristProfileRepository touristProfileRepository;
    
    // Фиксированная стоимость въезда с человека (для примера)
    private static final BigDecimal PRICE_PER_PERSON = new BigDecimal("500.00");

    /**
     * Шаг 1: Камера считала номер (LPR) + егерь указал количество людей.
     * Возвращаем QR-код для оплаты.
     */
    public String registerEntryAndGenerateQr(String licensePlate, int peopleCount) {
        log.info("Регистрация на шлагбауме: авто {}, людей: {}", licensePlate, peopleCount);

        Transaction transaction = new Transaction();
        transaction.setLicensePlate(licensePlate);
        transaction.setPeopleCount(peopleCount);
        transaction.setAmount(PRICE_PER_PERSON.multiply(new BigDecimal(peopleCount)));
        transaction.setStatus(TransactionStatus.PENDING);

        // Сохраняем в БД. Благодаря GenerationType.UUID, ID сгенерируется автоматически
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        // Формируем ссылку, в которой зашит ID нашей транзакции
        return "https://mock-bank.com/pay/qr?trx_id=" + savedTransaction.getId();
    }

    /**
     * Шаг 2: Webhook от банка после того, как турист отсканировал QR и оплатил.
     * Самый важный метод для СЛОЯ 2.
     */
    public void processPaymentCallback(UUID transactionId, String securePaymentToken) {
        log.info("Оплата прошла успешно! Токен карты: {}", securePaymentToken);

        // 1. Находим транзакцию (или выбрасываем ошибку, если такой нет)
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Транзакция не найдена: " + transactionId));

        // 2. Обновляем статус транзакции
        transaction.setStatus(TransactionStatus.PAID);
        transaction.setPaymentToken(securePaymentToken);
        transactionRepository.save(transaction);

        // 3. СОЗДАЕМ ИЛИ ОБНОВЛЯЕМ ПРОФИЛЬ ТУРИСТА
        // Если турист уже платил этой картой, находим его. Если нет - создаем нового.
        TouristProfile profile = touristProfileRepository.findByPaymentToken(securePaymentToken)
                .orElse(new TouristProfile());
                
        profile.setPaymentToken(securePaymentToken);
        profile.setLicensePlate(transaction.getLicensePlate());
        profile.setPeopleCount(transaction.getPeopleCount());
        touristProfileRepository.save(profile);
    }
}

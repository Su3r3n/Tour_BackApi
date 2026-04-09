package com.backapi.tour_backapi.service;

import com.backapi.tour_backapi.dto.RestPointPurchaseRequest;
import com.backapi.tour_backapi.dto.RestPointPurchaseResponse;
import com.backapi.tour_backapi.entity.RestPointOrder;
import com.backapi.tour_backapi.entity.TouristProfile;
import com.backapi.tour_backapi.repository.RestPointOrderRepository;
import com.backapi.tour_backapi.repository.TouristProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RestPointService {

    private final TouristProfileRepository touristProfileRepository;
    private final RestPointOrderRepository restPointOrderRepository;

    public RestPointPurchaseResponse processPurchase(RestPointPurchaseRequest request) {
        log.info("Новая покупка в Rest Point: {} на сумму {}", request.getItemName(), request.getAmount());

        // 1. Ищем туриста по токену карты (ТА САМАЯ МАГИЯ СКЛЕЙКИ)
        Optional<TouristProfile> profileOpt = touristProfileRepository.findByPaymentToken(request.getSecurePaymentToken());

        RestPointOrder order = new RestPointOrder();
        order.setItemName(request.getItemName());
        order.setAmount(request.getAmount());

        String message = "Оплата успешна!";
        String crossSellOffer;

        if (profileOpt.isPresent()) {
            TouristProfile profile = profileOpt.get();
            log.info("МАГИЯ! Мы узнали туриста. Авто: {}, Людей: {}", profile.getLicensePlate(), profile.getPeopleCount());

            order.setTouristProfile(profile); // Привязываем покупку к профилю
            
            // Кастомизируем сообщение, показывая вау-эффект
            message = String.format("Оплата успешна! Спасибо, что приехали на %s.", profile.getLicensePlate());
            
            // Генерируем умный кросс-селл на основе количества людей в машине!
            crossSellOffer = String.format("В 500 метрах свободны лошади. Забронировать %d лошадей для вашей компании всего за %d сом?", 
                    profile.getPeopleCount(), profile.getPeopleCount() * 1000);
        } else {
            log.info("Неизвестный турист. Сохраняем анонимный заказ.");
            crossSellOffer = "Хотите прокатиться на лошади? Скидка 10% при бронировании сейчас!";
        }

        restPointOrderRepository.save(order);

        return RestPointPurchaseResponse.builder()
                .success(true)
                .message(message)
                .crossSellOffer(crossSellOffer)
                .build();
    }
}
package com.backapi.tour_backapi.controller;

import com.backapi.tour_backapi.dto.EntryRegistrationRequest;
import com.backapi.tour_backapi.dto.PaymentCallbackRequest;
import com.backapi.tour_backapi.service.CaptureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/capture") // Использовать v1 в пути - хорошая практика для версионирования API
@RequiredArgsConstructor
public class CaptureController {

    private final CaptureService captureService;

    /**
     * Эндпоинт для планшета Егеря (Watcher) для регистрации нового въезда.
     * @param request DTO с номером машины и количеством людей.
     * @return Строка, содержащая URL для QR-кода на оплату.
     */
    @PostMapping("/register-entry")
    public ResponseEntity<String> registerEntry(@RequestBody EntryRegistrationRequest request) {
        String qrCodeUrl = captureService.registerEntryAndGenerateQr(
            request.getLicensePlate(),
            request.getPeopleCount()
        );
        return ResponseEntity.ok(qrCodeUrl);
    }

    /**
     * Вебхук-эндпоинт для платежного шлюза, который будет вызван после успешной оплаты.
     * @param request DTO с ID транзакции и токеном карты.
     */
    @PostMapping("/payment-callback")
    @ResponseStatus(HttpStatus.OK) // Всегда возвращаем 200 OK, если запрос дошел
    public void handlePaymentCallback(@RequestBody PaymentCallbackRequest request) {
        captureService.processPaymentCallback(
            request.getTransactionId(),
            request.getSecurePaymentToken()
        );
    }
}
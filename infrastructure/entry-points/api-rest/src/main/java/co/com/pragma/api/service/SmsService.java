package co.com.pragma.api.service;

import co.com.pragma.api.dto.SmsRequest;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SmsService {
    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String phoneNumber;

    public void enviarSms(SmsRequest request) {
        Twilio.init(accountSid, authToken);

        Message.creator(
                new com.twilio.type.PhoneNumber(request.getTelefonoDestino()),
                new com.twilio.type.PhoneNumber(phoneNumber),
                request.getMensaje()
        ).create();

        log.info("SMS enviado a {} con mensaje: {}", request.getTelefonoDestino(), request.getMensaje());
    }
}

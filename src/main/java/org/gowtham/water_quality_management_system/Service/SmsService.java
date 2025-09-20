package org.gowtham.water_quality_management_system.Service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import org.gowtham.water_quality_management_system.Config.TwilioConfig;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    private final TwilioConfig config;

    public SmsService(TwilioConfig config) {
        this.config = config;
        Twilio.init(config.getAccountSid(), config.getAuthToken());
    }

    public String sendSms(String to, String messageBody) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("+");
        stringBuilder.append(to);
        Message message = Message.creator(
                new com.twilio.type.PhoneNumber(stringBuilder.toString()),       // Recipient
                new com.twilio.type.PhoneNumber(config.getPhoneNumber()), // From (Twilio number)
                messageBody
        ).create();

        return message.getSid();
    }
}

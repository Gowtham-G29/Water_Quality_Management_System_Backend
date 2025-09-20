package org.gowtham.water_quality_management_system.Service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Call;
import com.twilio.type.PhoneNumber;
import org.gowtham.water_quality_management_system.Config.TwilioConfig;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URISyntaxException;

@Service
public class CallService {

    private final TwilioConfig config;

    public CallService(TwilioConfig config) {
        this.config = config;
        Twilio.init(config.getAccountSid(), config.getAuthToken());
    }

    public String makeCall(String to) throws URISyntaxException {
        String base = "https://gowtham-g29.github.io/twiml-Voice/";
        URI twimlUri = new URI(base);
        try {
            Call call = Call.creator(
                    new PhoneNumber(to),                        // Recipient
                    new PhoneNumber(config.getPhoneNumber()),   // From (Twilio number)
                    twimlUri
            ).create();

            return call.getSid();
        } catch (Exception e) {
            return "Error making call: " + e.getMessage();
        }
    }
}

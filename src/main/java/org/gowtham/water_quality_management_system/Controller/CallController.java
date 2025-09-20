package org.gowtham.water_quality_management_system.Controller;

import org.gowtham.water_quality_management_system.Service.CallService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URISyntaxException;

@RestController
@RequestMapping("/api/call")
public class CallController {

    private final CallService callService;

    public CallController(CallService callService) {
        this.callService = callService;
    }

    @PostMapping("/make")
    public String makeCall(@RequestParam String to) throws URISyntaxException {
        return callService.makeCall(to);
    }
}


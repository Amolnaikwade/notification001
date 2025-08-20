package com.we2win.controller;

import org.springframework.web.bind.annotation.*;
import com.we2win.model.UrlResponse;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/url")
public class UrlController {

    // temporary storage (in-memory)
    private String currentUrl = "https://we2win.xyz";

    // ✅ GET - fetch current URL
    @GetMapping
    public UrlResponse getUrl() {
        return new UrlResponse(currentUrl);
    }

    // ✅ POST - update URL (from Postman or frontend)
    @PostMapping
    public UrlResponse setUrl(@RequestBody UrlResponse newUrl) {
        this.currentUrl = newUrl.getUrl();
        return new UrlResponse(currentUrl);

    }
}

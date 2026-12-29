package com.swamy.mobile_shop;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MobileController {

    private final MobileRepository repository;

    public MobileController(MobileRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/mobiles")
    public List<Mobile> getAllMobiles() {
        return repository.findAll();
    }

    @PostMapping("/mobiles")
    public Mobile addMobile(@RequestBody Mobile mobile) {
        return repository.save(mobile);
    }
}
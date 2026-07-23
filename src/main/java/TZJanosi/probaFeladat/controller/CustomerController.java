package TZJanosi.probaFeladat.controller;

import TZJanosi.probaFeladat.service.Service;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("")

public class CustomerController {
    private Service service;


    @GetMapping("/who-am-i")
    public ResponseEntity<String> profile(
            Authentication authentication) {

        return ResponseEntity.ok(
                authentication.getName()
        );
    }


    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    @GetMapping("/restaurants ")
    public List<String> findAllRestaurants(){
        return service.findAllRestaurants();

    }
}

package jp.ecuacion.codesnippets.springboot.order;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
  @PostMapping("/orders")
  public String create(@Valid @RequestBody OrderRequest request) {
    return "ok";
  }
}

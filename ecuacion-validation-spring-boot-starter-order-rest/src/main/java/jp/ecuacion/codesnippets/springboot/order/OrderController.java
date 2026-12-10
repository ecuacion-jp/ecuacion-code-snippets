package jp.ecuacion.codesnippets.springboot.order;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

  private final OrderService orderService;

  public OrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  /** Validates the request body with {@code @Valid}: errors as MethodArgumentNotValidException. */
  @PostMapping("/orders")
  public String create(@Valid @RequestBody OrderRequest request) {
    return "ok";
  }

  /** Lets the service validate the request: errors as ConstraintViolationException. */
  @PostMapping("/orders/via-service")
  public String createViaService(@RequestBody OrderRequest request) {
    orderService.place(request);
    return "ok";
  }
}

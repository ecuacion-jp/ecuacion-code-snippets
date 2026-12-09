package jp.ecuacion.codesnippets.springboot.booking;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BookingController {

  @GetMapping("/booking")
  public String show(@ModelAttribute BookingForm form) {
    return "booking";
  }

  @PostMapping("/booking")
  public String book(@Valid @ModelAttribute BookingForm form, BindingResult result) {
    if (result.hasErrors()) {
      return "booking";
    }
    return "booked";
  }
}

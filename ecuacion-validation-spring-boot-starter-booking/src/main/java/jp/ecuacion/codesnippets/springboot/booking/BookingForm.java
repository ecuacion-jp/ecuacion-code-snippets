package jp.ecuacion.codesnippets.springboot.booking;

import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDate;
import jp.ecuacion.lib.validation.constraints.LessThan;
import jp.ecuacion.lib.validation.constraints.NotEmptyWhen;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

@LessThan(propertyPath = "checkIn", baselinePropertyPath = "checkOut")
@NotEmptyWhen(propertyPath = "companyName", conditionPropertyPath = "corporate",
    conditionValueBoolean = true)
public class BookingForm {

  @NotEmpty
  private String guestName;

  @DateTimeFormat(iso = ISO.DATE)
  private LocalDate checkIn;

  @DateTimeFormat(iso = ISO.DATE)
  private LocalDate checkOut;

  private boolean corporate;

  private String companyName;

  public String getGuestName() {
    return guestName;
  }

  public void setGuestName(String guestName) {
    this.guestName = guestName;
  }

  public LocalDate getCheckIn() {
    return checkIn;
  }

  public void setCheckIn(LocalDate checkIn) {
    this.checkIn = checkIn;
  }

  public LocalDate getCheckOut() {
    return checkOut;
  }

  public void setCheckOut(LocalDate checkOut) {
    this.checkOut = checkOut;
  }

  public boolean isCorporate() {
    return corporate;
  }

  public void setCorporate(boolean corporate) {
    this.corporate = corporate;
  }

  public String getCompanyName() {
    return companyName;
  }

  public void setCompanyName(String companyName) {
    this.companyName = companyName;
  }
}

package jp.ecuacion.codesnippets.validation.classlevelvavlidator;

import jp.ecuacion.lib.validation.constraints.LessThan;

@LessThan(propertyPath = "outbound.departure", baselinePropertyPath = "inbound.departure",
    message = "往路の出発日時は、復路の出発日時より前にしてください。")
public record TripWithMessage(Flight outbound, Flight inbound) {

}

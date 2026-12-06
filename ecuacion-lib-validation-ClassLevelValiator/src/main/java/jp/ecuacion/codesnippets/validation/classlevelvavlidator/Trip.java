package jp.ecuacion.codesnippets.validation.classlevelvavlidator;

import jp.ecuacion.lib.core.annotation.ItemNameKeyClass;
import jp.ecuacion.lib.validation.constraints.LessThan;

@LessThan(propertyPath = "outbound.departure", baselinePropertyPath = "inbound.departure")
public record Trip(@ItemNameKeyClass("flight") Flight outbound,
    @ItemNameKeyClass("flight") Flight inbound) {

}

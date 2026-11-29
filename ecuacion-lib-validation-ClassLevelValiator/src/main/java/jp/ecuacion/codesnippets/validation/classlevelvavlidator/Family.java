package jp.ecuacion.codesnippets.validation.classlevelvavlidator;

import jp.ecuacion.lib.core.annotation.ItemNameKeyClass;
import jp.ecuacion.lib.validation.constraints.LessThan;

@LessThan(propertyPath = "littleBrother.age", baselinePropertyPath = "bigBrother.age")
public record Family(@ItemNameKeyClass("person") Person bigBrother,
    @ItemNameKeyClass("person") Person littleBrother) {

}

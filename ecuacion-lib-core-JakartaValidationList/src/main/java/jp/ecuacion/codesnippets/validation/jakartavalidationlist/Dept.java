package jp.ecuacion.codesnippets.validation.jakartavalidationlist;

import jakarta.validation.Valid;
import java.util.List;
import jp.ecuacion.lib.core.annotation.ItemNameKeyClass;

public record Dept(String name,
    @ItemNameKeyClass("employee") List<@Valid Employee> employeeList) {

}

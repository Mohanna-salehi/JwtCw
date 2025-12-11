package ir.intellij.jwtcw.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

@MappedSuperclass
@Getter
public class BaseEntity<ID extends Number> {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private ID id;
}

package com.git.flimnk.professorEscolaFormacaoService.domain.vo;

import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.DomainException;
import com.git.flimnk.professorEscolaFormacaoService.infra.Exception.ErrorCode;
import jakarta.persistence.Embeddable;
import lombok.NoArgsConstructor;

import java.util.Objects;
import java.util.regex.Pattern;
@NoArgsConstructor
@Embeddable
public class Email {


    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE);

    private String endereco;

    public Email(String endereco) {


        if (!isValid(endereco)) {
            throw new DomainException(ErrorCode.EMAIL_INVALIDO);
        }
        

        this.endereco = endereco.toLowerCase();
    }
    
    private boolean isValid(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public String getEndereco() {
        return endereco;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Email email = (Email) o;
        return Objects.equals(endereco, email.endereco);
    }

    @Override
    public String toString() {
        return "Email{" +
                "endereco='" + endereco + '\'' +
                '}';
    }
    @Override
    public int hashCode() {
        return Objects.hash(endereco);
    }
}
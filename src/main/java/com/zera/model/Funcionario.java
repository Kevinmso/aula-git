package com.zera.model;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public abstract class Funcionario {
      private String nome;
      private LocalDate dataNascimento;
      private LocalDate dataAdmissao;
      private String cpf;
}
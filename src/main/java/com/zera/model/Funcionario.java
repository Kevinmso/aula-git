package com.zera.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public abstract class Funcionario {
      private String nome;
      private LocalDate dataNascimento;
      private LocalDate dataAdmissao;
      private String cpf;
}

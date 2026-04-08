package com.br.crud.service;

import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus
public enum StatusProduto {
    Disponivel,
    Inativo,
    Esgotado,

}

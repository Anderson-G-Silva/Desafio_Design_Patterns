package dio.Desafio_Design_Patterns.service;

import dio.Desafio_Design_Patterns.model.Banks;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "brasilapi", url = "https://brasilapi.com.br/api/banks/v1")
public interface BankService {
    @GetMapping("/{code}")
    Banks checkBank(@PathVariable("code") Integer code);
}



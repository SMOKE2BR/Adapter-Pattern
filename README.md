# Adapter Pattern - Java

Este projeto demonstra o uso do **padrão de projeto Adapter** em Java, aplicado a um sistema de pagamentos em diferentes moedas.

## 📌 Estrutura


  ***DIAGRAMA DE CLASSES***

<img width="3127" height="1337" alt="603083524-bb060413-1d4f-457d-9a0b-d954b91fe841" src="https://github.com/user-attachments/assets/50093bef-254f-4981-af05-a217d4ec7950" />
  


- **Interface**
  - `IPagamento` → define os métodos comuns para qualquer forma de pagamento (`pagar` e `getValorPago`).

- **Classe concreta**
  - `PagamentoReais` → implementação direta de pagamento em reais.

- **Classe existente (incompatível)**
  - `PagamentoDolares` → trabalha apenas com dólares, possuindo métodos específicos (`pagarEmDolares` e `getValorEmDolares`).

- **Adapter**
  - `PagamentoDolaresAdapter` → adapta `PagamentoDolares` para a interface `IPagamento`, convertendo valores de reais para dólares com base em uma cotação fixa.

- **Classe de execução**
  - `Main` → demonstra pagamentos em reais e em dólares através do adapter.

## 🚀 Como executar

1. Abra o projeto no **IntelliJ IDEA**.
2. Certifique-se de que os arquivos estão em `src/adapter`.
3. Execute a classe `Main`.

## 💻 Saída esperada

Pagamento realizado em reais: R$100.0
Valor pago em reais: R$100.0
Pagamento realizado em dólares: $20.0
Valor pago convertido em reais: R$100.0


## 🎯 Objetivo

O padrão **Adapter** permite que classes com interfaces incompatíveis trabalhem juntas.  
Neste exemplo, o `PagamentoDolaresAdapter` converte pagamentos em reais para dólares e vice-versa, permitindo que o sistema trate ambos os casos de forma uniforme através da interface `IPagamento`.

# Conversor de Moedas Java

## Descrição

Este projeto é um **conversor de moedas** desenvolvido em **Java 11**, utilizando **Gson** para manipulação de JSON e consumindo a **API ExchangeRate** para obter taxas de câmbio atualizadas.  
O usuário pode converter valores entre seis moedas selecionadas, com interface textual interativa via console.

---

## Moedas Disponíveis

| Código | Moeda                |
|--------|--------------------|
| ARS    | Peso argentino      |
| BOB    | Boliviano boliviano |
| BRL    | Real brasileiro     |
| CLP    | Peso chileno        |
| COP    | Peso colombiano     |
| USD    | Dólar americano     |

---

## Funcionalidades

- Consulta de taxas de câmbio em tempo real via API
- Filtragem das moedas selecionadas
- Conversão entre qualquer par de moedas filtradas
- Menu interativo com loop para múltiplas conversões

---

## Tecnologias

- **Java 11**
- **Gson** (JSON)
- **API ExchangeRate**
- **Scanner** (entrada do usuário)

---

## Estrutura do Projeto

```
br/com/ildm/
│
├─ api/
│   └─ ExchangeRateClient.java
├─ model/
│   └─ ExchangeRateResponse.java
├─ service/
│   └─ ExchangeRateService.java
├─ util/
│   └─ CurrencyConverter.java
└─ main/
    └─ Main.java

```


## Como Executar

Clone o repositório:

```bash
git clone <URL_DO_REPOSITORIO>
cd conversor-de-moedas
```

```bash
Compile os arquivos Java:
javac -d out src/br/com/ildm/**/*.java
```

```bash

Execute o programa:
java -cp out br.com.ildm.main.Main
```

```
=== Conversor de Moedas ===
1) ARS
2) BOB
3) BRL
4) CLP
5) COP
6) USD
0) Sair

Escolha a moeda de origem: 3
Escolha a moeda de destino: 6
Digite o valor: 100
100.00 BRL = 19.17 USD
```
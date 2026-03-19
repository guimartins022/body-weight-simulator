## Body Weight Simulator

Simulador em Java que representa a variação de peso de uma pessoa com base em hábitos do dia a dia, alimentação e corrida.

O sistema diferencia perfis (atleta e sedentário), aplicando comportamentos distintos para cada um.

---

## Funcionalidades

- Criação de pessoas com nome e peso
- Consumo de diferentes tipos de comida
- Simulação de corrida com impacto no peso
- Diferença de comportamento entre atleta e sedentário
- Cálculo de perda de peso baseado em atividade física

---

## Conceitos aplicados

- Programação Orientada a Objetos (POO)
- Herança
- Polimorfismo
- Encapsulamento

---

## Estrutura

- `Pessoa` → classe pai com comportamentos gerais  
- `Atleta` e `Sedentario` → especializações com regras diferentes  
- `Comida` → classe base para alimentos  
- `Arroz`, `Feijao` e `Sorvete` → tipos específicos de comida  
- `Sistema` → execução do programa  

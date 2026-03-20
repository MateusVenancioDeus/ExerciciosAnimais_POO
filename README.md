# 🐾 Sistema de Animais em Java (POO)

Este projeto é um exemplo simples de **Programação Orientada a Objetos (POO)** em Java, demonstrando conceitos como:

* Abstração
* Herança
* Polimorfismo
* Classes abstratas

---

## 📚 Estrutura do Projeto

O sistema é composto pelas seguintes classes:

### 🔹 `Animal` (Classe Abstrata)

* Define atributos e comportamentos comuns a todos os animais
* Possui:

  * Atributo `nome`
  * Método concreto `dormir()`
  * Método abstrato `fazerSom()`

---

### 🐶 `Cachorro`

* Herda de `Animal`
* Implementa o método `fazerSom()`
* Saída: **"Au Au!"**

---

### 🐱 `Gato`

* Herda de `Animal`
* Implementa o método `fazerSom()`
* Saída: **"Miau!"**

---

### ▶️ `Main`

* Classe principal do sistema
* Cria uma lista de animais (`ArrayList`)
* Adiciona cães e gatos
* Percorre a lista e executa:

  * Nome do animal
  * Método `dormir()`
  * Método `fazerSom()`

---

## 🚀 Execução

### 1. Compile os arquivos:

```bash
javac *.java
```

### 2. Execute o programa:

```bash
java Main
```

---

## 💻 Exemplo de Saída

```text
Chamando: Luck
Luck está dormindo.
Luck diz: Au Au!

Chamando: Teddy
Teddy está dormindo.
Teddy diz: Au Au!

Chamando: Jasmim
Jasmim está dormindo.
Jasmim diz: Miau!

Chamando: Polaroid
Polaroid está dormindo.
Polaroid diz: Miau!
```

---

## 🧠 Conceitos Aplicados

* **Abstração:** Uso da classe abstrata `Animal`
* **Herança:** `Cachorro` e `Gato` herdam de `Animal`
* **Polimorfismo:** Uso de `ArrayList<Animal>` para armazenar diferentes tipos
* **Encapsulamento:** Uso de atributo protegido (`protected`)

---

## 📌 Possíveis Melhorias

* Adicionar novos tipos de animais
* Criar interface gráfica
* Implementar entrada de dados pelo usuário
* Separar em pacotes (`package`)

---

## 👨‍💻 Autor

Mateus Vitor

# PRODUTIVIDADE_IA.md

## 1. Código modernizado (Java 21)

**Código legado (Java 7/8):**

```java
List<Motorista> motoristas = getMotoristasDaEmpresa();

List<Motorista> habilitados = new ArrayList<>();

// Filtrando motoristas com CNH ativa
for (Motorista m : motoristas) {
    if (m.isCnhAtiva()) {
        habilitados.add(m);
    }
}

// Ordenando por tempo de casa (anos) usando Comparator anônimo
Collections.sort(habilitados, new Comparator<Motorista>() {
    @Override
    public int compare(Motorista m1, Motorista m2) {
        return Integer.compare(m1.getAnosEmpresa(), m2.getAnosEmpresa());
    }
});
```

**Código modernizado (Java 21 — Stream API + Method References):**

```java
List<Motorista> motoristas = getMotoristasDaEmpresa();

List<Motorista> habilitados = motoristas.stream()
        .filter(Motorista::isCnhAtiva)
        .sorted(Comparator.comparingInt(Motorista::getAnosEmpresa))
        .toList(); // disponível a partir do Java 16+
```

> Imports necessários: `java.util.Comparator` (o `java.util.stream.Collectors` não é
> mais obrigatório, pois `.toList()` substitui `.collect(Collectors.toList())`).

---

## 2. Relato do aprendizado

O insight mais importante foi entender que modernizar código não é só trocar sintaxe,
é trocar **quem é responsável pelo "como"**: no código legado, eu controlo manualmente
o loop, a condição e o estado da lista; na versão com Stream, eu apenas declaro **o que**
quero (filtrar, ordenar, coletar) e deixo a JVM decidir a implementação. Isso reduz bugs
de estado (como esquecer de inicializar a lista ou alterar o índice errado) e deixa o
código mais próximo da intenção de negócio do que da mecânica de execução. Além disso,
percebi que `Comparator.comparingInt` com *method reference* evita autoboxing
desnecessário do `Integer.compare` manual, algo que eu não pensaria em otimizar sozinho.

---

## 3. Prompt de desafio (etapa socrática)

Prompt inicial usado para gerar a tradução:

> "Atue como um engenheiro de software sênior especializado em Java. Tenho um código
> legado que usa Java 7 (for-each e Comparator anônimo) e preciso modernizá-lo para
> Java 21, utilizando Stream API e Method References. Reescreva o código, explique cada
> mudança realizada e por que a nova versão é mais segura e mais fácil de manter."

Prompt de desafio usado para testar meu próprio entendimento (sem pedir o código pronto):

> "Agora, explique-me: se eu quisesse que esse filtro também removesse motoristas que
> não possuem um Optional de seguro ativo, como eu alteraria essa Stream? Não me dê o
> código, explique-me a lógica."

**Resposta lógica obtida (resumo do raciocínio, sem código):** a condição extra deveria
ser combinada ao `.filter()` existente, verificando ao mesmo tempo que o `Optional` de
seguro não está vazio e que o valor contido nele está ativo — usando o método do
`Optional` que testa uma condição sobre o valor interno e retorna `false`
automaticamente quando vazio, evitando `isPresent()` + `get()` manual.

---

## 4. Captura de tela do VS Code

> ⚠️ **Adicione aqui a imagem** do seu VS Code mostrando o código modernizado da seção 1
> compilando sem erros (pode ser um `.png` arrastado para o repositório e referenciado
> como `![VS Code](./screenshot.png)`).

![VS Code](./screenshot.png)

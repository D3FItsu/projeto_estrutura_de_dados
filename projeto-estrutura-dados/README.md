
Curso: Análise e Desenvolvimento de Sistemas — ADS
Professor: George Mendes Marra
Aluno: Márcio Gabriel da silva avila
Tema escolhido: Gerenciador de tarefas com pilha de undo/redo

Programa de console em Java que gerencia uma lista de tarefas (adicionar, listar, mudar status,
remover, buscar e ordenar por prioridade). Cada ação que altera os dados é registrada em uma
pilha de undo, permitindo desfazer; as ações desfeitas vão para uma pilha de redo,
permitindo refazer.

Na segunda entrega, o projeto ganhou uma **fila de execução** (tarefas agendadas são executadas
na ordem em que foram agendadas) e um **histórico de tarefas concluídas** (lista encadeada).
Além disso, a parte em **C** demonstra ponteiros, alocação dinâmica de memória e uniões usando
o mesmo domínio (tarefas).

## Itens da ementa implementados

| Item da ementa | Linguagem | Onde está |
|----------------|-----------|-----------|
| Array | Java | `GerenciadorTarefas.java`: array de `Tarefa` com inserção, remoção (deslocamento), percurso, busca sequencial por título e ordenação por seleção por prioridade (N1) |
| Enum | Java | `modelos/StatusTarefa`, `modelos/Prioridade`, `modelos/TipoAcao` (N1) |
| Pilha | Java | `estruturas/Pilha.java`: `empilhar`, `desempilhar`, `consultarTopo`, `estaVazia`, `tamanho`, `limpar`. Usada duas vezes (undo e redo) (N1) |
| Métodos de programação modular | Java | `Main` só controla o menu e chama métodos pequenos; `util/Entrada.java` reúne a leitura do teclado; `GerenciadorTarefas` guarda as regras; cada estrutura fica em sua própria classe |
| Recursividade | Java | `estruturas/ListaEncadeada.java` (`buscarPorId` e `contar`) e `util/Relatorio.java` (`contarPorStatus`) |
| Tipos de dados estruturados | Java | `modelos/Tarefa`, `modelos/Acao`, `modelos/No` |
| Lista | Java | `estruturas/ListaEncadeada.java`: lista encadeada própria com inserção no fim, remoção por id e busca por id. Guarda o histórico de tarefas concluídas |
| Fila | Java | `estruturas/Fila.java`: fila própria (FIFO) com nós encadeados, `enfileirar`, `desenfileirar`, `consultarInicio`, `contem`. É a fila de execução de tarefas |
| Ponteiros | C | `c/src/ponteiros.c` |
| Alocação dinâmica de memória | C | `c/src/alocacao_dinamica.c` |
| Uniões | C | `c/src/unioes.c` |

## Como a recursividade, os ponteiros, a alocação dinâmica e as uniões foram aplicados

**Recursividade (Java)**
- `ListaEncadeada.buscarPorId` procura um id percorrendo a lista: se o nó atual é nulo, não achou
  (caso base); se o id bate, devolve; senão chama a si mesmo com o próximo nó.
- `ListaEncadeada.contar` devolve 1 + a contagem do resto da lista (caso base: nó nulo, devolve 0).
- `Relatorio.contarPorStatus` conta, posição por posição do array, quantas tarefas têm determinado
  status. É usada no relatório do menu (opção 16).

**Ponteiros (C)** — `ponteiros.c`
- Ponteiro básico (`&`, `*`) e alteração de variável pelo ponteiro.
- Função `trocar(int *a, int *b)` para trocar valores, algo que não funcionaria passando por cópia.
- Ponteiro para `struct` (operador `->`) para concluir e aumentar a prioridade de uma tarefa.
- Aritmética de ponteiros para percorrer um vetor de tarefas.
- Função que devolve um ponteiro (a tarefa de maior prioridade dentro do vetor).

**Alocação dinâmica (C)** — `alocacao_dinamica.c`
- Lista encadeada de tarefas: cada nó é criado com `malloc`, o nó removido é liberado com `free`,
  e `liberarLista` libera todos os nós no final (sem vazamento de memória).
- Vetor dinâmico: começa com capacidade 2 (`malloc`) e dobra com `realloc` quando enche;
  no final é liberado com `free`.

**Uniões (C)** — `unioes.c`
- O prazo de uma tarefa pode ser em dias (`int`), uma data (texto) ou um texto livre. Como só um
  vale por vez, usa-se uma `union Prazo`. Um `enum TipoPrazo` guarda qual campo está valendo.
- A demonstração mostra que a `union` ocupa menos espaço que os três campos separados e que
  gravar em um campo sobrescreve os outros.

## Menu do Java

| Opção | O que faz |
|-------|-----------|
| 1 a 6 | Adicionar, listar, mudar status, remover, buscar por título e ordenar por prioridade (array) |
| 7, 8, 9 | Desfazer, refazer e ver o topo das pilhas |
| 10, 11, 12 | Agendar tarefa (entra na fila), ver a fila e executar a próxima (marca como concluída e vai para o histórico) |
| 13, 14, 15 | Ver o histórico de concluídas, buscar no histórico por id e remover do histórico (lista) |
| 16 | Relatório de tarefas por status |
| 17 | Roda os testes das estruturas |

Observação: ao executar uma tarefa da fila, o desfazer/refazer é limpo, para não desfazer o status
de uma tarefa que já entrou no histórico.

## Testes

- **Java:** `TesteEstruturas` testa a pilha, a fila, a lista, a recursão e o gerenciador integrado,
  mostrando `[OK]` ou `[FALHOU]` para cada verificação e o total no final.
- **C:** o menu do `gerenciador` executa cada demonstração e mostra os resultados no console.

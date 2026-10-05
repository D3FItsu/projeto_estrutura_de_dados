# Projeto Estrutura de Dados I

Curso: Análise e Desenvolvimento de Sistemas — ADS
Professor: George Mendes Marra
Aluno: Márcio Gabriel da silva avila
Tema escolhido: Gerenciador de tarefas com pilha de undo/redo

## Descrição

Programa de console em Java que gerencia uma lista de tarefas (adicionar, listar, mudar status,
remover, buscar e ordenar por prioridade). Cada ação que altera os dados é registrada em uma
pilha de undo, permitindo desfazer, as ações desfeitas vão para uma pilha de redo,
permitindo refazer 

## Envios da N1 

| Item | Onde está |
|------|-----------|
| Array | `GerenciadorTarefas.java`: array de `Tarefa` com inserção, remoção (deslocamento), percurso, busca sequencial por título e ordenação por seleção (selection sort) por prioridade |
| Enum | `modelos/StatusTarefa`, `modelos/Prioridade`, `modelos/TipoAcao` |
| Pilha | `estruturas/Pilha.java`: implementação própria com `empilhar`, `desempilhar`, `consultarTopo`, `estaVazia`, `tamanho`, `limpar`. Usada duas vezes (undo e redo) |

## Estrutura

```
java/src/
├── Main.java                 
├── GerenciadorTarefas.java   
├── modelos/                  
└── estruturas/Pilha.java
```

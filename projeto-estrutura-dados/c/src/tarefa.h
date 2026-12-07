#ifndef TAREFA_H
#define TAREFA_H

#define TAM_TITULO 50

typedef enum { BAIXA, MEDIA, ALTA } Prioridade;
typedef enum { PENDENTE, EM_ANDAMENTO, CONCLUIDA } Status;

typedef struct {
    int id;
    char titulo[TAM_TITULO];
    Prioridade prioridade;
    Status status;
} Tarefa;

Tarefa criarTarefa(int id, const char *titulo, Prioridade prioridade);
const char *nomePrioridade(Prioridade p);
const char *nomeStatus(Status s);
void imprimirTarefa(const Tarefa *t);

#endif

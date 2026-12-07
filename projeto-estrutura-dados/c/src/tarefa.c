#include <stdio.h>
#include <string.h>
#include "tarefa.h"

Tarefa criarTarefa(int id, const char *titulo, Prioridade prioridade) {
    Tarefa t;
    t.id = id;
    strncpy(t.titulo, titulo, TAM_TITULO - 1);
    t.titulo[TAM_TITULO - 1] = '\0'; /* garante o fim da string */
    t.prioridade = prioridade;
    t.status = PENDENTE;
    return t;
}

const char *nomePrioridade(Prioridade p) {
    switch (p) {
        case BAIXA: return "BAIXA";
        case MEDIA: return "MEDIA";
        default:    return "ALTA";
    }
}

const char *nomeStatus(Status s) {
    switch (s) {
        case PENDENTE:     return "PENDENTE";
        case EM_ANDAMENTO: return "EM_ANDAMENTO";
        default:           return "CONCLUIDA";
    }
}

void imprimirTarefa(const Tarefa *t) {
    printf("#%d | %s | %s | %s\n", t->id, t->titulo,
           nomePrioridade(t->prioridade), nomeStatus(t->status));
}

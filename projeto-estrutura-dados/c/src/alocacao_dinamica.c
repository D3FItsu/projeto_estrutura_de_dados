#include <stdio.h>
#include <stdlib.h>
#include "tarefa.h"
#include "alocacao_dinamica.h"

typedef struct No {
    Tarefa tarefa;
    struct No *proximo;
} No;

typedef struct {
    No *inicio;
    int tamanho;
} Lista;

static void iniciarLista(Lista *lista) {
    lista->inicio = NULL;
    lista->tamanho = 0;
}

/* Cria um no com malloc e coloca no final. Devolve 0 se deu certo, -1 se faltou memoria */
static int inserirNoFim(Lista *lista, Tarefa tarefa) {
    No *novo = (No *)malloc(sizeof(No));
    if (novo == NULL) {
        return -1;
    }
    novo->tarefa = tarefa;
    novo->proximo = NULL;

    if (lista->inicio == NULL) {
        lista->inicio = novo;
    } else {
        No *atual = lista->inicio;
        while (atual->proximo != NULL) {
            atual = atual->proximo;
        }
        atual->proximo = novo;
    }
    lista->tamanho++;
    return 0;
}

/* Remove pelo id e libera a memoria do no com free */
static int removerPorId(Lista *lista, int id) {
    No *anterior = NULL;
    No *atual = lista->inicio;

    while (atual != NULL) {
        if (atual->tarefa.id == id) {
            if (anterior == NULL) {
                lista->inicio = atual->proximo;
            } else {
                anterior->proximo = atual->proximo;
            }
            free(atual);
            lista->tamanho--;
            return 1;
        }
        anterior = atual;
        atual = atual->proximo;
    }
    return 0;
}

static Tarefa *buscarPorId(Lista *lista, int id) {
    No *atual = lista->inicio;
    while (atual != NULL) {
        if (atual->tarefa.id == id) {
            return &atual->tarefa;
        }
        atual = atual->proximo;
    }
    return NULL;
}

static void listar(Lista *lista) {
    No *atual = lista->inicio;
    if (atual == NULL) {
        printf("(lista vazia)\n");
    }
    while (atual != NULL) {
        imprimirTarefa(&atual->tarefa);
        atual = atual->proximo;
    }
}

/* Libera todos os nos. Se esquecer disso, a memoria vaza */
static void liberarLista(Lista *lista) {
    No *atual = lista->inicio;
    while (atual != NULL) {
        No *proximo = atual->proximo; /* guarda antes de dar free */
        free(atual);
        atual = proximo;
    }
    lista->inicio = NULL;
    lista->tamanho = 0;
}

/* -- Vetor dinamico -- */

typedef struct {
    Tarefa *itens;
    int tamanho;
    int capacidade;
} Vetor;

static int iniciarVetor(Vetor *v) {
    v->capacidade = 2;
    v->tamanho = 0;
    v->itens = (Tarefa *)malloc(v->capacidade * sizeof(Tarefa));
    if (v->itens == NULL) {
        return -1;
    }
    return 0;
}

static int adicionarNoVetor(Vetor *v, Tarefa tarefa) {
    if (v->tamanho == v->capacidade) {
        int novaCapacidade = v->capacidade * 2;
        Tarefa *novo = (Tarefa *)realloc(v->itens, novaCapacidade * sizeof(Tarefa));
        if (novo == NULL) {
            return -1; /* o vetor antigo continua valido */
        }
        v->itens = novo;
        v->capacidade = novaCapacidade;
        printf("  (realloc: capacidade aumentou para %d)\n", v->capacidade);
    }
    v->itens[v->tamanho] = tarefa;
    v->tamanho++;
    return 0;
}

static void liberarVetor(Vetor *v) {
    free(v->itens);
    v->itens = NULL;
    v->tamanho = 0;
    v->capacidade = 0;
}

/* -- Demonstracao -- */

void demonstrarAlocacaoDinamica(void) {
    printf("\n===== ALOCACAO DINAMICA DE MEMORIA =====\n");

    /* 1. Lista encadeada */
    printf("\n[1] Lista encadeada com malloc e free\n");
    Lista lista;
    iniciarLista(&lista);
    inserirNoFim(&lista, criarTarefa(1, "Estudar", ALTA));
    inserirNoFim(&lista, criarTarefa(2, "Treinar", BAIXA));
    inserirNoFim(&lista, criarTarefa(3, "Ler", MEDIA));
    printf("Lista com %d tarefas:\n", lista.tamanho);
    listar(&lista);

    Tarefa *achada = buscarPorId(&lista, 2);
    if (achada != NULL) {
        printf("Busca pelo id 2: ");
        imprimirTarefa(achada);
    }

    printf("Removendo o id 2 (free no no)...\n");
    removerPorId(&lista, 2);
    listar(&lista);

    liberarLista(&lista);
    printf("Lista liberada. Tamanho agora: %d\n", lista.tamanho);

    /* 2. Vetor dinamico */
    printf("\n[2] Vetor dinamico com malloc e realloc\n");
    Vetor vetor;
    if (iniciarVetor(&vetor) != 0) {
        printf("Erro: sem memoria.\n");
        return;
    }
    printf("Capacidade inicial: %d\n", vetor.capacidade);
    int i;
    for (i = 1; i <= 5; i++) {
        char titulo[TAM_TITULO];
        sprintf(titulo, "Tarefa numero %d", i);
        adicionarNoVetor(&vetor, criarTarefa(i, titulo, MEDIA));
    }
    printf("Vetor com %d tarefas (capacidade %d):\n", vetor.tamanho, vetor.capacidade);
    for (i = 0; i < vetor.tamanho; i++) {
        imprimirTarefa(&vetor.itens[i]);
    }
    liberarVetor(&vetor);
    printf("Vetor liberado com free.\n");
}

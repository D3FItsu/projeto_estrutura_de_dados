#include <stdio.h>
#include "tarefa.h"
#include "ponteiros.h"

static void trocar(int *a, int *b) {
    int aux = *a;
    *a = *b;
    *b = aux;
}


static void concluirTarefa(Tarefa *t) {
    t->status = CONCLUIDA;
}

static void aumentarPrioridade(Tarefa *t) {
    if (t->prioridade < ALTA) {
        t->prioridade = t->prioridade + 1;
    }
}


static void listarComPonteiro(Tarefa *vetor, int n) {
    Tarefa *p;
    for (p = vetor; p < vetor + n; p++) {
        imprimirTarefa(p);
    }
}


static Tarefa *buscarMaiorPrioridade(Tarefa *vetor, int n) {
    Tarefa *maior = vetor;
    Tarefa *p;
    for (p = vetor + 1; p < vetor + n; p++) {
        if (p->prioridade > maior->prioridade) {
            maior = p;
        }
    }
    return maior;
}

void demonstrarPonteiros(void) {
    printf("\n===== PONTEIROS =====\n");

    int numero = 10;
    int *ptr = &numero; /* ptr guarda o endereco de numero */
    printf("\n[1] Ponteiro basico\n");
    printf("numero = %d | endereco de numero (&numero) = %p\n", numero, (void *)&numero);
    printf("ptr guarda o endereco %p | valor apontado (*ptr) = %d\n", (void *)ptr, *ptr);
    *ptr = 20; /* mexer em *ptr muda a variavel original */
    printf("depois de *ptr = 20, numero = %d\n", numero);


    int x = 1, y = 2;
    printf("\n[2] Troca com ponteiros\n");
    printf("antes:  x = %d, y = %d\n", x, y);
    trocar(&x, &y);
    printf("depois: x = %d, y = %d\n", x, y);


    Tarefa tarefa = criarTarefa(1, "Estudar ponteiros", BAIXA);
    printf("\n[3] Ponteiro para struct\n");
    printf("antes:  ");
    imprimirTarefa(&tarefa);
    concluirTarefa(&tarefa);
    aumentarPrioridade(&tarefa);
    printf("depois: ");
    imprimirTarefa(&tarefa);


    Tarefa vetor[3];
    vetor[0] = criarTarefa(1, "Lavar o carro", BAIXA);
    vetor[1] = criarTarefa(2, "Entregar trabalho", ALTA);
    vetor[2] = criarTarefa(3, "Ler um livro", MEDIA);
    printf("\n[4] Percorrendo um vetor com ponteiro\n");
    listarComPonteiro(vetor, 3);


    Tarefa *maior = buscarMaiorPrioridade(vetor, 3);
    printf("\n[5] Tarefa de maior prioridade (ponteiro devolvido pela funcao):\n");
    imprimirTarefa(maior);
    printf("Ela esta na posicao %ld do vetor.\n", (long)(maior - vetor));
}

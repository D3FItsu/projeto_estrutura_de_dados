#include <stdio.h>
#include <string.h>
#include "tarefa.h"
#include "unioes.h"

typedef union {
    int dias;
    char data[11];   /* "dd/mm/aaaa" */
    char texto[30];  /* ex.: "quando der" */
} Prazo;

typedef enum { PRAZO_DIAS, PRAZO_DATA, PRAZO_TEXTO } TipoPrazo;

typedef struct {
    Tarefa tarefa;
    TipoPrazo tipoPrazo;
    Prazo prazo;
} TarefaComPrazo;

static void definirPrazoEmDias(TarefaComPrazo *t, int dias) {
    t->tipoPrazo = PRAZO_DIAS;
    t->prazo.dias = dias;
}

static void definirPrazoData(TarefaComPrazo *t, const char *data) {
    t->tipoPrazo = PRAZO_DATA;
    strncpy(t->prazo.data, data, sizeof(t->prazo.data) - 1);
    t->prazo.data[sizeof(t->prazo.data) - 1] = '\0';
}

static void definirPrazoTexto(TarefaComPrazo *t, const char *texto) {
    t->tipoPrazo = PRAZO_TEXTO;
    strncpy(t->prazo.texto, texto, sizeof(t->prazo.texto) - 1);
    t->prazo.texto[sizeof(t->prazo.texto) - 1] = '\0';
}

static void mostrarTarefaComPrazo(const TarefaComPrazo *t) {
    printf("#%d | %s | prazo: ", t->tarefa.id, t->tarefa.titulo);
    switch (t->tipoPrazo) {
        case PRAZO_DIAS:
            printf("%d dia(s)\n", t->prazo.dias);
            break;
        case PRAZO_DATA:
            printf("ate %s\n", t->prazo.data);
            break;
        case PRAZO_TEXTO:
            printf("%s\n", t->prazo.texto);
            break;
    }
}

void demonstrarUnioes(void) {
    printf("\n===== UNIOES (union) =====\n");

    TarefaComPrazo tarefas[3];

    tarefas[0].tarefa = criarTarefa(1, "Entregar projeto", ALTA);
    definirPrazoEmDias(&tarefas[0], 7);

    tarefas[1].tarefa = criarTarefa(2, "Prova de Estrutura de Dados", ALTA);
    definirPrazoData(&tarefas[1], "07/12/2026");

    tarefas[2].tarefa = criarTarefa(3, "Organizar a mesa", BAIXA);
    definirPrazoTexto(&tarefas[2], "quando der");

    printf("\n[1] Tres tarefas, cada uma com um tipo de prazo:\n");
    int i;
    for (i = 0; i < 3; i++) {
        mostrarTarefaComPrazo(&tarefas[i]);
    }

    printf("\n[2] Tamanho da union\n");
    printf("sizeof(int) + sizeof(char[11]) + sizeof(char[30]) = %lu bytes\n",
           (unsigned long)(sizeof(int) + sizeof(char[11]) + sizeof(char[30])));
    printf("sizeof(Prazo) = %lu bytes (os campos dividem o mesmo espaco)\n", (unsigned long)sizeof(Prazo));

    printf("\n[3] Escrever em um campo sobrescreve os outros\n");
    Prazo p;
    p.dias = 5;
    printf("p.dias = %d\n", p.dias);
    strcpy(p.texto, "amanha");
    printf("depois de gravar o texto \"%s\", p.dias virou lixo: %d\n", p.texto, p.dias);
    printf("Por isso guardamos o TipoPrazo: ele diz qual campo e valido.\n");
}

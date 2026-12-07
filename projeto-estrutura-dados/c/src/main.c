#include <stdio.h>
#include <stdlib.h>
#include "ponteiros.h"
#include "alocacao_dinamica.h"
#include "unioes.h"

static int lerOpcao(void) {
    char linha[20];
    printf("Escolha: ");
    if (fgets(linha, sizeof(linha), stdin) == NULL) {
        return 0; 
    }
    return atoi(linha);
}

static void mostrarMenu(void) {
    printf("\n===== PARTE EM C - GERENCIADOR DE TAREFAS =====\n");
    printf("1 - Ponteiros\n");
    printf("2 - Alocacao dinamica de memoria\n");
    printf("3 - Unioes (union)\n");
    printf("4 - Executar todas as demonstracoes\n");
    printf("0 - Sair\n");
}

int main(void) {
    int opcao;
    do {
        mostrarMenu();
        opcao = lerOpcao();
        switch (opcao) {
            case 1:
                demonstrarPonteiros();
                break;
            case 2:
                demonstrarAlocacaoDinamica();
                break;
            case 3:
                demonstrarUnioes();
                break;
            case 4:
                demonstrarPonteiros();
                demonstrarAlocacaoDinamica();
                demonstrarUnioes();
                break;
            case 0:
                printf("Programa encerrado.\n");
                break;
            default:
                printf("Opcao invalida.\n");
        }
    } while (opcao != 0);
    return 0;
}

#include <stdio.h>
#include <stdlib.h>

typedef struct Noeud {
    int val;
    struct Noeud* next;
} Noeud;

void echangerNoeuds(Noeud** head, Noeud* g, Noeud* d) {
    if (g == d) return;
    if (g == NULL || d == NULL) return;

    Noeud* prevG = NULL, *prevD = NULL, *courant = *head;

    // Trouver les précédents de g et d
    while (courant != NULL) {
        if (courant->next == g) prevG = courant;
        if (courant->next == d) prevD = courant;
        courant = courant->next;
    }

    if (g == NULL || d == NULL) return;

    if (prevG != NULL)
        prevG->next = d;
    else
        *head = d;

    if (prevD != NULL)
        prevD->next = g;
    else
        *head = g;

    Noeud* temp = g->next;
    g->next = d->next;
    d->next = temp;
}

void afficherListe(Noeud* head) {
    while (head != NULL) {
        printf("%d -> ", head->val);
        head = head->next;
    }
    printf("NULL\n");
}

// Fonction pour créer un nouveau nœud
Noeud* creerNoeud(int val) {
    Noeud* n = (Noeud*)malloc(sizeof(Noeud));
    n->val = val;
    n->next = NULL;
    return n;
}

int main() {
    // Création d'une liste : 1 -> 2 -> 3 -> 4 -> 5
    Noeud* head = creerNoeud(1);
    head->next = creerNoeud(2);
    head->next->next = creerNoeud(3);
    head->next->next->next = creerNoeud(4);
    head->next->next->next->next = creerNoeud(5);

    printf("Avant echange :\n");
    afficherListe(head);

    // On échange 2 et 4
    Noeud* g = head->next;              // 2
    Noeud* d = head->next->next->next;  // 4

    echangerNoeuds(&head, g, d);

    printf("Apres echange :\n");
    afficherListe(head);

    return 0;
}
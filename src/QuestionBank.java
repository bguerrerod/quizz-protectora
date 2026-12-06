// aquí se guardan todas las preguntas y se devuelven al azar por categoría

public class QuestionBank {

    // static = una sola copia para toda la clase, no una por cada banco
    // final = una vez tiene valor ya no se puede cambiar
    // 20 preguntas de gatos + 20 de perros = 40
    private static final int MAX_PREGUNTAS = 40;
    private static final String CATEGORIA_1 = "Gats";
    private static final String CATEGORIA_2 = "Gossos";

    private Question[] preguntas;
    private int numPreguntas;   // cuántas hay guardadas de verdad

    public QuestionBank() {
        preguntas = new Question[MAX_PREGUNTAS];
        numPreguntas = 0;
        cargarPreguntas();
    }

    // mete las 40 preguntas en el array al arrancar
    // cada una va a la siguiente posición libre y sube el contador
    private void cargarPreguntas() {
        /* ================= GATS (20) ================= */

        preguntas[numPreguntas++] = new Question("Cada quant cal canviar l'aigua del gat?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Cada dia", true),
                        new Answer('B', "Un cop a la setmana", false),
                        new Answer('C', "Només quan el bol es veu brut", false)
                });

        preguntas[numPreguntas++] = new Question("Quin és el millor menjar per a un gat?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Només llet", false),
                        new Answer('B', "Restes de menjar humà", false),
                        new Answer('C', "Pinso equilibrat i adequat a la seva edat", true)
                });

        preguntas[numPreguntas++] = new Question("Quantes hores al dia sol dormir un gat adult?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "De 12 a 16 hores", true),
                        new Answer('B', "De 2 a 4 hores", false),
                        new Answer('C', "De 20 a 22 hores", false)
                });

        preguntas[numPreguntas++] = new Question("Per què els gats ratllen els mobles?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Perquè estan enfadats amb el seu amo", false),
                        new Answer('B', "Per afilar-se les ungles i marcar el territori", true),
                        new Answer('C', "Perquè odien els materials tous", false)
                });

        preguntas[numPreguntas++] = new Question("Què ha de tenir un gat a casa per ratllar?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Una bossa de plàstic", false),
                        new Answer('B', "Res, ratllar els mobles està bé", false),
                        new Answer('C', "Un rascador", true)
                });

        preguntas[numPreguntas++] = new Question("Cada quant cal netejar la caixa de sorra?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Un cop al mes", false),
                        new Answer('B', "Cada dia", true),
                        new Answer('C', "Un cop a l'any", false)
                });

        preguntas[numPreguntas++] = new Question("Quin d'aquests aliments és perillós per a un gat?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Pollastre cuit sense ossos", false),
                        new Answer('B', "Pastanaga", false),
                        new Answer('C', "Xocolata i ceba", true)
                });

        preguntas[numPreguntas++] = new Question("Quan s'ha de separar un gatet de la seva mare?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "A les 2 setmanes", false),
                        new Answer('B', "Cap a les 8 o 12 setmanes", true),
                        new Answer('C', "Als 6 mesos", false)
                });

        preguntas[numPreguntas++] = new Question("Què sol indicar un gat amb la cua aixecada?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Que està molt enfadat", false),
                        new Answer('B', "Que està molt malalt", false),
                        new Answer('C', "Que està tranquil i és amistós", true)
                });

        preguntas[numPreguntas++] = new Question("Cada quant ha de visitar el veterinari un gat adult sa?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Un cop l'any per a una revisió", true),
                        new Answer('B', "Cada setmana", false),
                        new Answer('C', "Mai", false)
                });

        preguntas[numPreguntas++] = new Question("Per què és important jugar cada dia amb el gat?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Perquè mengi menys", false),
                        new Answer('B', "Perquè estigui actiu, sa i feliç", true),
                        new Answer('C', "No és important", false)
                });

        preguntas[numPreguntas++] = new Question("Què fer si un gat nou s'amaga tot el dia?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Treure'l a la força", false),
                        new Answer('B', "Cridar-li perquè s'acostumi", false),
                        new Answer('C', "Donar-li un espai tranquil i observar-lo amb calma", true)
                });

        preguntas[numPreguntas++] = new Question("Com s'agafa un gat?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Subjectant-li el pit i les potes del darrere", true),
                        new Answer('B', "Pel coll", false),
                        new Answer('C', "Per la cua", false)
                });

        preguntas[numPreguntas++] = new Question("Quin és un senyal que un gat pot estar malalt?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Beure aigua amb normalitat", false),
                        new Answer('B', "No menjar durant més d'un dia", true),
                        new Answer('C', "Dormir durant el dia", false)
                });

        preguntas[numPreguntas++] = new Question("Ha de tenir el gat aigua fresca sempre a punt?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Només un cop a la setmana", false),
                        new Answer('B', "No, els gats no necessiten aigua", false),
                        new Answer('C', "Sí, sempre", true)
                });

        preguntas[numPreguntas++] = new Question("Quin és el millor lloc per aconseguir un gat?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Una protectora o associació", true),
                        new Answer('B', "Només una botiga d'animals", false),
                        new Answer('C', "El carrer, sense ajuda de ningú", false)
                });

        preguntas[numPreguntas++] = new Question("Què sol significar que un gat ronroni?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Que està sempre enfadat", false),
                        new Answer('B', "Que està còmode o demana contacte", true),
                        new Answer('C', "Que vol atacar", false)
                });

        preguntas[numPreguntas++] = new Question("Pot un gat sortir sol al carrer?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Sí, sempre i a qualsevol lloc", false),
                        new Answer('B', "Sí, i no necessita aigua fora", false),
                        new Answer('C', "Només en una zona segura i amb supervisió", true)
                });

        preguntas[numPreguntas++] = new Question("Per què necessita un gat joguines i llocs per enfilar-se?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Per mantenir-se actiu i reduir l'estrès", true),
                        new Answer('B', "Per destrossar la casa", false),
                        new Answer('C', "Per no dormir", false)
                });

        preguntas[numPreguntas++] = new Question("Quin és un bon regal per a un gat?", CATEGORIA_1,
                new Answer[] {
                        new Answer('A', "Perfum", false),
                        new Answer('B', "Joguines i un lloc per enfilar-se", true),
                        new Answer('C', "Dolços", false)
                });

        /* ================= GOSSOS (20) ================= */

        preguntas[numPreguntas++] = new Question("Cada quant ha de sortir a passejar un gos?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Un cop a la setmana", false),
                        new Answer('B', "Cada dia, diverses vegades si es pot", true),
                        new Answer('C', "Només quan plou", false)
                });

        preguntas[numPreguntas++] = new Question("Què ha d'aprendre primer un cadell?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Trucs complicats", false),
                        new Answer('B', "A bordar als desconeguts", false),
                        new Answer('C', "Obediència bàsica i socialització", true)
                });

        preguntas[numPreguntas++] = new Question("Què és l'ensinistrament en positiu?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Premiar la bona conducta", true),
                        new Answer('B', "Pegar al gos quan falla", false),
                        new Answer('C', "Cridar fins que obeeixi", false)
                });

        preguntas[numPreguntas++] = new Question("Quin d'aquests aliments és perillós per a un gos?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Arròs cuit", false),
                        new Answer('B', "Xocolata i raïm", true),
                        new Answer('C', "Pastanaga", false)
                });

        preguntas[numPreguntas++] = new Question("Cada quant cal raspallar el pèl d'un gos?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Mai", false),
                        new Answer('B', "Un cop a l'any", false),
                        new Answer('C', "Amb regularitat, segons la raça", true)
                });

        preguntas[numPreguntas++] = new Question("Què sol significar que un gos mogui la cua?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Que sempre està content", false),
                        new Answer('B', "Pot indicar emoció, però cal mirar tot el cos", true),
                        new Answer('C', "Que sempre està enfadat", false)
                });

        preguntas[numPreguntas++] = new Question("Cada quant ha de visitar el veterinari un gos adult sa?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Un cop l'any per a una revisió", true),
                        new Answer('B', "Només quan no pot caminar", false),
                        new Answer('C', "Mai", false)
                });

        preguntas[numPreguntas++] = new Question("Quin és un senyal que un gos està sa?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Ulls lluents i bona gana", true),
                        new Answer('B', "Dormir tot el dia i no menjar", false),
                        new Answer('C', "No beure gens d'aigua", false)
                });

        preguntas[numPreguntas++] = new Question("Com se saluda un gos que no coneixes?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Córrer cap a ell i abraçar-lo", false),
                        new Answer('B', "Donar-li menjar sense preguntar", false),
                        new Answer('C', "Preguntar a l'amo i deixar que s'acosti amb calma", true)
                });

        preguntas[numPreguntas++] = new Question("Per què és important la socialització d'un cadell?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Perquè no tingui por de persones i altres animals", true),
                        new Answer('B', "Perquè bordi més", false),
                        new Answer('C', "No és important", false)
                });

        preguntas[numPreguntas++] = new Question("Què fer si el gos estira la corretja?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Estirar més fort", false),
                        new Answer('B', "Aturar-se i premiar el passeig tranquil", true),
                        new Answer('C', "Deixar-lo solt a qualsevol lloc", false)
                });

        preguntas[numPreguntas++] = new Question("Quant de temps pot quedar-se sol un gos a casa?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Tot el temps que vulguis", false),
                        new Answer('B', "Una setmana sencera", false),
                        new Answer('C', "Poques hores: necessita companyia i passejos", true)
                });

        preguntas[numPreguntas++] = new Question("Què necessita un gos cada dia?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Només menjar", false),
                        new Answer('B', "Menjar, aigua, passejos i atenció", true),
                        new Answer('C', "Només joguines", false)
                });

        preguntas[numPreguntas++] = new Question("Quina és la millor manera d'evitar que un cadell mossegui?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Premiar la conducta suau i oferir-li joguines", true),
                        new Answer('B', "Donar-li al musell", false),
                        new Answer('C', "Cridar molt fort", false)
                });

        preguntas[numPreguntas++] = new Question("Per a què serveix el microxip?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Perquè el gos corri més", false),
                        new Answer('B', "És només una joguina", false),
                        new Answer('C', "Per identificar-lo si es perd", true)
                });

        preguntas[numPreguntas++] = new Question("Cada quant cal netejar el bol de l'aigua del gos?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Cada dia", true),
                        new Answer('B', "Un cop al mes", false),
                        new Answer('C', "Mai", false)
                });

        preguntas[numPreguntas++] = new Question("Què pot significar que un gos es llepi els llavis i badalli molt?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Que pot estar estressat o incòmode", true),
                        new Answer('B', "Que s'està rient", false),
                        new Answer('C', "Que sempre té gana", false)
                });

        preguntas[numPreguntas++] = new Question("On ha de dormir un gos?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Sempre fora, fins i tot a l'hivern", false),
                        new Answer('B', "En un llit tranquil i còmode", true),
                        new Answer('C', "Tancat al bany cada nit", false)
                });

        preguntas[numPreguntas++] = new Question("Què cal valorar abans d'adoptar un gos?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "El temps, els diners i l'espai disponible", true),
                        new Answer('B', "Només el color del seu pèl", false),
                        new Answer('C', "Res, adoptar sempre és fàcil", false)
                });

        preguntas[numPreguntas++] = new Question("Per què és millor adoptar que comprar un animal?", CATEGORIA_2,
                new Answer[] {
                        new Answer('A', "Sempre és més car", false),
                        new Answer('B', "Dona un lloc a un animal que el necessita", true),
                        new Answer('C', "No hi ha cap diferència", false)
                });
    }

    // las dos categorías que hay
    public String[] getCategorias() {
        return new String[] { CATEGORIA_1, CATEGORIA_2 };
    }

    // cuántas preguntas hay de una categoría
    public int contarPorCategoria(String categoria) {
        int total = 0;

        for (int i = 0; i < numPreguntas; i++) {
            if (preguntas[i].getCategoria().equals(categoria)) {
                total++;
            }
        }

        return total;
    }

    // devuelve "cantidad" preguntas al azar de una categoría, sin repetir
    // si se piden más de las que hay, devuelve todas
    public Question[] obtenerPreguntasAleatorias(String categoria, int cantidad) {
        // 1. me quedo solo con las de esa categoría
        Question[] filtradas = new Question[numPreguntas];
        int total = 0;

        for (int i = 0; i < numPreguntas; i++) {
            if (preguntas[i].getCategoria().equals(categoria)) {
                filtradas[total] = preguntas[i];
                total++;
            }
        }

        // 2. no se pueden pedir más de las que hay
        if (cantidad > total) {
            cantidad = total;
        }

        // 3. elijo posiciones al azar sin repetir: "usados" apunta las que ya han salido
        boolean[] usados = new boolean[total];
        Question[] resultado = new Question[cantidad];

        for (int i = 0; i < cantidad; i++) {
            int j;

            // si la posición ya había salido, se prueba otra vez
            do {
                j = (int) (Math.random() * total);
            } while (usados[j]);

            usados[j] = true;          // se marca como usada
            resultado[i] = filtradas[j];
        }

        return resultado;
    }

    // n de preguntas que hay en total
    public int getTotalPreguntas() {
        return numPreguntas;
    }
}

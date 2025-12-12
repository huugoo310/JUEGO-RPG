import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] enemigos = {"Cronos", "Minotauro", "Hércules", "Medusa", "Montapuercos"};
        String[] recompensas = {"Reencarnación", "Poción mágica", "Enrabiar", "Ataque Estelar"};
        String[] interaccion = {"normal", "normal", "normal", "esquivo", "crítico"};
        int[] precios = {5, 7, 6, 10}; // Reencarnación, Poción mágica, Enrabiar, Ataque Estelar

        String nomPersonaje = "";
        int opcionClase = 0;
        boolean WAR_OF_TITANS = true;

        while (WAR_OF_TITANS) {

            boolean completarFasedeInicio = true;
            while (completarFasedeInicio) {

                System.out.println("__        ___    ____     ___  _____   _____ ___ _____  _    _   _ ____  ");
                System.out.println("\\ \\      / / \\  |  _ \\   / _ \\|  ___| |_   _|_ _|_   _|/ \\  | \\ | / ___| ");
                System.out.println(" \\ \\ /\\ / / _ \\ | |_) | | | | | |_      | |  | |  | | / _ \\ |  \\| \\___ \\ ");
                System.out.println("  \\ V  V / ___ \\|  _ <  | |_| |  _|     | |  | |  | |/ ___ \\| |\\  |___) |");
                System.out.println("   \\_/\\_/_/   \\_\\_| \\_\\  \\___/|_|       |_| |___| |_/_/   \\_\\_| \\_|____/ ");

                System.out.println("⬇️ Agregue nombre a su personaje ⬇️");

                nomPersonaje = sc.nextLine();

                System.out.println("⬇️ Indica la Clase de tu personaje: ⬇️");
                System.out.println("1. Navy Seal");
                System.out.println("2. Dueño del Imperio de Mordor");
                System.out.println("3. Ostrich Man");
                System.out.println("4. Dios del Trueno");
                System.out.println("5. Capitán Hulk");
                opcionClase = sc.nextInt();

                if (opcionClase < 1 || opcionClase > 5) {
                    System.out.println("RESPUESTA NO VALIDA");
                    continue;
                }

                System.out.println("FASE DE INICIO COMPLETADA");
                System.out.println("1. Continuar");
                System.out.println("2. Volver al Inicio");
                int opcionFaseInicio = sc.nextInt();


                if (opcionFaseInicio == 1) {
                    completarFasedeInicio = false;
                }
            }
//Empieza la Batalla
            boolean faseDeCombate = true;
            while (faseDeCombate) {
                System.out.println("Ayer 10 de diciembre de 1280, varios presos de la carcel del Inframundo se dieron a la fuga, se ruega a todos no salir de sus casas hasta que sean capturados.");
                System.out.println("Que quieres hacer: ");
                System.out.println("1. Salir a la calle a por los enemigos.");
                System.out.println("2. Quedarse en casa");
                int primeraEscena = sc.nextInt();
                if (primeraEscena == 2) {
                    WAR_OF_TITANS = false;
                    System.out.println("1 mes después, los enemigos consiguieron liberar a toda la prision y hacerse con el control del planeta tierra.");
                } else {
                    Personaje pj1 = new Personaje(opcionClase, nomPersonaje);
                    pj1.checkClass(opcionClase);

                    int enemigosDerrotados = 0;

                    while (true) {

                        String enemigoBatalla;
                        int vidaEnemigo;
                        boolean JefeFinal = false;
                        //Último oponente
                        if (enemigosDerrotados == 3) {
                            enemigoBatalla = "🔥 TITÁN DEL APOCALIPSIS 🔥";
                            vidaEnemigo = random.nextInt(100) + 250;
                            JefeFinal = true;
                            System.out.println("\n¡¡¡ EL TITÁN DEL APOCALIPSIS HA DESCENDIDO !!!\n");
                        } else { // Oponentes aleatorios
                            enemigoBatalla = enemigos[random.nextInt(enemigos.length)];
                            vidaEnemigo = random.nextInt(40) + 60 + enemigosDerrotados * 5;
                        }

                        boolean combate = true;
                        while (combate && pj1.ps > 0 && vidaEnemigo > 0) {

                            System.out.println("\n--- ESTADO DEL COMBATE ---");
                            System.out.println(enemigoBatalla + " te ha desafiado⚔️");
                            System.out.println("Vida del enemigo: " + vidaEnemigo);
                            System.out.println("------ ESTATS -------");
                            System.out.println("PS: " + pj1.ps + " | PM: " + pj1.pm + " | Oro: " + pj1.oro);

                            System.out.println("----- MENU -----");
                            System.out.println("1. Ataque");
                            System.out.println("2. Ataque Mágico");
                            System.out.println("3. Objetos");
                            System.out.println("4. Rendirse");

                            int opcionBatalla = sc.nextInt();

                            int vidaAntesJugador = vidaEnemigo;
                            int psAntes = pj1.ps;

                            //Bloque de Interracciones y Ataques
                            switch (opcionBatalla) {
                                case 1:
                                    String tipo = interaccion[random.nextInt(interaccion.length)];

                                    if (tipo.equals("esquivo")) {
                                        System.out.println("El enemigo esquivó el ataque ❌");
                                    } else {
                                        int dano = (int) (pj1.danio * pj1.multiplicador);

                                        if (tipo.equals("crítico")) {
                                            dano = (int) (dano * 1.5);
                                            System.out.println("ATAQUE CRÍTICO 💥 ");
                                        }

                                        vidaEnemigo -= dano;
                                        if (vidaEnemigo < 0) vidaEnemigo = 0;
                                        System.out.println("Hiciste " + dano + " de daño a " + enemigoBatalla + ".");
                                    }


                                    pj1.pm = Math.min(pj1.pm + 10, 100);
                                    System.out.println("+10 PM!✨");
                                    break;

                                case 2:
                                    if (pj1.pm < 25) {
                                        System.out.println("No tienes PM suficientes ❌ ");
                                    } else {
                                        pj1.pm -= 25;
                                        int danoM = (int) (pj1.super1 * pj1.multiplicador);
                                        vidaEnemigo -= danoM;
                                        if (vidaEnemigo < 0) vidaEnemigo = 0;
                                        System.out.println("Ataque mágico -" + danoM + "PS");
                                        System.out.println(enemigoBatalla + " tiene " + vidaEnemigo + "PS");
                                    }

                                    //Añadir +10 PM por ataque
                                    pj1.pm = Math.min(pj1.pm + 10, 100);
                                    System.out.println("+10 PM!✨");
                                    break;

                                case 3: // Objetos
                                    System.out.println("OBJETOS DISPONIBLES:");
                                    for (int i = 0; i < recompensas.length; i++) {
                                        String emoji = switch (recompensas[i]) {
                                            case "Reencarnación" -> " ❤️";
                                            case "Poción mágica" -> " ✨";
                                            case "Enrabiar" -> " 🔥";
                                            case "Ataque Estelar" -> " 🌟";
                                            default -> "";
                                        };
                                        System.out.println((i + 1) + ". " + recompensas[i] + emoji);
                                    }
                                    System.out.println((recompensas.length + 1) + ". Cancelar");

                                    int obj = sc.nextInt();


                                    if (obj >= 1 && obj <= recompensas.length) {
                                        String item = recompensas[obj - 1];
                                        System.out.println("Usaste: " + item);

                                        switch (item) {
                                            case "Reencarnación" -> {
                                                pj1.ps += 30;
                                                System.out.println("PS +30❤️ ");
                                            }
                                            case "Poción mágica" -> {
                                                pj1.pm += 20;
                                                System.out.println("PM +20✨");
                                            }
                                            case "Enrabiar" -> {
                                                pj1.danio += 5;
                                                System.out.println("Dano base +5🔥");
                                            }
                                            case "Ataque Estelar" -> {
                                                pj1.multiplicador += 0.05;
                                                System.out.println("Multiplicador de Dano +0.05🌟");
                                            }
                                        }
                                    } else {
                                        System.out.println("Cancelado.");
                                    }
                                    break;


                                case 4:
                                    System.out.println("Te rendiste. Fin del juego.");
                                    return;

                                default:
                                    System.out.println("Opción no válida.");
                            }

                            if (vidaEnemigo <= 0) {
                                break;
                            }

                            int danoEnemigoBase = random.nextInt(11) + 10;
                            String tipoEnemigo = interaccion[random.nextInt(interaccion.length)];
                            int danoFinalEnemigo = danoEnemigoBase;

                            if (tipoEnemigo.equals("crítico")) {
                                danoFinalEnemigo = danoEnemigoBase * 2;
                                System.out.println("CRÍTICO del enemigo ⚡ ");
                            } else if (tipoEnemigo.equals("esquivo")) {
                                danoFinalEnemigo = 0;
                                System.out.println("¡El enemigo intentó atacar y fallo!");
                            }

                            pj1.ps -= danoFinalEnemigo;
                            if (pj1.ps < 0) pj1.ps = 0;
                            System.out.println(enemigoBatalla + " te hace " + danoFinalEnemigo + " dano.");

                            System.out.println("Vida del enemigo: " + vidaEnemigo);

                            pj1.pm = Math.min(pj1.pm + 10, 100);
                        }

                        if (pj1.ps <= 0) {
                            System.out.println("Has muerto... ¿Quieres seguir?💀");
                            System.out.println("1. Sí");
                            System.out.println("2. No");

                            int seguir = sc.nextInt();

                            if (seguir == 1)
                                break;

                        }

                        if (vidaEnemigo <= 0) {

                            System.out.println("¡Derrotaste a " + enemigoBatalla + "!🔥 ");

                            if (JefeFinal) {
                                System.out.println("¡HAS COMPLETADO EL JUEGO!🏆 ");
                                return;
                            }

                            enemigosDerrotados++;

                            String premio = recompensas[random.nextInt(recompensas.length)];
                            int oroGanado = random.nextInt(5) + 1;
                            pj1.oro += oroGanado;

                            System.out.println("Ganaste: " + premio + " 🏅 ");
                            System.out.println("Oro obtenido: " + oroGanado + "💰 ");

                            pj1.addToInventory(premio);

                            System.out.println("Tras una larga batalla ves una taberna...");
                            System.out.println("¿Entrar? 1 Sí / 2 No");

                            int entrar = sc.nextInt();

                            if (entrar == 1) {

                                System.out.println("\n --- TIENDA ---");
                                System.out.println("Tu oro actual: " + pj1.oro + "💰");


                                for (int i = 0; i < recompensas.length; i++) {// Mostrar todos los objetos con su precio
                                    System.out.println((i + 1) + ". " + recompensas[i] + " - " + precios[i] + " oro");
                                }
                                System.out.println((recompensas.length + 1) + ". Salir");

                                int compra = sc.nextInt();
                                if (compra >= 1 && compra <= recompensas.length) {
                                    String item = recompensas[compra - 1];
                                    int precioItem = precios[compra - 1];

                                    if (pj1.oro >= precioItem) {
                                        pj1.oro -= precioItem;
                                        System.out.println("Compraste: " + item + " por " + precioItem + " oro");


                                        switch (item) {
                                            case "Reencarnacion" -> pj1.ps += 30;
                                            case "Poción magica" -> pj1.pm += 20;
                                            case "Enrabiar" -> pj1.danio += 5;
                                            case "Ataque Estelar" -> pj1.multiplicador += 0.05;
                                        }
                                    } else {
                                        System.out.println("No tienes suficiente oro para comprar " + item + "❌ ");
                                    }
                                } else {
                                    System.out.println("Saliendo de la tienda...");
                                }
                                System.out.println("¿Quieres continuar luchando o finalizar la historia?");
                                System.out.println("1. Continuar luchando");
                                System.out.println("2. Finalizar historia");

                                int opcionContinuar = sc.nextInt();
                                sc.nextLine();

                                if (opcionContinuar == 2) {
                                    System.out.println("Has decidido finalizar la historia. ¡Gracias por jugar! 🏆");
                                    return; // Termina el juego
                                }

                            }
                            if (entrar == 2) {
                                System.out.println("¿Quieres continuar luchando o finalizar la historia?");
                                System.out.println("1. Continuar luchando");
                                System.out.println("2. Finalizar historia");
                                int opcionContinuar2 = sc.nextInt();
                                sc.nextLine();

                                if (opcionContinuar2 == 2) {
                                    System.out.println("Has decidido finalizar la historia. ¡Gracias por jugar! 🏆");
                                    return; // Termina el juego
                                }


                            }
                        }
                    }
                }
            }
        }
    }
}



import java.util.Scanner;
public class astrologia_interactiva {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombres = new String[10];
        String[] fechasNacimiento = new String[10];
        String[] signos = new String[10];
        String[] elementos = new String[10];
        String[] modalidades = new String[10];
        String[] planetasRegentes = new String[10];
        String[] compatibilidades = new String[10];
        String[] nivelesCompatibilidad = new String[10];
        String[] caracteristicas = new String[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //----------------------------------------------//
        //--|menu_principal_de_astrologia_interactiva|--//
        //----------------------------------------------//
        do {
            System.out.println("menu principal de astrologia interactiva");
            System.out.println("1) Registrar perfil");
            System.out.println("2) Editar perfil");
            System.out.println("3) Listar perfiles");
            System.out.println("4) Buscar perfil");
            System.out.println("5) Eliminar perfil");
            System.out.println("6) Mostrar resumen");
            System.out.println("7) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //----------------------//
                //--|registrar_perfil|--//
                //----------------------//
                case 1:
                    if (total >= nombres.length) {
                        System.out.println("No hay espacio para registrar mas perfiles.");
                        break;
                    }
                    int id = total + 1;
                    System.out.println("registro de perfil astrologico");
                    System.out.println("id del perfil: " + id);
                    System.out.print("nombre: ");
                    nombres[total] = entrada.nextLine();
                    System.out.print("fecha de nacimiento: ");
                    fechasNacimiento[total] = entrada.nextLine();
                    System.out.print("signo zodiacal: ");
                    signos[total] = entrada.nextLine();
                    System.out.print("elemento: ");
                    elementos[total] = entrada.nextLine();
                    System.out.print("modalidad: ");
                    modalidades[total] = entrada.nextLine();
                    System.out.print("planeta regente: ");
                    planetasRegentes[total] = entrada.nextLine();
                    System.out.print("compatibilidad: ");
                    compatibilidades[total] = entrada.nextLine();
                    System.out.print("nivel de compatibilidad: ");
                    nivelesCompatibilidad[total] = entrada.nextLine();
                    System.out.print("caracteristica: ");
                    caracteristicas[total] = entrada.nextLine();
                    System.out.print("estado: ");
                    estados[total] = entrada.nextLine();
                    total++;
                    System.out.println("Perfil registrado correctamente.");
                    break;
                //-------------------//
                //--|editar_perfil|--//
                //-------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen perfiles registrados.");
                        break;
                    }
                    System.out.println("datos de los perfiles");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Fecha nacimiento: " + fechasNacimiento[i] + " | Signo: " + signos[i] + " | Elemento: " + elementos[i] + " | Modalidad: " + modalidades[i] + " | Planeta regente: " + planetasRegentes[i] + " | Compatibilidad: " + compatibilidades[i] + " | Nivel compatibilidad: " + nivelesCompatibilidad[i] + " | Caracteristica: " + caracteristicas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del perfil a editar: ");
                    int idEditar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEditar >= 1 && idEditar <= total) {
                        int posicion = idEditar - 1;
                        System.out.println("editar perfil");
                        System.out.print("nuevo nombre: ");
                        nombres[posicion] = entrada.nextLine();
                        System.out.print("nueva fecha de nacimiento: ");
                        fechasNacimiento[posicion] = entrada.nextLine();
                        System.out.print("nuevo signo zodiacal: ");
                        signos[posicion] = entrada.nextLine();
                        System.out.print("nuevo elemento: ");
                        elementos[posicion] = entrada.nextLine();
                        System.out.print("nueva modalidad: ");
                        modalidades[posicion] = entrada.nextLine();
                        System.out.print("nuevo planeta regente: ");
                        planetasRegentes[posicion] = entrada.nextLine();
                        System.out.print("nueva compatibilidad: ");
                        compatibilidades[posicion] = entrada.nextLine();
                        System.out.print("nuevo nivel de compatibilidad: ");
                        nivelesCompatibilidad[posicion] = entrada.nextLine();
                        System.out.print("nueva caracteristica: ");
                        caracteristicas[posicion] = entrada.nextLine();
                        System.out.print("nuevo estado: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Perfil actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------//
                //--|listar_perfiles|--//
                //---------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen perfiles registrados.");
                    } else {
                        System.out.println("lista de perfiles astrologicos");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Fecha nacimiento: " + fechasNacimiento[i] + " | Signo: " + signos[i] + " | Elemento: " + elementos[i] + " | Modalidad: " + modalidades[i] + " | Planeta regente: " + planetasRegentes[i] + " | Compatibilidad: " + compatibilidades[i] + " | Nivel compatibilidad: " + nivelesCompatibilidad[i] + " | Caracteristica: " + caracteristicas[i] + " | Estado: " + estados[i]);
                        }
                    }
                    break;
                //-------------------//
                //--|buscar_perfil|--//
                //-------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen perfiles registrados.");
                        break;
                    }
                    System.out.println("busqueda de perfil");
                    System.out.print("ingresa el ID para buscar: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("datos del perfil encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Nombre: " + nombres[posicion] + " | Fecha nacimiento: " + fechasNacimiento[posicion] + " | Signo: " + signos[posicion] + " | Elemento: " + elementos[posicion] + " | Modalidad: " + modalidades[posicion] + " | Planeta regente: " + planetasRegentes[posicion] + " | Compatibilidad: " + compatibilidades[posicion] + " | Nivel compatibilidad: " + nivelesCompatibilidad[posicion] + " | Caracteristica: " + caracteristicas[posicion] + " | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------//
                //--|eliminar_perfil|--//
                //---------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen perfiles registrados.");
                        break;
                    }
                    System.out.println("datos de los perfiles");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Fecha nacimiento: " + fechasNacimiento[i] + " | Signo: " + signos[i] + " | Elemento: " + elementos[i] + " | Modalidad: " + modalidades[i] + " | Planeta regente: " + planetasRegentes[i] + " | Compatibilidad: " + compatibilidades[i] + " | Nivel compatibilidad: " + nivelesCompatibilidad[i] + " | Caracteristica: " + caracteristicas[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID del perfil a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            nombres[i] = nombres[i + 1];
                            fechasNacimiento[i] = fechasNacimiento[i + 1];
                            signos[i] = signos[i + 1];
                            elementos[i] = elementos[i + 1];
                            modalidades[i] = modalidades[i + 1];
                            planetasRegentes[i] = planetasRegentes[i + 1];
                            compatibilidades[i] = compatibilidades[i + 1];
                            nivelesCompatibilidad[i] = nivelesCompatibilidad[i + 1];
                            caracteristicas[i] = caracteristicas[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Perfil eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //---------------------//
                //--|mostrar_resumen|--//
                //---------------------//
                case 6:
                    if (total == 0) {
                        System.out.println("No existen perfiles registrados.");
                        break;
                    }
                    int activos = 0;
                    int inactivos = 0;
                    int consultados = 0;
                    int pendientes = 0;
                    int otrosEstados = 0;
                    for (int i = 0; i < total; i++) {
                        if (estados[i].equalsIgnoreCase("Activo")) {
                            activos++;
                        } else if (estados[i].equalsIgnoreCase("Inactivo")) {
                            inactivos++;
                        } else if (estados[i].equalsIgnoreCase("Consultado")) {
                            consultados++;
                        } else if (estados[i].equalsIgnoreCase("Pendiente")) {
                            pendientes++;
                        } else {
                            otrosEstados++;
                        }
                    }
                    String signoMayor = signos[0];
                    int cantidadSignoMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadSigno = 0;
                        for (int j = 0; j < total; j++) {
                            if (signos[i].equalsIgnoreCase(signos[j])) {
                                cantidadSigno++;
                            }
                        }
                        if (cantidadSigno > cantidadSignoMayor) {
                            cantidadSignoMayor = cantidadSigno;
                            signoMayor = signos[i];
                        }
                    }
                    String elementoMayor = elementos[0];
                    int cantidadElementoMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadElemento = 0;
                        for (int j = 0; j < total; j++) {
                            if (elementos[i].equalsIgnoreCase(elementos[j])) {
                                cantidadElemento++;
                            }
                        }
                        if (cantidadElemento > cantidadElementoMayor) {
                            cantidadElementoMayor = cantidadElemento;
                            elementoMayor = elementos[i];
                        }
                    }
                    String modalidadMayor = modalidades[0];
                    int cantidadModalidadMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadModalidad = 0;
                        for (int j = 0; j < total; j++) {
                            if (modalidades[i].equalsIgnoreCase(modalidades[j])) {
                                cantidadModalidad++;
                            }
                        }
                        if (cantidadModalidad > cantidadModalidadMayor) {
                            cantidadModalidadMayor = cantidadModalidad;
                            modalidadMayor = modalidades[i];
                        }
                    }
                    String planetaMayor = planetasRegentes[0];
                    int cantidadPlanetaMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadPlaneta = 0;
                        for (int j = 0; j < total; j++) {
                            if (planetasRegentes[i].equalsIgnoreCase(planetasRegentes[j])) {
                                cantidadPlaneta++;
                            }
                        }
                        if (cantidadPlaneta > cantidadPlanetaMayor) {
                            cantidadPlanetaMayor = cantidadPlaneta;
                            planetaMayor = planetasRegentes[i];
                        }
                    }
                    String compatibilidadMayor = compatibilidades[0];
                    int cantidadCompatibilidadMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadCompatibilidad = 0;
                        for (int j = 0; j < total; j++) {
                            if (compatibilidades[i].equalsIgnoreCase(compatibilidades[j])) {
                                cantidadCompatibilidad++;
                            }
                        }
                        if (cantidadCompatibilidad > cantidadCompatibilidadMayor) {
                            cantidadCompatibilidadMayor = cantidadCompatibilidad;
                            compatibilidadMayor = compatibilidades[i];
                        }
                    }
                    String nivelMayor = nivelesCompatibilidad[0];
                    int cantidadNivelMayor = 0;
                    for (int i = 0; i < total; i++) {
                        int cantidadNivel = 0;
                        for (int j = 0; j < total; j++) {
                            if (nivelesCompatibilidad[i].equalsIgnoreCase(nivelesCompatibilidad[j])) {
                                cantidadNivel++;
                            }
                        }
                        if (cantidadNivel > cantidadNivelMayor) {
                            cantidadNivelMayor = cantidadNivel;
                            nivelMayor = nivelesCompatibilidad[i];
                        }
                    }
                    System.out.println("resumen de astrologia interactiva");
                    System.out.println("Perfiles registrados: " + total);
                    System.out.println("Signo mas frecuente: " + signoMayor);
                    System.out.println("Elemento mas frecuente: " + elementoMayor);
                    System.out.println("Modalidad mas frecuente: " + modalidadMayor);
                    System.out.println("Planeta regente mas frecuente: " + planetaMayor);
                    System.out.println("Compatibilidad mas frecuente: " + compatibilidadMayor);
                    System.out.println("Nivel de compatibilidad mas frecuente: " + nivelMayor);
                    System.out.println("Activos: " + activos);
                    System.out.println("Inactivos: " + inactivos);
                    System.out.println("Consultados: " + consultados);
                    System.out.println("Pendientes: " + pendientes);
                    System.out.println("Otros estados: " + otrosEstados);
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 7:
                    System.out.println("Gracias por utilizar Astrologia Interactiva.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
        entrada.close();
    }
}
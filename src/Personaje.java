public class Personaje {

    //ESTADISTICAS DEL PERSONAJE
    String nombre;
    int clase;
    int ps;
    int pm;
    double multiplicador;
    int danio;
    int super1;
    int oro;
    String inventario[] = new String[10];

    // Nuevos atributos opcionales
    int inventarioIndex = 0;

    //CONSTRUCTOR PERSONAJE
    public Personaje(int clase, String nombre) {
        this.clase = clase;
        this.nombre = nombre;
        this.oro = 5;                        // <-- corregido
        this.inventario = new String[10];    // <-- corregido
    }

    //COMPROBADOR DE CLASE PARA ASIGNAR ESTADISTICAS
    public void checkClass(int clasePJ) {
        if (clasePJ == 1) {
            setStatsForNavySeal();
        } else if (clasePJ == 2) {
            setStatsForOstrichMan();
        }
        else if (clasePJ == 3) {
            setStatsForDiosdelTrueno();
        }
        else if (clasePJ == 4) {
            setStatsForCapitanHulk();
        }
        else if (clasePJ == 5) {
            setStatsForDueñoDelImperiodeMordor();
        }
    }

    public void setStatsForNavySeal() {
        ps = 115;
        pm = 30;
        multiplicador = 1.0;
        danio = 20;
        super1 = 25;
    }

    public void setStatsForOstrichMan() {
        ps = 180;
        pm = 80;
        multiplicador = 1.5;
        danio = 10;
        super1 = 40;
    }
    public void setStatsForDiosdelTrueno() {
        ps = 280;
        pm = 225;
        multiplicador = 3.0;
        danio = 20;
        super1 = 80;
    }
    public void setStatsForCapitanHulk() {
        ps = 600;
        pm = 50;
        multiplicador = 1.5;
        danio = 35;
        super1 = 50;
    }
    public void setStatsForDueñoDelImperiodeMordor() {
        ps = 500;
        pm = 30;
        multiplicador = 2.5;
        danio = 10;
        super1 = 15;
    }

    public void recibirDanio(int danio) {
        ps -= danio;
    }
    public void recibirDanioCritico(int super1) {
        ps -= super1;
    }

    public void tomarPocion(int curacion) {
        ps += curacion;
    }

    // --- NUEVO ---
    public boolean addToInventory(String item) {
        if (inventarioIndex < 10) {
            inventario[inventarioIndex++] = item;
            return true;
        }
        return false;
    }
}

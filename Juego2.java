import java.util.Random;
public class Juego2 {
    private Jugador Jugador1;
    private Enemy enemigo1,enemigo2;
    private EnemyBoss jefe;
    private int Turno;
    private int Opcion;
    private int num; 
    private int hp,hp2,hp3,mhp;
    private boolean v;
    public Juego() {
        Random rand = new Random();
        num=0;
        Turno = 0;
        Opcion = 0;
        this.Jugador1 = new Jugador();
        this.enemigo1 = new Enemy();
        this.enemigo2 = new Enemy();
        this.jefe = new EnemyBoss();
    }

    public Juego(String Tipo, String TipoE, String TipoE2, String TipoJ){
        Random rand = new Random();
        Turno = 0;
        num=0;
        this.Opcion = Opcion;
        this.Jugador1 = Jugador(100, 35, 15, Tipo);
        this.enemigo1 = Enemy(30, 10, 15, Tipo);
        this.enemigo2 = Enemy(30, 10, 15, Tipo);
        this.jefe = EnemyBoss(40, 12, 17, Tipo);
        int mhp=Jugador1.VidaTotal();
        int hp=enemigo1.VidaTotal()
        int hp2=jefe.BoostVida()
        int hp3=enemigo2.VidaTotal()
    }

    public boolean CalcularResultado(int Opcion) {
        if(Opcion == 1){
            hp=hp-(Jugador1.AtaqueTotal() - enemigo1.DefensaTotal());
            enemigo1.Enemy(num);
                    Jugador1.setAtaque(35);
        } else if( Opcion == 2){
            hp2=hp2-(Jugador1.AtaqueTotal() - jefe.BoostDefensa());
                    Jugador1.setAtaque(35);
        } else if(Opcion ==3){
            hp3=hp3-(Jugador1.AtaqueTotal() - enemigo2.DefensaTotal());
                    Jugador1.setAtaque(35);
        } else if(Opcion ==4){
            num = rand.nextInt(3)+1;
            if (num==1){
                mhp=mhp-(enemigo1.AtaqueTotal() - Jugador1.DefensaTotal());
            } else if(num==2){
                mhp=mhp-(jefe.BoostAtaque() - Jugador1.DefensaTotal());
            } else if(num==3){
                mhp=mhp-(enemigo2.AtaqueTotal() - Jugador1.DefensaTotal());
            } 
        }
        Jugador1.setDefensa(15);
        if(hp <=0 && hp2<=0 &&hp3<=0){
            return v=true;
        } else{
            return v=false;
        }
    }

    public int vitalidad(){
        return mhp;
    }

    public int Boost(String TipoJ) {
        if(Tipo.equals("Esqueleto")){
            return 8;
        } else if(Tipo.equals("Slime")){
            return 5;
        } else if(Tipo.equals("Caballero")){
            return 10;
        }
    }

    public int SumarTurno() {
        Turno += 1;
        return Turno;
    }

    public void Item(int Opcion) {
        if (Opcion == 1) {
            Jugador1.setAtaque(40);
        } else if (Opcion == 2) {
            Jugador1.setDefensa(20);
    }
}
    public String Status(){
        String toString = "Tu:"+mhp+"/n"+enemigo1.getTipo() + ":"+ hp+"/n"+jefe.getTipo() + ":"+hp2+"/n"+enemigo2.getTipo() + ":" +hp3;
    }
}
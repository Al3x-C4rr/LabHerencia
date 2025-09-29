import java.util.Random;
import java.util.Scanner;
public class PrincipalRPG {
    public static void main(String[] args) {
        int opc,opc1=0;
        String res,res1,res2,res3 = "";
        boolean vic = false;
        Scanner teclado = new Scanner(System.in);
        Random rand = new Random();
        Juego juego = new Juego();
        Jugador jugador = new Jugador();
        EnemyBoss boss = new EnemyBoss();
        System.out.println("Rol: 1. Guerrero 2. Explorador");
        opc = teclado.nextInt();
        teclado.nextLine();
        if(opc==1){
            res="Guerrero";
        } else if(opc==2){
            res="Explorador";
        }
        for(int i=0; i <3; i++){
            num = rand.nextInt(3)+1;
            if(i==1){
                if(num==1){
                res1 = "Esqueleto";
            }
            else if(num == 2){
                res1 = "Slime";
            }
            else if(num == 3){
                res1 = "Caballero";
            }
            }
            else if(i == 2){
                if(num==1){
                res2 = "Esqueleto";
            }
            else if(num == 2){
                res2 = "Slime";
            }
            else if(num == 3){
                res2 = "Caballero";
            }

            }
            else if(i == 3){
                if(num==1){
                res3 = "Esqueleto";
            }
            else if(num == 2){
                res3 = "Slime";
            }
            else if(num == 3){
                res3 = "Caballero";
            }

            }
            juego=Juego(res,res1,res2,res3);
        }
        opc=1;
        opc1=0;
        while(opc!=3){
            juego.Status();
            if(opc1==0){
                System.out.println("Elija que hará 1.Atacar 2.Item 3.Huir");
                opc = teclado.nextInt();
                teclado.nextLine();
                if(opc==1){
                System.out.println("Elija a quien atacar 1.Enemigo 2.Jefe 3.Enemigo");
                opc = teclado.nextInt();
                teclado.nextLine();
                vic=juego.CalcularResultado(opc);
                } else if(opc==2){
                System.out.println("Elija que item 1.Collar(Ataque) 2.Orbe(Defensa++)");
                opc = teclado.nextInt();
                teclado.nextLine();
                juego.Item(opc);
                }
                opc1=1;
            } else{
                vic=juego.CalcularResultado(4);
                opc1=0;
            }
            if(vic){
                System.out.println("Ganaste");
                opc=3
            } else if(juego.vitalidad()<=0){
                System.out.println("Perdiste");
            }
            juego.SumarTurno();

        }

    }
}

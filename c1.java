class TV {
   void on() {System.out.println("TV ligada");}
   void of() {System.out.println("TV desligada");}
}


class Projetor {
   void on() {System.out.println("Projetor ligado");}
   void off() {System.out.println("Projetor desligado");}
}


class Receiver {
   void on() {System.out.println("Receiver ligado");}
   void of() {System.out.println("Receiver desligado");}
}


class PlayerDeMidia {
   void on() {System.out.println("Player de mídia ligado");}
   void play() {System.out.println("Mídia rodando")}
   void off() {System.out.println("Player de mídia desligado");}
}


class SistemaDeSom {
   void on() {System.out.println("Sistema de som ligado");}
   void of() {System.out.println("Sistema de som desligado");}
}


class LuzAmbiente {
   void on() {System.out.println("Luz ambiente ligada");}
   void off() {System.out.println("Luz ambiente desligada");}
}


class HomeTheatherFacade {
   private TV tv;
   private Projetor projetor;
   private Receiver receiver;
   private PlayerDeMidia player;
   private SistemaDeSom som;
   private LuzAmbiente luz;


   public HomeTheatherFacade(Tv tv, Projetor projetor, Receiver receiver, PlayerDeMidia player, SistemaDeSom som, LuzAmbiente luz){
       this.tv = tv;
       this.projetor = projetor;
       this.receiver = receiver;
       this.player = player;
       this.som = som;
       this.luz = luz;
   }


   public void assistirFilme() {
       projetor.on();
       receiver.on();
       som.on();
       luz.off();
       player.on();
       player.play();
   }


   public void ouvirMusica() {
       luz.on();
       receiver.on();
       som.on();
   }
}

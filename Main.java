public class Main {
     public static void main(String[] args) {
         System.out.println("Game sedang loading...");

         Hero sola = new Hero();
              sola.name = "Sola";
              sola.level = 10;
              sola.hp = 100;
              sola.showProfile();
              sola.attack();

              Weapon tongkatSihir = new Weapon();
              tongkatSihir.name = "Tongkat Sihir";
              tongkatSihir.damage = 150;
              tongkatSihir.showWeapon();
    }
}
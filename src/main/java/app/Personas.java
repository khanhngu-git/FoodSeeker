package app;

public class Personas {

   private int personaID;

   private String name;

   public Personas(int personaID, String name) {
      this.personaID = personaID;
      this.name = name;
   }

   public int getPersonaID() {
      return this.personaID;
   }

   public String getPersonaName() {
      return this.name;
   }
}

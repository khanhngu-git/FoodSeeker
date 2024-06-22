package app;

public class Personas {

   private int personaID;
   private String name;
   public String imageURL;

   public Personas() {}

   public Personas(int personaID, String name) {
      this.personaID = personaID;
      this.name = name;
   }

   public int getPersonaID() {
      return personaID;
   }

   public String getPersonaName() {
      return name;
   }

   public String getPersonaImage() {
      return imageURL;
   }
}

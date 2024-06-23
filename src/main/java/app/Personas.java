package app;

public class Personas {

   private int personaID;
   private int age;
   private String occupation;
   private String name;
   public String imageURL;

   public Personas() {}

   public Personas(int id, String name, int age, String occupation) {
      this.age = age;
      this.occupation = occupation;
      this.personaID = id;
      this.name = name;
   }

   public int getPersonaID() {
      return personaID;
   }

   public int getAge() {
      return this.age;
   }

   public String getPersonaName() {
      return name;
   }

   public String getOccupation() {
      return this.occupation;
   }

   public String getPersonaImage() {
      return imageURL;
   }
}

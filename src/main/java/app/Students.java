package app;

public class Students {

   private String studentName;

   private String studentNo;

   public Students(String studentName, String studentNo) {
      this.studentName = studentName;
      this.studentNo = studentNo;
   }

   public String getStudentName() {
      return this.studentName;
   }

   public String getStudentNo() {
      return this.studentNo;
   }
}

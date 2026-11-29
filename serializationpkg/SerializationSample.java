package serializationpkg;

import java.io.*;
public class SerializationSample {
  public static void main(String[] args) {
    Vehicle sierra = new Vehicle("TATA", "Sierra", 2025);
    try {
      FileOutputStream fileout = new FileOutputStream("sierra.ser");
      ObjectOutputStream out = new ObjectOutputStream(fileout);
      out.writeObject(sierra);
      out.close();
      fileout.close();
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }

    System.out.println("Serialized data saved in sierra.ser");
  }
}

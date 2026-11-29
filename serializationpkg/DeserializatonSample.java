package serializationpkg;

import java.io.*;

public class DeserializatonSample {
  public static void main(String[] args) {
    Vehicle sierra = null;

    try {
      FileInputStream fileIn = new FileInputStream("sierra.ser");
      ObjectInputStream in = new ObjectInputStream(fileIn);
      sierra = (Vehicle)in.readObject();
      in.close();
      fileIn.close();
    } catch(IOException e) {
      e.printStackTrace();
    } catch(ClassNotFoundException e) {
      e.printStackTrace();
    }

    System.out.println(sierra.brand);
  }
}

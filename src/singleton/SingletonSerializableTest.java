
package singleton;

import java.io.*;

class Singleton implements Serializable {
    private static final Singleton instance = new Singleton();
    private String nome = "Instância Única";
    private Singleton() {}
    public static Singleton getInstance() {
        return instance;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    protected Object readResolve() {
        return getInstance();
    }
}

public class SingletonSerializableTest {
    public static void main(String[] args) {
        try {
            Singleton s1 = Singleton.getInstance();
            s1.setNome("Instancia Massa");
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("singleton.ser"));
            out.writeObject(s1);
            out.close();
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("singleton.ser"));
            Singleton s2 = (Singleton) in.readObject();
            in.close();
            System.out.println("s1 == s2 ? " + (s1 == s2));
            System.out.println("Nome: " + s2.getNome());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

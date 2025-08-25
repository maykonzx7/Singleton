package singleton;

// Essa classe é um exemplo básico do padrão Singleton em Java.
// O objetivo é garantir que só exista uma instância dessa classe durante toda a execução do programa.
// Eu uso um construtor privado para impedir que outras classes criem objetos diretamente.
// O método getInstance() é responsável por criar e retornar sempre a mesma instância.
public class BasicSingleton {

    // Instância única da classe
    // Aqui eu guardo a instância única da classe. Só vai existir uma
    private static BasicSingleton instance;

    // Construtor privado impede criação externa
    // O construtor é privado, então ninguém fora dessa classe consegue criar um objeto dela
    private BasicSingleton() {}

    // Retorna a instância única, criando se necessário
    // Esse método é o segredo do Singleton
    // Se ainda não existe uma instância, ele cria. Se já existe, só retorna a mesma.
    public static BasicSingleton getInstance() {
        if (instance == null) {
            instance = new BasicSingleton();
        }
        return instance;
    }

    // Método de exemplo
    // Só um método de exemplo para mostrar que funciona.
    public void showMessage() {
        System.out.println("Hello from BasicSingleton!");
    }

    // Teste do padrão Singleton
    // Aqui eu testo o Singleton na prática
    // Vou pegar duas "instâncias" e mostrar que na verdade é sempre a mesma.
    public static void main(String[] args) {
        BasicSingleton instance1 = BasicSingleton.getInstance();
        BasicSingleton instance2 = BasicSingleton.getInstance();

        // Chamando o método nas duas variáveis, mas é o mesmo objeto
        instance1.showMessage();
        instance2.showMessage();

        // Aqui eu provo que as duas variáveis apontam para a mesma instância
        System.out.println("Are both instances equal? " + (instance1 == instance2));
    }
}

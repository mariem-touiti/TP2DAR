package server;
import java.io.*;
import java.net.*;
import partage.operation;

public class server {
    public static void main(String[] args) {
        try {
            int port = 12345;
            ServerSocket serveur = new ServerSocket(port);
            System.out.println("Serveur en attente sur le port " + port + "...");

            Socket socket = serveur.accept();
            System.out.println("Client connecté : " + socket.getInetAddress());
            
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());

            operation op = (operation) in.readObject();
            System.out.println("Opération reçue : " + op.getA() + " " + op.getOperateur() + " " + op.getB());

            double resultat = calculer(op);

            out.writeObject(resultat);
            out.flush();

            System.out.println("Résultat envoyé : " + resultat);

            in.close();
            out.close();
            socket.close();
            serveur.close();

        } catch (Exception e) {
            System.out.println("Erreur serveur : " + e.getMessage());
        }
    }

    private static double calculer(operation op) {
        double a = op.getA();
        double b = op.getB();
        char operateur = op.getOperateur();
        switch (operateur) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return (b != 0) ? a / b : Double.NaN;
            default: return Double.NaN;
        }
    }
}

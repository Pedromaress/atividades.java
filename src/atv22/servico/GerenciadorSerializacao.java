package atv22.servico;

import atv22.modelo.Veiculo;

import java.io.*;
import java.util.ArrayList;

public class GerenciadorSerializacao {

    public static void salvarFrota(ArrayList<Veiculo> frota) {

        try {
            FileOutputStream arquivo = new FileOutputStream("frota_serializada.dat");

            ObjectOutputStream objeto = new ObjectOutputStream(arquivo);

            objeto.writeObject(frota);

            objeto.close();
            arquivo.close();

            System.out.println("Frota salva com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar a frota: " + e.getMessage());
        }
    }
    public static ArrayList<Veiculo> carregarFrota() {

        try {
            FileInputStream arquivo = new FileInputStream("frota_serializada.dat");

            ObjectInputStream objeto = new ObjectInputStream(arquivo);

            ArrayList<Veiculo> frota = (ArrayList<Veiculo>) objeto.readObject();

            objeto.close();
            arquivo.close();

            return frota;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Nenhuma frota salva foi encontrada.");
            return new ArrayList<>();
        }
    }
}
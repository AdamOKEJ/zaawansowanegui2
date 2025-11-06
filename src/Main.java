import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.awt.FlowLayout;


public class Main {
    public static void main(String[] args) {
List<Product> lista = new ArrayList<>();
lista.add(new Product( "hotdog",10,11));
lista.add(new Product( "hamburger",25,9));
lista.add(new Product( "kebab",30,8));
lista.add(new Product( "gyros",34,7));
lista.add(new Product( "cola",9,60));
lista.add(new Product( "woda mineralna",7,50));
ProductTableModel model = new ProductTableModel(lista);
        JTable cennik = new JTable(model);
                JFrame tabela = new JFrame("cennik");

            tabela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            tabela.setLayout(new BorderLayout());
            tabela.add(new JScrollPane(cennik), BorderLayout.CENTER);
            tabela.setSize(346, 300);
        tabela.setVisible(true);
        tabela.setLocationRelativeTo(null);

Zadanie zadanie = new Zadanie();
zadanie.setVisible(true);

}}
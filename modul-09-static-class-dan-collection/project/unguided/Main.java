package unguided;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    // Behavior
    public static void main(String[] args) {
        // Inisialisasi data model ke dalam List menggunakan Generics
        List<Model> listModel = new ArrayList<>();
        listModel.add(new Model("Logistic Regression", 0.82, 12));
        listModel.add(new Model("Random Forest", 0.91, 45));
        listModel.add(new Model("SVM", 0.87, 60));
        listModel.add(new Model("KNN", 0.79, 5));
        listModel.add(new Model("Decision Tree", 0.84, 8));

        // 1. Menampilkan jumlah eksperimen yang tercatat menggunakan static method
        System.out.println("Jumlah eksperimen: " + Model.getJumlahEksperimen());
        System.out.println();

        // 2. Daftar model yang diurutkan berdasarkan akurasi tertinggi (Comparable)
        Collections.sort(listModel);
        System.out.println("Sorted by akurasi");
        listModel.forEach(System.out::println);
        System.out.println();

        // 3. Daftar model yang diurutkan berdasarkan waktu training tercepat (Comparator)
        Collections.sort(listModel, new WaktuTrainingComparator());
        System.out.println("Sorted by waktu training");
        listModel.forEach(System.out::println);
        System.out.println();

        // 4. Daftar model dengan akurasi minimal 0.85 (Filtering menggunakan ekspresi lambda)
        System.out.println("Model dengan akurasi minimal 0.85");
        listModel.stream()
                .filter(m -> m.getAkurasi() >= 0.85)
                .forEach(System.out::println);
        System.out.println();

        // 5. Data model dengan nama "KNN" (Pencarian menggunakan ekspresi lambda)
        System.out.println("Pencarian model KNN");
        Model modelKNN = listModel.stream()
                .filter(m -> m.getNamaModel().equalsIgnoreCase("KNN"))
                .findFirst()
                .orElse(null);
        System.out.println(modelKNN);
    }
}

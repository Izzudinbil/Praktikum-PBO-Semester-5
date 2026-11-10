package unguided;

import java.util.Comparator;

// Comparator: Pengurutan berdasarkan waktu training tercepat ke terlama (Ascending)
public class WaktuTrainingComparator implements Comparator<Model> {
    // Behavior
    @Override
    public int compare(Model m1, Model m2) {
        return Integer.compare(m1.getWaktuTraining(), m2.getWaktuTraining());
    }
}

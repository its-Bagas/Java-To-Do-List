import model.Task;
import model.TaskModel;

import java.util.List;

public class ModelUnitTester {
    public static void main(String[] args) {
        System.out.println("=== Memulai Uji Unit pada Model ===");

        TaskModel model = new TaskModel();

        // Test 1: Add Tasks
        System.out.println("1. Menambahkan beberapa tugas...");
        model.addTask("Belajar Java", "Mempelajari OOP dan MVC di Java.");
        model.addTask("Membuat GUI", "Menggunakan Java Swing untuk View.");

        List<Task> tasks = model.getTasks();
        assert tasks.size() == 2 : "Jumlah task harus 2";
        System.out.println("   Berhasil Tugas berhasil ditambahkan. Jumlah saat ini: " + tasks.size());

        // Test 2: Verify Initial Status
        System.out.println("2. Memeriksa status awal tugas...");
        for (Task task : tasks) {
            assert !task.isCompleted() : "Status awal task harus belum selesai (false)";
        }
        System.out.println("   Berhasil Semua tugas memiliki status awal belum selesai.");

        // Test 3: Mark Task as Completed
        System.out.println("3. Menandai tugas ID 1 sebagai selesai...");
        boolean isSuccess = model.markTaskAsCompleted(1);
        assert isSuccess : "Fungsi markTaskAsCompleted harus me-return true jika berhasil";

        // Test 4: Verify Updated Status
        System.out.println("4. Memeriksa pembaruan status...");
        for (Task task : tasks) {
            if (task.getId() == 1) {
                assert task.isCompleted() : "Tugas ID 1 harusnya sudah selesai (true)";
            } else {
                assert !task.isCompleted() : "Tugas lainnya harusnya tetap belum selesai (false)";
            }
        }
        System.out.println("   Berhasil Status tugas berhasil diperbarui.");

        // Test 5: Update Task Status to false
        System.out.println("5. Memperbarui status tugas ID 1 menjadi belum selesai (false)...");
        boolean isUpdateSuccess = model.updateTaskStatus(1, false);
        assert isUpdateSuccess : "Fungsi updateTaskStatus harus me-return true jika berhasil";
        
        for (Task task : tasks) {
            if (task.getId() == 1) {
                assert !task.isCompleted() : "Tugas ID 1 harusnya menjadi belum selesai (false)";
            }
        }
        System.out.println("   Berhasil Status tugas berhasil diperbarui ke false.");

        // Test 6: Delete Task
        System.out.println("6. Menghapus tugas ID 2...");
        boolean isDeleteSuccess = model.deleteTask(2);
        assert isDeleteSuccess : "Fungsi deleteTask harus me-return true jika berhasil";
        assert tasks.size() == 1 : "Jumlah task harus menjadi 1 setelah penghapusan";
        
        boolean foundId2 = false;
        for (Task task : tasks) {
            if (task.getId() == 2) {
                foundId2 = true;
                break;
            }
        }
        assert !foundId2 : "Tugas ID 2 seharusnya tidak ada lagi di dalam daftar";
        System.out.println("   Berhasil Tugas ID 2 berhasil dihapus.");

        System.out.println("\nDaftar Tugas Akhir:");
        for (Task task : tasks) {
            System.out.println(task);
        }

        System.out.println("=== Semua Uji Coba Model Lulus ===");
    }
}

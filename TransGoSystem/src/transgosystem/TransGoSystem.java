package transgosystem;
//@author Aya Skaik
import java.util.ArrayList;
import java.util.List;
// ==========================================
// 1. MODEL LAYER (طبقة البيانات والمفاهيم)
// ==========================================
    abstract class User {
    protected String id, name;
    public User(String id, String name) { this.id = id; this.name = name; }
    public String getName() { return name; }
}
// كلاس المترجم يمتد من المستخدم
    class Interpreter extends User {
    private String specialization, language;
    private boolean isAvailable;

    public Interpreter(String id, String name, String spec, String lang) {
        super(id, name);
        this.specialization = spec;
        this.language = lang;
        this.isAvailable = true;
    }

    public String getSpecialization() { return specialization; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    
    @Override
    public String toString() {
        return "[ID: " + id + " | Name: " + name + " | Spec: " + specialization + " | Lang: " + language + "]";
    }
}
// ==========================================
// 2. VIEW LAYER (طبقة العرض - الواجهات)
// ==========================================
    class TransGoView {
    public void displayHeader() {
        System.out.println("\n========== Welcome to TransGo (iOS System) ==========");
    }

    public void showInterpretersList(List<Interpreter> list) {
        System.out.println("Available Interpreters Found:");
        for (Interpreter i : list) {
            System.out.println("-> " + i.toString());
        }
    }

    public void showStatus(String message) {
        System.out.println("[System Update]: " + message);
    }
}
// ==========================================
// 3. CONTROLLER LAYER (المنطق والربط)
// ==========================================
    class TransGoController {
    private List<Interpreter> database = new ArrayList<>();
    private TransGoView view;

    public TransGoController(TransGoView view) {
        this.view = view;
        seedData(); // تعبئة بيانات وهمية
    }

    private void seedData() {
        database.add(new Interpreter("101", "Sarah Ahmad", "Medical", "English/Arabic"));
        database.add(new Interpreter("102", "John Doe", "Legal", "French/English"));
        database.add(new Interpreter("103", "Laila Khalid", "Medical", "Spanish/Arabic"));
    }

    // منطق البحث والفلترة (Smart Search Logic)
    public void searchBySpecialization(String spec) {
        view.displayHeader();
        List<Interpreter> results = new ArrayList<>();
        for (Interpreter i : database) {
            if (i.getSpecialization().equalsIgnoreCase(spec) && i.isAvailable()) {
                results.add(i);
            }
        }
        view.showInterpretersList(results);
    }

    public void bookInterpreter(String name) {
        for (Interpreter i : database) {
            if (i.getName().equalsIgnoreCase(name)) {
                i.setAvailable(false);
                view.showStatus("Booking confirmed for " + name + " ✅");
                return;
            }
        }
        view.showStatus("Interpreter not found!");
    }
}

// ==========================================
// 4. MAIN SYSTEM EXECUTION
// ==========================================
public class TransGoSystem {
    public static void main(String[] args) {
        TransGoView view = new TransGoView();
        TransGoController controller = new TransGoController(view);

        // 1. العميل يبحث عن مترجم "طبي"
        System.out.println("Client Action: Searching for 'Medical' interpreters...");
        controller.searchBySpecialization("Medical");

        // 2. العميل يختار مترجمة معينة للحجز
        System.out.println("\nClient Action: Booking 'Sarah Ahmad'...");
        controller.bookInterpreter("Sarah Ahmad");

        // 3. محاولة البحث مجدداً لرؤية التحديث (سارة ستختفي لأنها أصبحت محجوزة)
        System.out.println("\nSystem Check: Updating available medical interpreters...");
        controller.searchBySpecialization("Medical");
    }
}
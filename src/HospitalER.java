import java.util.Scanner;

public class HospitalER {

    private PatientDatabase  database;
    private ERPriorityQueue  queue;
    private PatientBST       bst;

    public HospitalER() {
        database = new PatientDatabase();
        queue    = new ERPriorityQueue();
        bst      = new PatientBST();
    }

    public void registerPatient(String id, String name, int age, int severity) {
        Patient p = new Patient(id, name, age, severity);
        boolean added = database.addPatient(p);
        if (added) {
            queue.enqueue(new Patient(p));
            bst.insert(new Patient(p));
        }
    }

    public void admitNextPatient() {
        Patient admitted = queue.dequeue();
        if (admitted != null) {
            System.out.println("  Treating: " + admitted.getName() + " (Severity " + admitted.getSeverity() + ")");
        }
    }

    public void searchPatient(String id) {
        Patient found = database.searchById(id);
        if (found != null) {
            System.out.println("  [SEARCH] Found: " + found);
        } else {
            System.out.println("  [SEARCH] Patient ID '" + id + "' not found.");
        }
    }

    public void updatePatient(String id, String newName, int newAge, int newSeverity) {
        database.updatePatient(id, newName, newAge, newSeverity);
    }

    public void undoLastChange() {
        database.undoLastChange();
    }

    public void dischargePatient(String id) {
        boolean removed = database.removePatient(id);
        if (removed) {
            bst.delete(id);
            System.out.println("  [DISCHARGE] Patient " + id + " discharged successfully.");
        } else {
            System.out.println("  [DISCHARGE] Patient " + id + " not found.");
        }
    }

    public void displayQueue()         { queue.displayQueue();        }
    public void displayAllRecords()    { database.printAllPatients(); }
    public void displaySortedByAge()   { bst.inOrderDisplay();        }
    public void displayBSTLevelOrder() { bst.bfsDisplay();            }

    private static void printMenu() {
        System.out.println();
        System.out.println("══════════════════════════════════════════════");
        System.out.println("    HOSPITAL EMERGENCY ROOM SCHEDULER");
        System.out.println("══════════════════════════════════════════════");
        System.out.println("  1. Register New Patient");
        System.out.println("  2. Admit Next Patient (Priority Queue)");
        System.out.println("  3. Search Patient by ID");
        System.out.println("  4. Update Patient Record");
        System.out.println("  5. Undo Last Change");
        System.out.println("  6. Discharge Patient");
        System.out.println("  7. Display All Records (Linked List)");
        System.out.println("  8. Display Priority Queue");
        System.out.println("  9. Display All Patients Sorted by Age (BST)");
        System.out.println("  10. Display BST Level by Level (BFS)");
        System.out.println("  0. Exit");
        System.out.println("══════════════════════════════════════════════");
        System.out.print("  Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalER er = new HospitalER();

        System.out.println("  Welcome to Hospital ER Scheduler");
        System.out.println("  DSA Lab | SANNAN ANWER | L1F24BSSE0348");

        int choice = -1;
        while (choice != 0) {
            printMenu();
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("  Enter Patient ID   : ");
                    String id = sc.nextLine().trim();
                    System.out.print("  Enter Patient Name : ");
                    String name = sc.nextLine().trim();
                    System.out.print("  Enter Age          : ");
                    int age = 0;
                    try { age = Integer.parseInt(sc.nextLine().trim()); }
                    catch (NumberFormatException e) { System.out.println("  [ERROR] Invalid age."); break; }
                    System.out.println("  Severity: 1=Critical  2=Severe  3=Moderate  4=Mild  5=Minor");
                    System.out.print("  Enter Severity (1-5): ");
                    int severity = 3;
                    try { severity = Integer.parseInt(sc.nextLine().trim()); }
                    catch (NumberFormatException e) { System.out.println("  [ERROR] Invalid severity."); break; }
                    if (severity < 1 || severity > 5) { System.out.println("  [ERROR] Severity must be 1-5."); break; }
                    er.registerPatient(id, name, age, severity);
                    break;

                case 2:
                    er.admitNextPatient();
                    break;

                case 3:
                    System.out.print("  Enter Patient ID to search: ");
                    er.searchPatient(sc.nextLine().trim());
                    break;

                case 4:
                    System.out.print("  Enter Patient ID to update : ");
                    String uid = sc.nextLine().trim();
                    System.out.print("  Enter New Name             : ");
                    String uname = sc.nextLine().trim();
                    System.out.print("  Enter New Age              : ");
                    int uage = 0;
                    try { uage = Integer.parseInt(sc.nextLine().trim()); }
                    catch (NumberFormatException e) { System.out.println("  [ERROR] Invalid age."); break; }
                    System.out.print("  Enter New Severity (1-5)   : ");
                    int usev = 3;
                    try { usev = Integer.parseInt(sc.nextLine().trim()); }
                    catch (NumberFormatException e) { System.out.println("  [ERROR] Invalid severity."); break; }
                    er.updatePatient(uid, uname, uage, usev);
                    break;

                case 5:
                    er.undoLastChange();
                    break;

                case 6:
                    System.out.print("  Enter Patient ID to discharge: ");
                    er.dischargePatient(sc.nextLine().trim());
                    break;

                case 7:
                    er.displayAllRecords();
                    break;

                case 8:
                    er.displayQueue();
                    break;

                case 9:
                    er.displaySortedByAge();
                    break;

                case 10:
                    er.displayBSTLevelOrder();
                    break;

                case 0:
                    System.out.println();
                    System.out.println("  Goodbye! Stay safe.");
                    break;

                default:
                    System.out.println("  [ERROR] Invalid choice. Please enter 0-10.");
            }
        }
        sc.close();
    }
}
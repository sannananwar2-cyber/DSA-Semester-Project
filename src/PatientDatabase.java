import java.util.HashMap;
import java.util.Stack;
public class PatientDatabase {
    private static class Node {
        Patient data;
        Node next;
        Node(Patient p) { this.data = p; }
    }
    private Node head;
    private int  size;
    private HashMap<String, Patient> patientMap;
    private Stack<Patient> undoStack;
    public PatientDatabase() {
        head       = null;
        size       = 0;
        patientMap = new HashMap<>();
        undoStack  = new Stack<>();
    }
    public boolean addPatient(Patient p) {
        if (patientMap.containsKey(p.getId())) {
            System.out.println("  [ERROR] Patient ID " + p.getId() + " already exists.");
            return false;
        }
        Patient sentinel = new Patient("__NULL__" + p.getId(), "", 0, 0);
        undoStack.push(sentinel);
        Node newNode = new Node(p);
        newNode.next = head;
        head = newNode;
        size++;
        patientMap.put(p.getId(), p);
        System.out.println("  [DB] Patient registered: " + p);
        return true;
    }
    public boolean updatePatient(String id, String newName, int newAge, int newSeverity) {
        Patient existing = patientMap.get(id);
        if (existing == null) {
            System.out.println("  [ERROR] Patient ID " + id + " not found.");
            return false;
        }
        undoStack.push(new Patient(existing));
        existing.setName(newName);
        existing.setAge(newAge);
        existing.setSeverity(newSeverity);
        System.out.println("  [DB] Patient updated: " + existing);
        return true;
    }
    public void undoLastChange() {
        if (undoStack.isEmpty()) {
            System.out.println("  [UNDO] Nothing to undo.");
            return;
        }
        Patient snapshot = undoStack.pop();
        if (snapshot.getId().startsWith("__NULL__")) {
            String realId = snapshot.getId().substring(7);
            removePatient(realId);
            System.out.println("  [UNDO] Registration of patient " + realId + " reversed.");
            return;
        }
        Patient current = patientMap.get(snapshot.getId());
        if (current != null) {
            current.setName(snapshot.getName());
            current.setAge(snapshot.getAge());
            current.setSeverity(snapshot.getSeverity());
            System.out.println("  [UNDO] Restored: " + current);
        }
    }
    public Patient searchById(String id) {
        return patientMap.get(id);
    }
    public boolean removePatient(String id) {
        if (!patientMap.containsKey(id)) {
            return false;
        }
        if (head == null) return false;
        if (head.data.getId().equals(id)) {
            head = head.next;
            size--;
        } else {
            Node curr = head;
            while (curr.next != null && !curr.next.data.getId().equals(id)) {
                curr = curr.next;
            }
            if (curr.next != null) {
                curr.next = curr.next.next;
                size--;
            }
        }
        patientMap.remove(id);
        return true;
    }
    public void printAllPatients() {
        if (head == null) {
            System.out.println("  [DB] No patients on record.");
            return;
        }
        System.out.println("  ── All Patient Records (Linked List) ──");
        Node curr = head;
        int i = 1;
        while (curr != null) {
            System.out.println("  " + i++ + ". " + curr.data);
            curr = curr.next;
        }
    }
    public int getSize() { return size; }
}
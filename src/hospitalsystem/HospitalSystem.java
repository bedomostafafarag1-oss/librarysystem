/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitalsystem;
import java.util.Scanner;
/**
 *
 * @author bedo
 */
public class HospitalSystem {

    
    public static void main(String[] args) {
      

        Hospitalsys hospital = new Hospitalsys();
        Scanner input = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== HOSPITAL SYSTEM =====");

            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Add Nurse");
            System.out.println("4. Add Department");

            System.out.println("5. Create Appointment");

            System.out.println("6. Add Room");
            System.out.println("7. Assign Patient to Room");
            System.out.println("8. Discharge Room");

            System.out.println("9. Display All");

            System.out.println("10. Search Patient");
            System.out.println("11. Delete Patient");

            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            choice = input.nextInt();

            switch (choice) {

                // =========================
                // 1. ADD PATIENT
                // =========================
                case 1:
                    try {
                        System.out.print("ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Name: ");
                        String name = input.nextLine();

                        System.out.print("Age: ");
                        int age = input.nextInt();
                        input.nextLine();

                        System.out.print("Gender: ");
                        String gender = input.nextLine();

                        System.out.print("Disease: ");
                        String disease = input.nextLine();

                        System.out.print("Blood Type: ");
                        String blood = input.nextLine();

                        System.out.print("Allergies: ");
                        String allergies = input.nextLine();

                        System.out.print("Diagnosis: ");
                        String diagnosis = input.nextLine();

                        MedicalRecord mr = new MedicalRecord(blood, allergies, diagnosis);
                        Patient p = new Patient(id, name, gender, age, disease, mr);

                        hospital.addPatient(p);

                        System.out.println("Patient added.");

                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        input.nextLine();
                    }
                    break;

                // =========================
                // 2. ADD DOCTOR
                // =========================
                case 2:
                    try {
                        System.out.print("ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Name: ");
                        String name = input.nextLine();

                        System.out.print("Age: ");
                        int age = input.nextInt();
                        input.nextLine();

                        System.out.print("Gender: ");
                        String gender = input.nextLine();

                        System.out.print("Specialization: ");
                        String spec = input.nextLine();

                        System.out.print("Salary: ");
                        double salary = input.nextDouble();
                        input.nextLine();

                        System.out.print("Job Level: ");
                        String level = input.nextLine();

                        Doctor d = new Doctor(id, name, gender, age, spec, salary, level);

                        hospital.addDoctor(d);

                        System.out.println("Doctor added.");

                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        input.nextLine();
                    }
                    break;

                // =========================
                // 3. ADD NURSE
                // =========================
                case 3:
                    try {
                        System.out.print("ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Name: ");
                        String name = input.nextLine();

                        System.out.print("Age: ");
                        int age = input.nextInt();
                        input.nextLine();

                        System.out.print("Gender: ");
                        String gender = input.nextLine();

                        System.out.print("Shift: ");
                        String shift = input.nextLine();

                        System.out.print("Experience: ");
                        int exp = input.nextInt();

                        Nurse n = new Nurse(id, name, gender, age, shift, exp);

                        hospital.addNurse(n);

                        System.out.println("Nurse added.");

                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        input.nextLine();
                    }
                    break;

                // =========================
                // 4. ADD DEPARTMENT
                // =========================
                case 4:
                    input.nextLine();
                    System.out.print("Department Name: ");
                    String dep = input.nextLine();

                    Department d = new Department(dep);
                    hospital.addDepartment(d);

                    System.out.println("Department added.");
                    break;

                // =========================
                // 5. CREATE APPOINTMENT
                // =========================
                case 5:
                    try {
                        System.out.print("Appointment ID: ");
                        int aid = input.nextInt();

                        System.out.print("Patient ID: ");
                        int pid = input.nextInt();

                        System.out.print("Doctor ID: ");
                        int did = input.nextInt();
                        input.nextLine();

                        Patient p = hospital.searchPatient(pid);
                        Doctor doc = hospital.searchDoctor(did);

                        if (p == null || doc == null) {
                            System.out.println("Invalid Patient or Doctor ID!");
                            break;
                        }

                        System.out.print("Date: ");
                        String date = input.nextLine();

                        System.out.print("Time: ");
                        String time = input.nextLine();

                        Appointment a = new Appointment(aid, p, doc, date, time);

                        hospital.createAppointment(a);

                        System.out.println("Appointment created.");

                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        input.nextLine();
                    }
                    break;

                // =========================
                // 6. ADD ROOM
                // =========================
                case 6:
                    System.out.print("Room Number: ");
                    int rn = input.nextInt();
                    input.nextLine();

                    System.out.print("Type (ICU/Normal): ");
                    String type = input.nextLine();

                    room r = new room(rn, type);
                    hospital.addRoom(r);

                    System.out.println("Room added.");
                    break;

                // =========================
                // 7. ASSIGN PATIENT TO ROOM
                // =========================
                case 7:
                    System.out.print("Room Number: ");
                    int rnum = input.nextInt();

                    System.out.print("Patient ID: ");
                    int pid2 = input.nextInt();

                    hospital.assignPatientToRoom(rnum, pid2);
                    break;

                // =========================
                // 8. DISCHARGE ROOM
                // =========================
                case 8:
                    System.out.print("Room Number: ");
                    int rnum2 = input.nextInt();

                    hospital.dischargeRoom(rnum2);
                    break;

                // =========================
                // 9. DISPLAY ALL
                // =========================
                case 9:
                    System.out.println("\n--- PATIENTS ---");
                    hospital.displayPatients();

                    System.out.println("\n--- DOCTORS ---");
                    hospital.displayDoctors();

                    System.out.println("\n--- NURSES ---");
                    hospital.displayNurses();

                    System.out.println("\n--- DEPARTMENTS ---");
                    hospital.displayDepartments();

                    System.out.println("\n--- ROOMS ---");
                    hospital.displayRooms();

                    System.out.println("\n--- APPOINTMENTS ---");
                    hospital.displayAppointments();
                    break;

                // =========================
                // 10. SEARCH PATIENT
                // =========================
                case 10:
                    System.out.print("Enter Patient ID: ");
                    int sid = input.nextInt();

                    Patient sp = hospital.searchPatient(sid);

                    if (sp != null)
                        sp.displayinfo();
                    else
                        System.out.println("Not found.");
                    break;

                // =========================
                // 11. DELETE PATIENT
                // =========================
                case 11:
                    System.out.print("Enter Patient ID: ");
                    int did = input.nextInt();

                    hospital.removePatient(did);
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        
    }
}
    
    


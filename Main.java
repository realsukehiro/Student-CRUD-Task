//Main class that user talks to
public class Main implements Miscellaneous {
    
    public static void main(String[] args) {
        System.out.println("Welcome to the Student CRUD System");
        int option = 1;
        Student dummy = new Student();
        while(option > 0){
            System.out.println("\nChoose from the options\n1. Add a new Student\n2. View the Records\n3. Update the records\n4. Delete a record\n5. Exit the Program");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("\nEnter the Details of the student");
                    System.out.println("ID : ");
                    int ID = sc.nextInt();
                    System.out.println("Name : ");
                    String nameOfStudent = sc.next();
                    System.out.println("Marks : ");
                    int marksOfStudent = sc.nextInt();
                    Student st = new Student(ID, nameOfStudent, marksOfStudent);
                    st.AddToList(st);
                    break;
            
                case 2:
                    System.out.println("\n");
                    dummy.DisplayList();
                    break;

                case 3:
                    System.out.println("\nChoose one of the options. \n1. Update By Position of record\n2. Update by ID of the record");
                    int op = sc.nextInt();
                    switch (op) {
                        case 1:
                            System.out.println("Enter the position of the record to be updated(Note: The index of first record is 0)");
                            int UpdatePos = sc.nextInt();
                            dummy.UpdateByPosition(UpdatePos);
                            break;
                        
                        case 2:
                            System.out.println("Enter the ID of the record to be updated");
                            int UpdateID = sc.nextInt();
                            dummy.UpdateByID(UpdateID);
                            break;
                        
                        default:
                            System.out.println("Invalid Option!");
                            break;
                    }
                    break;
                
                case 4:
                    System.out.println("\nEnter the position of the record to be deleted(Note: Index of first record is 0)");    
                    int DeletePos = sc.nextInt();
                    dummy.DeleteByPosition(DeletePos);
                    break;
            
                case 5:
                    System.exit(0);    
        
                default:
                    System.out.println("\nInvalid Option");
                    break;
            }
        }
        sc.close();
        
    }
}

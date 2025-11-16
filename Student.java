//The student class that is abstracted to the users
public class Student implements Miscellaneous{
    private int ID;
    private String name;
    private int marks;

    Student(){

    }

    Student(int ID, String name, int marks){
        this.ID = ID;
        this.name = name;
        this.marks = marks;
    }

    public void AddToList(Student st){
        if(map.containsKey(st.ID)){
            System.out.println("This ID already Exists! Try Again with another ID.");
            return;
        }
        list.add(st);
        map.putIfAbsent(st.ID, 1);
        System.out.println("HashMap : \n" + map);
        DisplayList();
    }

    public void DisplayList(){
        System.out.println("----------------------------------------");
        System.out.println("ID\t\tName\t\tMarks");
        System.out.println("----------------------------------------");
        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i).ID + "\t\t" + list.get(i).name + "\t\t" + list.get(i).marks + "\n");
        }
        System.out.println("----------------------------------------");

        System.out.println("HashMap : " + map);
    }

    public void DeleteByPosition(int pos){
        if(list.isEmpty()){
            System.out.println("No records in the list to remove! List Size is : " + list.size() + "\nAdd Student Records first!");
            return;
        }
        map.remove(list.get(pos).ID);
        list.remove(pos);
        System.out.println("HashMap : \n" + map);
        
        DisplayList();
 
    }

    public void UpdateByPosition(int pos){
        if(list.isEmpty()){
           System.out.println("No records in the list to update. List Size : " + list.size() + "\nAdd Student Records first.");
           return; 
        }
        System.out.println("Enter the updated ID");
        int newID = sc.nextInt();

        if(map.containsKey(newID)){
            System.out.println("This ID already Exists! Try Again with another ID.");
            return;
        }

        System.out.println("Enter the updated name");
        String newName = sc.next();
        System.out.println("Enter the updated marks");
        int newMarks = sc.nextInt();

        list.set(pos, new Student(newID, newName, newMarks));
        map.remove(ID);
        map.putIfAbsent(newID, 1);
        System.out.println("HashMap : \n" + map);

        DisplayList();
    }

    public void UpdateByID(int UpdateID){
        if(list.isEmpty()){
           System.out.println("No records in the list to update. List Size : " + list.size() + "\nAdd Student Records first.");
           return; 
        }
        int i = 0;
        while(i < list.size()){
            if(list.get(i).ID == UpdateID){
                System.out.println("Enter the updated ID");
                int newID = sc.nextInt();
                System.out.println("Enter the updated name");
                String newName = sc.next();
                System.out.println("Enter the updated marks");
                int newMarks = sc.nextInt();

                list.set(i, new Student(newID, newName, newMarks));
                map.remove(ID);
                map.putIfAbsent(newID, 1);
                System.out.println("HashMap : \n" + map);
                
            }
            i++;
        }
        DisplayList();
    }
}
public class Name { 
    String lastName; 
    String firstName; 
    String patronymic;
    public Name(String lastName, String firstName, String patronymic) { 
        this.lastName = lastName; 
        this.firstName = firstName; 
        this.patronymic = patronymic; 
    } 
    public String toString() { 
        String result = "";
        if (lastName != null && !lastName.isEmpty()) { 
            result = result + lastName + " "; 
        } 
        if (firstName != null && !firstName.isEmpty()) { 
            result = result + firstName + " ";
        }
        if (patronymic != null && !patronymic.isEmpty()) { 
            result = result + patronymic; 
        }
        return result.trim();
    }
} 
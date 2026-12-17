// 680610844 Rojjanin Intani
public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    private boolean invalidatenameLenght(String name){
      return (name.length() <= 30 ); // name must be less than 30 char
    }

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        this.id = id;
        if(invalidatenameLenght(name)) // verify name length
            this.name = name;
        else
            this.name = "Unknown";
        if (birthYear <= 2026)         // this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;  // assume that default birthyear
        if (30 <= height && height <= 300 )  //Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160;  // average Thai height base on wikipedia
        if (0.5 <= weight && weight <= 500)  // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;  // average Thai weight base on wikipedia

        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    public Patient(){
        //if nothing is provided, id = 999, name is "Unknown",year = 2026,height = 160 , weight 60 ,bloodGroup = Unknown,PhonNumber : N/A
        this(999,"Unknown",2026,160,60,"Unknown", "N/A");
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public double getBMI() { // calculate Bmi
        double Height = height / 100.0;
        return weight / (Height * Height);
    }
    public int getAge(int currentYear){
        // verify currentYear
        if (currentYear > 2000) // assumption is that the system is used after 2000
            return currentYear - birthYear;
        return -1; // id below -1 will be marked "high attention"
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
            "Patient Age: " + getAge(currentYear) + "\n" +
            "Patient Height (cm): " + height + "\n" +
            "Patient Weight (kg): " + weight + "\n" +
            "Blood Group: " + bloodGroup + "\n" +
            "Phone Number: " + phoneNumber + "\n" +
            "BMI: " + String.format("%.2f", getBMI());
    }
}


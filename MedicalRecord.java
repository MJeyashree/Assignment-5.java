                   /* Day-5 Assignment Questions:
1. Design a Java program to maintain hospital medical records.
Create a base class named MedicalRecord that includes common attributes:
--- recordId, patientName, dateOfVisit, and diagnosis.
--- inputRecordDetails() – to input common record information.
--- override displayRecord() – to display the common record details.

Create a subclass InPatientRecord that extends MedicalRecord and adds:
--- roomNumber, numberOfDaysAdmitted, roomCharges.
--- calculateTotalCharges() – to compute and return total inpatient cost.
--- displayRecord() – to include all details, including total charges.

Create another subclass OutPatientRecord that extends MedicalRecord and adds:
--- doctorName, consultationFee.
--- override displayRecord() – to include all outpatient-specific details.
Include all the necessary classes if its needed.

2. Can we override private method, constructor, static method, final method? Illustrate with an example.

3. Create a Java application to manage employees in a company. Define a base class Employee with a method calculateSalary(). 
Then create two subclasses FullTimeEmployee and PartTimeEmployee that override calculateSalary() method based on their working type.

4. Design a Java Ticket Booking System using polymorphism where Bus, Train, and Flight tickets share a common method but implement booking 
differently. */

/*1. Design a Java program to maintain hospital medical records.
Create a base class named MedicalRecord that includes common attributes:
--- recordId, patientName, dateOfVisit, and diagnosis.
--- inputRecordDetails() – to input common record information.
--- override displayRecord() – to display the common record details.
‌
Create a subclass InPatientRecord that extends MedicalRecord and adds:
--- roomNumber, numberOfDaysAdmitted, roomCharges.
--- calculateTotalCharges() – to compute and return total inpatient cost.
--- displayRecord() – to include all details, including total charges.
‌
Create another subclass OutPatientRecord that extends MedicalRecord and adds:
--- doctorName, consultationFee.
--- override displayRecord() – to include all outpatient-specific details.
Include all the necessary classes if its needed. */

class MedicalRecord{
	String recordID;
	String patientName;
	String dateOfVisit;
	String diagnosis;
	
	public void inputRecordDetails(String recordID,String patientName,String dateOfVisit,String diagnosis){
		this.recordID = recordID;
		this.patientName = patientName;
		this.dateOfVisit = dateOfVisit;
		this.diagnosis = diagnosis;
	}
	public void displayRecord(){
		System.out.println("Record ID : " + recordID);
		System.out.println("Patient Name : " + patientName);
		System.out.println("Date of Visit : " + dateOfVisit);
		System.out.println("Diagnosis : " + diagnosis);
	}
}
class InPatientRecord extends MedicalRecord{
	int roomNumber;
	int numberOfDaysAdmitted;
	double roomCharges;
	
    public InPatientRecord(String recordID,String patientName,String dateOfVisit,String diagnosis,int roomNumber,int numberOfDaysAdmitted,double roomCharges){
		inputRecordDetails(recordID,patientName,dateOfVisit,diagnosis);
	    this.roomNumber=roomNumber;
	    this.numberOfDaysAdmitted=numberOfDaysAdmitted;
	    this.roomCharges=roomCharges;
	}
	public double calculateTotalCharges(){
		return numberOfDaysAdmitted*roomCharges;
	}
	public void displayRecord(){
		super.displayRecord();
		System.out.println("	InPatient Details");
		System.out.println("Room Number : " + roomNumber);
		System.out.println("Admitted Days : " + numberOfDaysAdmitted);
		System.out.println("Room Charges per day : " + roomCharges);
		System.out.println("Total Charges : " + calculateTotalCharges());
	}
}
class OutPatientRecord extends MedicalRecord{
	String doctorName;
	double consultationFees;
	public OutPatientRecord(String recordID,String patientName,String dateOfVisit,String diagnosis,String doctorName,double consultationFees){
		inputRecordDetails(recordID,patientName,dateOfVisit,diagnosis);
	    this.doctorName=doctorName;
	    this.consultationFees=consultationFees;
	}
	public void displayRecord(){
		System.out.println("	OutPatient Record");
		super.displayRecord();
		System.out.println("	Out Patient Details");
		System.out.println("Doctor Name : " + doctorName);
		System.out.println("Consultation Fees : " + consultationFees);
	}
}
class MedicalManagement{
		public static void main(String[] args){
			InPatientRecord in = new InPatientRecord("IN123","Jeya","03.08.2025","Fever",110,5,2500);
			in.displayRecord();
			OutPatientRecord out = new OutPatientRecord("OUT235","Shree","10.08.2025","Stomach-pain","Lakshmi",1500.0);
			out.displayRecord();
		}
}
    /*                OUTPUT
Record ID : IN123
Patient Name : Jeya
Date of Visit : 03.08.2025
Diagnosis : Fever
        InPatient Details
Room Number : 110
Admitted Days : 5
Room Charges per day : 2500.0
Total Charges : 12500.0
        OutPatient Record
Record ID : OUT235
Patient Name : Shree
Date of Visit : 10.08.2025
Diagnosis : Stomach-pain
        Out Patient Details
Doctor Name : Lakshmi
Consultation Fees : 1500.0   
	       
	
 2.Can we override private method, constructor, static method, final method? Illustrate with an example. 

class Fruit{
	private void privateMethod(){
		System.out.println("Fruit is a Private Method");
	}
	public Fruit(){
		System.out.println("Fruit : Constructor");
	}
	public static void staticMethod(){
		System.out.println("Fruit is a Static Method");
	}
	public final void finalMethod(){
		System.out.println("Fruit is a Final Method");
	}
}
class Mango extends Fruit{
	private void privateMethod(){
		System.out.println("Mango is a Private Method");
	}
	public Mango(){
		System.out.println("Mango : Constructor");
	}
	public static void staticMethod(){
		System.out.println("Mango is a Static Method");
	}
	public final void finalMethod(){
		System.out.println("Mango is a Final Method");
	}
}
class CheckMain{
	public static void main(String[] args){
		Fruit f = new Mango();  // 
	    f.staticMethod();
		f.finalMethod(); // finalMethod() in Mango cannot override finalMethod() in Fruit
		f.privateMethod();// privateMethod() has private access in Fruit
		Mango m=new Mango();
		m.staticMethod();
		m.privateMethod();  //  privateMethod() has private access in Mango
		m.finalMethod(); //  finalMethod() in Mango cannot override finalMethod() in Fruit
	}
}
             OUTPUT 
C:\Users\ELCOT\Desktop\myGit\java>javac MedicalRecord.java
MedicalRecord.java:154: error: finalMethod() in Mango cannot override finalMethod() in Fruit
        public final void finalMethod(){
                          ^
  overridden method is final
MedicalRecord.java:163: error: privateMethod() has private access in Fruit
                f.privateMethod();// privateMethod() has private access in Fruit
                 ^
MedicalRecord.java:166: error: privateMethod() has private access in Mango
                m.privateMethod();  //  privateMethod() has private access in Mango
                 ^
3 errors */
	

/* 3. Create a Java application to manage employees in a company. Define a base class Employee with a method calculateSalary(). 
Then create two subclasses FullTimeEmployee and PartTimeEmployee that override calculateSalary() method based on their working type. */

class Employee{
	String employeeName;
	int employeeID;
	public Employee(String employeeName,int employeeID){
		this.employeeName=employeeName;
		this.employeeID=employeeID;
	}
	public double calculateSalary(){
		return 0.0;
	}
	public void displayDetails(){
		System.out.println("Employee ID : " + employeeID);
		System.out.println("Employee Name : " + employeeName);
	}
}
class FullTimeEmployee extends Employee{
	double monthlySalary;
	
	public FullTimeEmployee(String employeeName,int employeeID,double monthlySalary){
		super(employeeName,employeeID);
		this.monthlySalary = monthlySalary;
	}
	public double calculateSalary(){
		return monthlySalary;
	}
	public void displayDetails(){
		System.out.println("	Full Time Employee");
		super.displayDetails();
		System.out.println("Type of Working Time : " + "Full Time");
		System.out.println("Monthly Salary : " + calculateSalary());
	}
}
class PartTimeEmployee extends Employee{
	int workingHours;
	int salaryPerHour;
	
	public PartTimeEmployee(String employeeName,int employeeID,int workingHours,int salaryPerHour){
		super(employeeName,employeeID);
		this.workingHours = workingHours;
	    this.salaryPerHour = salaryPerHour;
	}
	public double calculateSalary(){
		return workingHours * salaryPerHour;
	}
	public void displayDetails(){
		System.out.println("	Part Time Employee");
		super.displayDetails();
		System.out.println("Type of Working Time : " + "Part Time");
		System.out.println("Part Time Salary : " + calculateSalary());
	}
}
class ContractEmployee extends Employee{
	double payment;
	
	public ContractEmployee(String employeeName,int employeeID,double payment){
		super(employeeName,employeeID);
		this.payment = payment;
	}
	public double calculateSalary(){
		return payment;
	}
	public void displayDetails(){
		System.out.println("	Contract Employee");
		super.displayDetails();
		System.out.println("Type of Working  : " + "Contract Employee");
		System.out.println("Weekly Payment : " + calculateSalary());
	}
}
class SalaryMain{
	public static void main(String[] args){
		FullTimeEmployee fe=new FullTimeEmployee("Jeya",113,45000);
		fe.displayDetails();
		PartTimeEmployee pe=new PartTimeEmployee("Nandhu",123,24,500);
		pe.displayDetails();
		ContractEmployee ce=new ContractEmployee("Sindhu",133,60000);
		ce.displayDetails();
	}
}

      /*    OUTPUT
	    Full Time Employee
Employee ID : 113
Employee Name : Jeya
Type of Working Time : Full Time
Monthly Salary : 45000.0
        Part Time Employee
Employee ID : 123
Employee Name : Nandhu
Type of Working Time : Part Time
Part Time Salary : 12000.0
        Contract Employee
Employee ID : 133
Employee Name : Sindhu
Type of Working  : Contract Employee
Weekly Payment : 60000.0      */

/* 4.Design a Java Ticket Booking System using polymorphism where Bus, Train, and Flight tickets share a common method but implement booking 
differently. */

class TicketBooking{
	String destination;
    public TicketBooking(String destination){
		this.destination=destination;
	}
	public void bookTicket(){
		System.out.println(destination + " Ticket is Booked");
	}
}
class Bus extends TicketBooking{
	public Bus(String destination){
		super(destination);
	}
	public void bookTicket(){
		System.out.println("Destination : " + destination);
		System.out.println("Date and Time : " + "5:08:2025,6.45");
	}
}
class Train extends TicketBooking{
	public Train(String destination){
		super(destination);
	}
	public void bookTicket(){
		System.out.println("Passanger Name : " + "Jeyashree");
		System.out.println("Train Name : " + "Chennai Express");
		System.out.println("Platform Number : " + "No.4");
		System.out.println(destination + " Ticket is Booked");
	}
}
class Flight extends TicketBooking{
	public Flight(String destination){
		super(destination);
	}
	public void bookTicket(){
		System.out.println("Air Lines : " + "Air India");
		System.out.println(destination + " Ticket is Booked");
	}
}
class TicketMain{
	public static void main(String[] args){
		TicketBooking t1 = new TicketBooking("Kochin");
		TicketBooking t2 = new TicketBooking("Vayanadu");
		TicketBooking t3 = new TicketBooking("Varkala");
		t1.bookTicket();
		t2.bookTicket();
		t3.bookTicket();
	}
}
      /*  OUTPUT
	  Kochin Ticket is Booked
      Vayanadu Ticket is Booked
      Varkala Ticket is Booked
     */
	 

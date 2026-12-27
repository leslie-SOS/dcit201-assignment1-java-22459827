Question 1 (WalletTest)
Question 1: MoMoWallet Encapsulation Test 
Ama deposit 6000 (valid): true
Ama deposit -50 (invalid): false
Ama withdraw 200 with wrong PIN: false
Ama withdraw 1000 with right PIN: true
Ama transfer 500 to Kwame: true
Kwame withdraw 1000 (exceeds 500 balance): false
Ama withdraw 4000 (breaks 5000 daily limit): false
Kwame change PIN (wrong old PIN): false
Kwame change PIN (valid): true
Kwame withdraw 100 with new PIN: true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

Final Wallet States:
Ama Mensah (024****567): GHS 4500.00 | Transactions: 3
Kwame Boateng (055****543): GHS 400.00 | Transactions: 2


Question 2 (VehicleTest)
=== Question 2: Transport Fares Inheritance Test (20 km Trip) ===
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | 20 km Fare: GHS 19.00
Reg: GW-4567-23 | Capacity: 4 | A/C: Yes | 20 km Fare: GHS 48.00
Reg: GT-8890-22 | Capacity: 45 | Company: STC | 20 km Fare: GHS 55.00
Reg: GE-2025-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km Fare: GHS 105.00

Question 3 (PayrollTest)
=== Question 3: Staff Payroll Polymorphism Test ===
STF-001 | Abena Osei | Role: Salaried | Pay: GHS 4500.00
STF-002 | Kojo Mensah | Role: Hourly | Pay: GHS 4375.00
STF-003 | Efua Appiah | Role: Commission | Pay: GHS 4400.00
STF-004 | Yaw Boateng | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 14475.00
Default Bonus (10%) for Abena Osei: GHS 450.00
Custom Bonus (15%) for Abena Osei: GHS 675.00

Employee Descriptions:
- Abena Osei is on a fixed amount.
- Kojo Mensah worked 170.0 hours.
- Efua Appiah made GHS 30000.00 in sales.
- Yaw Boateng is on a fixed amount.

Question 4 (NotificationTest)
[SMS] To: 0241234567 | Message: "DCIT 201 lab starts at 10:00 A..." | Cost: GHS 0.05
[SMS] To: 0559876543 | Message: "Reminder: Please submit your D..." | Cost: GHS 0.10
[Email] To: lagyekum007@st.ug.edu.gh | Message: "Your semester registration is ..." | Cost: GHS 0.00
[Push] To: tok_student_9827 | Message: "New lecture slides uploaded fo..." | Cost: GHS 0.00
[Email] FAILED: Invalid recipient (invalid-email.com)
Total Cost of Valid Notifications: GHS 0.15

Scheduling Valid Schedulable Notifications 
[SMS] Scheduled for 2026-12-28 08:00 to 0241234567
[SMS] Scheduled for 2026-12-28 08:00 to 0559876543
[Email] Scheduled for 2026-12-28 08:00 to agyekum.leslie@st.ug.edu.gh

Question 1(MoMoWallet)
• Why there is no setBalance(): A wallet's balance should only change through controlled operations (deposit, withdraw, transfer) that enforce validation rules. Providing setBalance() would 
let outside code overwrite the balance directly without depositing real funds, verifying the PIN or incrementing transactionCount.

• Why there is no getPin(): A PIN is a secret credential used strictly inside the class for authentication. Exposing getPin() would allow any external caller to read and leak the user's secret PIN.

• What could go wrong if balance were public: Any external code could assign an invalid negative value (wallet.balance = -500), invent arbitrary funds (wallet.balance = 1000000), bypass the GHS 5000.00 
daily withdrawal limit (withdrawnToday), and leave transactionCount inconsistent with actual account activity.

Question 2 (Vehicle Hierachy)
              Vehicle
           /     |     \
        Trotro  Taxi  IntercityBus
                            |
                         VipBus

Compile error:
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
^
overridden method is final
1 error

In Vehicle, getRegistrationNumber() is declared with the 
final modifier (public final String getRegistrationNumber()). In Java, a final method cannot be 
overridden by any subclass, guaranteeing that every vehicle's registration number is returned reliably without modification.


Question 3 (Employee & Payroll)

• Compile-time Polymorphism: Shown by the overloaded calculateBonus methods in Payroll (calculateBonus(Employee e) and calculateBonus(Employee e, double percent)). 
Both methods share the same name in the same class, and the Java compiler chooses which one to call based on the number and types of arguments passed.

• Run-time Polymorphism: Shown when looping over the Employee array and calling e.calculatePay() (inside Payroll.totalPayroll and Employee.toString) and e.getRole() (inside Employee.toString). 
Even though the declared array type is Employee, Java uses dynamic binding at run time to invoke the overridden method belonging to the actual object (HourlyEmployee, CommissionEmployee, Intern, or Employee).

• Why each employee prints the correct role: Employee.toString() calls getRole() and calculatePay() instead of reading fields directly 
because getRole() is overridden in each subclass (Hourly, Commission, Intern), dynamic dispatch resolves getRole() to the subclass implementation of the actual object in memory at run time.

Question 4 (Notification and Schedulable)

Compiler Error
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("0241234567", "Hello");
^
1 error
• Notification is declared abstract because it represents a general concept with incomplete behavior (getChannel(), isValidRecipient(), and getCost() have no implementation in Notification). 
Java forbids instantiating abstract classes directly; only concrete subclasses that implement all abstract methods can be instantiated.

Notification defines a core "is-a" relationship and shares common state (private final String recipient, private final String message) plus shared concrete logic (getRecipient(), getMessage(),
and the public final String send() template method) across every notification type.

Schedulable defines an optional "can-do" capability (schedule(String dateTime)) with no shared instance fields. Making Schedulable an interface allows SmsNotification and 
EmailNotification to opt into scheduling while PushNotification remains a Notification without being Schedulable.

AI usage
I used an AI assistant (Google Gemini) as a learning aid during this assignment to help break down the requirements for each OOP principle, verify Java syntax and 
compiler error messages such as final method overrides and abstract class instantiation, and check formatting for the test cases and README.md. Every class and test program was compiled, executed,
and verified locally on my machine.
I also used AI to help commit and push my changes to github.


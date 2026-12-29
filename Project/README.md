**Minicite Bill Manager Description**

1. **What the project is about**
   
   Minicite Bill Manager Program is a Java program that replaces the notebook. It keeps the list of tenants, creates their bills, records payments, prints receipts and shows reports. It runs on the console. The project makes use of packages, inheritance, abstract classes, interfaces, enums and exceptions. The data is kept in memory only when the program is running and disappears when the program is closed. The system is designed for three types of users, a landlord, a caretaker, and a tenant.

2. **What the system does**

     Log in options for all three users, the landlord and caretaker can add or remove (if only nothing is owed) a tenant, they can also add bills such as light, water, and rent bills for the month. They both can record payment for one bill or for all bills for a room, view onw tenants bills, search a ternant by name, view all tenants, view tenants who have paid their bills and those who haven't, view bill tatals (billled,paid,unpaid), and view the summary of the month. The landlord can change caretaker while the tenant can ciew their own total unpaid and payment history.

3. **How the system works**

     The program starts in the main methed in the Main class. Before anything is shown, Mian creates the objects it needs, a Scanner to read inputs, one BillService which keeps the tenants and does the work, one ReportService which is given the BillService so it can ask for data, and one landlord object. Then, loadSampleData() adds a caretaker, two tenants with some bills so that the program can be tested.

     The first menu offers two ways to login as a landlord or using a room number. When a room nuber is typed, BillService,findTenant returns the tenant object. The program then looks at what type of object it is. If it is a Caretaker, the staff menu is shown ( the same menu as the landlord, without the option to change caretaker). Otherwise the tenant menu is shown. The menu a person sees depends on the type of object that represents him or her. There are no passwords.

     Each menu is a loop. It shows the options, reads a number, and uses a switch to call the matching method. All errors are caught inside the loop, so a mistake shows a message and the menu is shown again instead of crashing the program. The landlord sees option 15 (change caretaker). The caretaker does not see it, and if the caretaker types 15 anyway, the program answers "Invalid Option".

     Every bill starts as unpaid and its amount is worked out by the bill itself.
     
     light bill = units used * rate per unit
     water bill = uniits used * rate per unit
     rent bill = the tenant's monthly rent

     The system also notes the payment method used and date of payment. A bill cannot be payed twice.

     The program uses two types of Exception. The Java built in IllegalArgumentException is used when a value is not acceptable. RoomNotFoundException is my own exception, used when room number does not exist. Both are unchecked exceptions, so methods do not need throws clauses, and the menu catches them and print the message.

4. **File Structure**

      src/
         minicite/
               app/
                  Main.java

               service/
                  BillService.java
                  ReportService.java

               model/
                  Person.java
                  Tenant.java
                  Caretaker.java
                  Landlord.java
                  Bill.java
                  LightBill.java
                  WaterBill.java
                  RentBill.java
                  Payable.java
                  PaymentMethod.java
              util/
                  CurrencyFormtter.java
                  Rates.java
              exceptiion/
                  RoomNotFoundException.java

      The whole project is in one root package called minicite. The five folders inside it are sub-packages.

      **Packeges and reasons for using them**
      The minicite.model package comprises the things the system is all about, such as people, bills, and payment methods. This makes sure that the data and its own rules stay in one place and other parts of the system can reuse them.
      The minicite.service package comprises the classes that work with the data and this ensures that the logic is not mixed with the menus and so easier to read and to test.
      The minicite.util package comprises of small helpers used everywhere.
      The minicite.exception package comprises my own error type.
      The minicite.app comprises the main() method, the menus, and the keyboard input and is the only place that talks to the user.

5. **How the files are related**

    **Inheritance (is-a)**    
      Person (abstract)
          Tenant (inherit from Person)
               Caretaker (Inherit from tenant)
          Landlord (inherit from person class)
      Bill (abstract) implement payable (interface)
          lightBill (Inherit Bill class)
          WaterBill (Inherit Bill class)
          RentBill (Inherit Bill class)

6. **How to run the project**
      I used Visual Studio code for the development and testing of this project. To get it running on your PC, open VS code, open the terminal and and run the following command

      javac -d bin -sourcepath src src/minicite/app/Main.java
      java -cp bin minicite.app.Main

      OR

      Click the run button in VS code.

      OR

      navigate to the src folder and run the following commands

        javac minicite/app/Main.java
        java minicite.app.Main

      The program could still run on a terminal and not neccessarily in a code editor, provided that JDK is installed. To do so, open the terminal, navigate to IST603_Project and rerun the commands above again. I use gitbash and not powershel, changing editors might require a change in the commands.



    Demo images on how the program works and descriptions for each image.
  
      Launched the program
      ![Launched the program](images/image-0.png)

      Logged in as a Landlord
      ![Logged in as a Landlord](images/image-1.png)

      Tried addinng a tenant to an occupied room
      ![Tried addinng a tenant to an occupied room](images/image-2.png)

      Added a tenant
      ![Added a tenant](images/image-3.png)

      Viewed all tenants
      ![Viewed all tenants](images/image-4.png)

      Tenants with unpaid bills
      ![Tenants with unpaid bills](images/image-5.png)

      Tenants who have paid their bills
      ![Tenants who have paid their bills](images/image-6.png)

      Bill total
      ![Bill total](images/image-7.png)

      Bills for November
      ![Bills for November](images/image-8.png)

      Bill for September
      ![Bill for September](images/image-9.png)

      Searching tenant by name
      ![Searching tenant by name](images/image-10.png)

      Viewed a tenant's bill
      ![Viewed a tenant's bill](images/image-11.png)

      Added light bill for a tenant
      ![Added light bill for a tenant](images/image-12.png)

      Viewed bill detail for the ternant who just got billed
      ![Viewed bill detail for the ternant who just got billed](images/image-13.png)

      Added water bill for a tenant
      ![Added water bill for a tenant](images/image-14.png)

      Viewed bill detail for the tenant who jsut got billed
      ![Viewed bill detail for the tenant who jsut got billed](images/image-15.png)

      recorded the payment of a single bill
      ![recorded the payment of a single bill](images/image-16.png)

      Viewed tenant's Bill details after recording their payment
      ![Viewed tenant's Bill details after recording their payment](images/image-17.png)

      Recorded the payment of all bills for a tenant
      ![Recorded the payment of all bills for a tenant](images/image-18.png)

      Viewed bill details for the recentlty added bill
      ![Viewed bill details for the recentlty added bill](images/image-19.png)

      Logged out of the Landlord's menu
      ![Logged out of the Landlord's menu](images/image-20.png)

      Logged in as a Caretaker
      ![Logged in as a Caretaker](images/image-21.png)

      Logged in as a tenant
      ![Logged in as a tenant](images/image-22.png)

      Viewing bills as a tenant
      ![Viewing bills as a tenant](images/image-23.png)

      Viewing payment history as a tenant
      ![Viewing payment history as a tenant](images/image-24.png)

      Logged in as a caretaker and tried removing a tenant who still owes bills
      ![Logged in as a caretaker and tried removing a tenant who still owes bills](images/image-25.png)

      Removed a tenant
      ![Removed a tenant](images/image-26.png)

      Logged in as a landlord and changed the caretaker
      ![Logged in as a landlord and changed the caretaker](images/image-27.png)
      

**Click: https://github.com/HRHBK/IST603_Project.git to go to the project repository on github. in order to have a lovely view of the images**

**Merry Christmas and Happy New Year to you Sir.**
      
Car Rental System (Java OOP Project)
<p align="center"> <b>A console-based Car Rental System built using Java and Object-Oriented Programming principles.</b> </p>
Project Overview

The Car Rental System is a console-based Java application that allows users to manage vehicle rentals efficiently.
It demonstrates the practical implementation of core Object-Oriented Programming (OOP) concepts along with file handling and error handling.

This system enables users to:

View available vehicles
Rent cars or bikes
Calculate rental cost
Store rental history in a file
Features
<ul> <li>🚘 View available vehicles</li> <li>📅 Rent vehicles based on number of days</li> <li>💰 Automatic cost calculation</li> <li>📁 File handling (store rental logs)</li> <li>⚠️ Error handling using try-catch</li> <li>🔁 Menu-driven console interface</li> </ul>
OOP Concepts Used
<table> <tr> <th>Concept</th> <th>Implementation</th> </tr> <tr> <td><b>Encapsulation</b></td> <td>Private variables with getters/setters in Vehicle class</td> </tr> <tr> <td><b>Inheritance</b></td> <td>Car and Bike classes extend Vehicle</td> </tr> <tr> <td><b>Abstraction</b></td> <td>Abstract class Vehicle with abstract method calculateCost()</td> </tr> <tr> <td><b>Polymorphism</b></td> <td>Method overriding of calculateCost() in subclasses</td> </tr> <tr> <td><b>Interface</b></td> <td>Optional Rentable interface for cost calculation</td> </tr> </table>
System Architecture
<pre> Vehicle (Abstract Class) ↑ ┌───────┬───────┐ Car Bike RentalService → Manages Vehicles CarRentalApp → Main Controller Customer → Stores User Info </pre>
Project Structure
CarRentalSystem/
│── Vehicle.java
│── Car.java
│── Bike.java
│── Customer.java
│── RentalService.java
│── CarRentalApp.java
│── rental_log.txt
How to Run
Step 1: Compile
javac *.java
Step 2: Run
java CarRentalApp
Sample Output
=== Welcome to Car Rental System ===

1. Show Available Vehicles
2. Rent a Vehicle
3. Show Rental Log (File)
4. Exit
File Handling
Rental data is stored in:
rental_log.txt
Uses:
FileWriter → Write data
Scanner → Read data
Error Handling
Handles invalid input using try-catch
Prevents:
Wrong menu input
File errors
Invalid data types
Future Improvements
<ul> <li>🎨 Add GUI (JavaFX / Swing)</li> <li>🗄️ Database integration (MySQL)</li> <li>🔐 User authentication system</li> <li>🌐 Web or mobile version</li> </ul>
Author
<p> <b>Name:</b> Adib Hassan <br> <b>ID:</b> 0242220005101521 <br> <b>Department:</b> Computer Science & Engineering <br> <b>University:</b> Daffodil International University </p>
Conclusion
This project successfully demonstrates the real-world implementation of Java OOP concepts, along with file handling and error handling.
It is simple, modular, and can be easily extended for advanced features and so on.
Project supports Git branching and conflict resolution demo.
    

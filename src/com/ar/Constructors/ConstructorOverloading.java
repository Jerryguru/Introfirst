package com.ar.Constructors;

public class ConstructorOverloading {

    String name;
    int age;

    // No-argument constructor
    ConstructorOverloading() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Constructor with one parameter
    ConstructorOverloading(String name) {
        this.name = name;
        this.age = 0;
    }

    // Constructor with two parameters
    ConstructorOverloading(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        ConstructorOverloading std1 = new ConstructorOverloading();
        ConstructorOverloading std2 = new ConstructorOverloading("Jordan");
        ConstructorOverloading std3 = new ConstructorOverloading("Paxton", 25);

        System.out.println("std1 details:");
        std1.printDetails();

        System.out.println("std2 details:");
        std2.printDetails();

        System.out.println("std3 details:");
        std3.printDetails();
    }
}



























/*
* Sure — I’ll explain each line of the corrected code and what we call it.

package com.ar.Constructors;
1. Package Declaration
This tells Java that this class belongs to the package com.ar.Constructors.
Package is used to organize Java files.
public class ConstructorOverloading {
2. Class Declaration
public → Access modifier (can be accessed from anywhere)
class → Keyword used to create a class
ConstructorOverloading → Class name

This is the main class.

String name;
3. Instance Variable / Data Member
String → Data type
name → Variable name

Stores student name.

int age;
4. Instance Variable / Data Member
int → Integer datatype
age → Variable name

Stores student age.

ConstructorOverloading() {
5. No-Argument Constructor
Constructor name should be same as class name
No parameters inside ()

This gets called when object is created without values.

Example:

new ConstructorOverloading();
this.name = "Unknown";
6. Current Class Variable Assignment
this → Refers to current object
Assigns "Unknown" to name variable
this.age = 0;
7. Variable Initialization

Assigns default age value.

}
8. Constructor Closing Brace

Ends first constructor.

ConstructorOverloading(String name) {
9. Parameterized Constructor
Takes one parameter

Example:

new ConstructorOverloading("Jordan");
this.name = name;
10. Assign Parameter Value

Stores passed value into instance variable.

this.age = 0;
11. Default Initialization

Age defaults to 0.

}
12. Constructor End
ConstructorOverloading(String name, int age) {
13. Parameterized Constructor

Takes two parameters.

Example:

new ConstructorOverloading("Paxton",25);
this.name = name;
14. Assign Name Value
this.age = age;
15. Assign Age Value
}
16. Constructor End
void printDetails() {
17. Method Declaration
void → No return value
printDetails() → Method name

Used to display output.

System.out.println("Name: " + name);
18. Print Statement

Displays name.

System.out.println("Age: " + age);
19. Print Statement

Displays age.

}
20. Method End
public static void main(String[] args) {
21. Main Method

Program execution starts here.

public → Accessible everywhere
static → Can run without object
void → Returns nothing
main → JVM starting point
String[] args → Command-line arguments
ConstructorOverloading std1 = new ConstructorOverloading();
22. Object Creation
std1 → Object reference variable
new → Allocates memory
Calls no-arg constructor
ConstructorOverloading std2 = new ConstructorOverloading("Jordan");
23. Object Creation

Calls one-parameter constructor.

ConstructorOverloading std3 = new ConstructorOverloading("Paxton", 25);
24. Object Creation

Calls two-parameter constructor.

System.out.println("std1 details:");
25. Output Statement

Prints heading.

std1.printDetails();
26. Method Calling

Calls method using object.

System.out.println("std2 details:");
27. Output Statement
std2.printDetails();
28. Method Calling
System.out.println("std3 details:");
29. Output Statement
std3.printDetails();
30. Method Calling
}
31. Main Method End
}
32. Class End*/


 //










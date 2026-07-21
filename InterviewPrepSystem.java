import java.util.*;
abstract class Topic {
    private String name;
    private String definition;

    public Topic(String name, String definition) {
        this.name = name;
        this.definition = definition;
    }

    public String getName()       { return name; }
    public String getDefinition() { return definition; }
    public abstract void displayContent();
    public abstract List<Question> getQuestions();
}
class Question {
    private String questionText;
    private String[] options;      
    private int correctIndex;      // 0-based (0=a, 1=b, 2=c, 3=d)
    private int difficultyLevel;   // 1=Very Easy  5=Very Difficult
    private String topicName;

    public Question(String questionText, String[] options,
                    int correctIndex, int difficultyLevel, String topicName) {
        this.questionText  = questionText;
        this.options       = options;
        this.correctIndex  = correctIndex;
        this.difficultyLevel = difficultyLevel;
        this.topicName     = topicName;
    }

    public String   getQuestionText()   { return questionText; }
    public String[] getOptions()        { return options; }
    public int      getCorrectIndex()   { return correctIndex; }
    public int      getDifficultyLevel(){ return difficultyLevel; }
    public String   getTopicName()      { return topicName; }

    public void display(int qNum) {
        System.out.println("\nQ" + qNum + ". [" + getDiffLabel() + "] " + questionText);
        char opt = 'a';
        for (String o : options) System.out.println("  " + opt++ + ") " + o);
    }

    private String getDiffLabel() {
        switch (difficultyLevel) {
            case 1: return "Very Easy";
            case 2: return "Easy";
            case 3: return "Medium";
            case 4: return "Hard";
            default: return "Very Hard";
        }
    }
}
class Result {
    private String topicName;
    private int score;
    private int total;
    private Map<String, int[]> topicStats; 

    public Result(String topicName, int score, int total,
                  Map<String, int[]> topicStats) {
        this.topicName  = topicName;
        this.score      = score;
        this.total      = total;
        this.topicStats = topicStats;
    }

    public int getScore()  { return score; }
    public int getTotal()  { return total; }

    public void displayResult() {
        double pct = (score * 100.0) / total;
        System.out.println("\n");
        System.out.println("           RESULT ANALYSIS                ");
        System.out.println("");
        System.out.println("  Topic        : " + topicName);
        System.out.println("  Total Qs     : " + total);
        System.out.println("  Correct      : " + score);
        System.out.println("  Wrong        : " + (total - score));
        System.out.printf ("  Percentage   : %.1f%%%n", pct);
        System.out.println("  Performance  : " + getPerformanceLevel(pct));

        System.out.println("\n Topic-wise Feedback ");
        for (Map.Entry<String, int[]> e : topicStats.entrySet()) {
            String t   = e.getKey();
            int[] vals = e.getValue();
            double tp  = (vals[1] == 0) ? 0 : (vals[0] * 100.0 / vals[1]);
            System.out.printf("  %-20s : %d/%d (%.0f%%)  %s%n",
                    t, vals[0], vals[1], tp, getFeedback(tp));
        }
        System.out.println("\n Suggestions ");
        generateSuggestions();
    }

    private String getPerformanceLevel(double pct) {
        if (pct >= 90) return " Outstanding";
        if (pct >= 75) return " Good";
        if (pct >= 60) return " Average";
        if (pct >= 40) return "  Below Average";
        return " Needs Serious Improvement";
    }

    private String getFeedback(double pct) {
        if (pct >= 80) return "Strong ";
        if (pct >= 60) return "Average ";
        return "Needs Improvement ";
    }

    private void generateSuggestions() {
        boolean anyWeak = false;
        for (Map.Entry<String, int[]> e : topicStats.entrySet()) {
            int[] vals = e.getValue();
            double tp  = (vals[1] == 0) ? 0 : (vals[0] * 100.0 / vals[1]);
            if (tp < 60) {
                System.out.println("   Revise " + e.getKey()
                        + "  focus on core concepts and practice more questions.");
                anyWeak = true;
            }
        }
        if (!anyWeak)
            System.out.println("   Great job! Keep practicing to maintain your level.");
    }
} 
class User {
    private String name;
    private List<Result> history = new ArrayList<>();

    public User(String name)        { this.name = name; }
    public String getName()         { return name; }
    public void addResult(Result r) { history.add(r); }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("  No test history yet."); return;
        }
        System.out.println("\n Test History for " + name + " ");
        int i = 1;
        for (Result res : history)
            System.out.println("  Test " + i++ + ": " + res.getScore()
                    + "/" + res.getTotal());
    }
}
class DBMS extends Topic {

    public DBMS() {
        super("DBMS",
              "A Database Management System (DBMS) is software that manages " +
              "the storage, retrieval, and manipulation of data in databases.");
    }

    @Override
    public void displayContent() {
        System.out.println("\n");
        System.out.println("              DBMS  Learn Mode           ");
        System.out.println("");
        System.out.println(" Definition:\n  " + getDefinition());
        System.out.println("\n Key Concepts:");
        System.out.println("   ACID Properties: Atomicity, Consistency, Isolation, Durability");
        System.out.println("   Normalization: 1NF, 2NF, 3NF, BCNF");
        System.out.println("   ER Model: Entities, Attributes, Relationships");
        System.out.println("   SQL: DDL, DML, DCL, TCL commands");
        System.out.println("   Indexing: B-Tree, Hash indexing");
        System.out.println("   Transactions & Concurrency Control");
        System.out.println("   Keys: Primary, Foreign, Candidate, Super");
        System.out.println("\n Advantages:");
        System.out.println("   Reduces data redundancy");
        System.out.println("   Data sharing and multi-user access");
        System.out.println("   Data integrity and security");
        System.out.println("\n Important Interview Notes:");
        System.out.println("   Difference between DBMS and RDBMS");
        System.out.println("   Explain normalization with examples");
        System.out.println("   ACID properties are frequently asked");
        System.out.println("   Know all types of JOINs in SQL");
        System.out.println("   Difference between DELETE, TRUNCATE, DROP");
    }

    @Override
    public List<Question> getQuestions() {
        List<Question> qs = new ArrayList<>();
        qs.add(new Question("What does DBMS stand for?",
                new String[]{"Data Base Management System","Data Binary Management System",
                        "Data Base Manipulation System","Data Byte Management System"}, 0, 1, "DBMS"));
        qs.add(new Question("Which of the following is NOT a type of database model?",
                new String[]{"Hierarchical","Network","Relational","Sequential"}, 3, 1, "DBMS"));
        qs.add(new Question("Which SQL command is used to retrieve data?",
                new String[]{"INSERT","UPDATE","SELECT","DELETE"}, 2, 1, "DBMS"));
        qs.add(new Question("What is a Primary Key?",
                new String[]{"A key that can be NULL","A key that uniquely identifies each row",
                        "A foreign key reference","A key used for indexing only"}, 1, 2, "DBMS"));
        qs.add(new Question("Which normal form eliminates partial dependencies?",
                new String[]{"1NF","2NF","3NF","BCNF"}, 1, 2, "DBMS"));
        qs.add(new Question("Which property of transactions ensures data is written to disk permanently?",
                new String[]{"Atomicity","Consistency","Isolation","Durability"}, 3, 2, "DBMS"));
        qs.add(new Question("What does a FOREIGN KEY do?",
                new String[]{"Uniquely identifies a row","Links two tables together",
                        "Removes duplicates","Indexes a column"}, 1, 3, "DBMS"));
        qs.add(new Question("Which JOIN returns rows with matching values in both tables?",
                new String[]{"LEFT JOIN","RIGHT JOIN","FULL JOIN","INNER JOIN"}, 3, 3, "DBMS"));
        qs.add(new Question("What is a deadlock in DBMS?",
                new String[]{"A slow query","Two transactions waiting on each other indefinitely",
                        "A corrupted index","An overflow error"}, 1, 3, "DBMS"));
        qs.add(new Question("Which indexing structure uses a balanced tree?",
                new String[]{"Hash Index","Bitmap Index","B-Tree Index","Clustered Index"}, 2, 3, "DBMS"));
        qs.add(new Question("Which SQL clause is used to filter grouped records?",
                new String[]{"WHERE","GROUP BY","HAVING","ORDER BY"}, 2, 4, "DBMS"));
        qs.add(new Question("What is a view in SQL?",
                new String[]{"A physical table","A virtual table based on a query",
                        "An index","A stored procedure"}, 1, 4, "DBMS"));
        qs.add(new Question("Which concurrency problem occurs when a transaction reads uncommitted data?",
                new String[]{"Phantom read","Non-repeatable read","Dirty read","Lost update"}, 2, 4, "DBMS"));
        qs.add(new Question("In 3NF, transitive dependency must be removed. Which dependency is this?",
                new String[]{"Non-key  Non-key via another non-key","Key  Non-key",
                        "Non-key  Key","Partial dependency"}, 0, 5, "DBMS"));
        qs.add(new Question("Which statement about BCNF is correct?",
                new String[]{"Every 3NF relation is in BCNF","BCNF allows non-trivial FDs from non-superkeys",
                        "For every FD XY, X must be a superkey","BCNF allows partial dependencies"}, 2, 5, "DBMS"));
        return qs;
    }
}
 
class OOPS extends Topic {

    public OOPS() {
        super("OOPS",
              "Object-Oriented Programming is a paradigm based on objects " +
              "which bundle data (attributes) and behaviour (methods).");
    }

    @Override
    public void displayContent() {
        System.out.println("\n");
        System.out.println("              OOPS  Learn Mode           ");
        System.out.println("");
        System.out.println(" Definition:\n  " + getDefinition());
        System.out.println("\n Key Concepts:");
        System.out.println("   Encapsulation: Wrapping data and methods together");
        System.out.println("   Inheritance: Child class acquires properties of parent");
        System.out.println("   Polymorphism: One interface, many implementations");
        System.out.println("   Abstraction: Hiding implementation details");
        System.out.println("   Class & Object: Blueprint and instance");
        System.out.println("   Constructors, Method Overloading, Overriding");
        System.out.println("   Interfaces and Abstract Classes");
        System.out.println("\n Important Interview Notes:");
        System.out.println("   Difference between Overloading and Overriding");
        System.out.println("   Abstract class vs Interface");
        System.out.println("   'super' and 'this' keywords");
        System.out.println("   Compile-time vs Runtime Polymorphism");
        System.out.println("   Why Java doesn't support multiple inheritance with classes");
    }

    @Override
    public List<Question> getQuestions() {
        List<Question> qs = new ArrayList<>();
        qs.add(new Question("Which concept hides the internal details of an object?",
                new String[]{"Inheritance","Encapsulation","Polymorphism","Abstraction"}, 3, 1, "OOPS"));
        qs.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"implements","inherits","extends","super"}, 2, 1, "OOPS"));
        qs.add(new Question("Which OOP concept allows the same method name with different parameters?",
                new String[]{"Overriding","Overloading","Abstraction","Encapsulation"}, 1, 1, "OOPS"));
        qs.add(new Question("Which access modifier makes a member accessible only within the class?",
                new String[]{"public","protected","default","private"}, 3, 2, "OOPS"));
        qs.add(new Question("Abstract classes in Java can have:",
                new String[]{"Only abstract methods","Only concrete methods",
                        "Both abstract and concrete methods","No methods"}, 2, 2, "OOPS"));
        qs.add(new Question("Which of these is NOT a feature of OOP?",
                new String[]{"Inheritance","Pointer Arithmetic","Encapsulation","Polymorphism"}, 1, 2, "OOPS"));
        qs.add(new Question("What is the output of method overriding at runtime called?",
                new String[]{"Static binding","Dynamic binding","Early binding","Compile-time binding"}, 1, 3, "OOPS"));
        qs.add(new Question("Which interface in Java is used for object comparison?",
                new String[]{"Serializable","Cloneable","Comparable","Runnable"}, 2, 3, "OOPS"));
        qs.add(new Question("Can a constructor be private in Java?",
                new String[]{"No","Yes, for Singleton pattern","Only in abstract classes","Only in interfaces"}, 1, 3, "OOPS"));
        qs.add(new Question("Which of the following supports multiple inheritance in Java?",
                new String[]{"Abstract Class","Class","Interface","Enum"}, 2, 4, "OOPS"));
        qs.add(new Question("What is the IS-A relationship in OOP?",
                new String[]{"Association","Composition","Aggregation","Inheritance"}, 3, 4, "OOPS"));
        qs.add(new Question("Which design pattern uses private constructor and static instance?",
                new String[]{"Factory","Observer","Singleton","Decorator"}, 2, 4, "OOPS"));
        qs.add(new Question("What is covariant return type?",
                new String[]{"Returning the same type as parent","Returning a subtype of the overridden method",
                        "Returning null","Returning a primitive"}, 1, 4, "OOPS"));
        qs.add(new Question("Which principle states that a subclass must be substitutable for its parent?",
                new String[]{"Open/Closed","Liskov Substitution","Interface Segregation","Dependency Inversion"}, 1, 5, "OOPS"));
        qs.add(new Question("In Java, which mechanism allows late binding of method calls?",
                new String[]{"Static methods","Final methods","Virtual dispatch via vtable","Constructor chaining"}, 2, 5, "OOPS"));
        return qs;
    }
}

class DSA extends Topic {

    public DSA() {
        super("DSA",
              "Data Structures and Algorithms are fundamental concepts for " +
              "organizing data and solving computational problems efficiently.");
    }

    @Override
    public void displayContent() {
        System.out.println("\n");
        System.out.println("              DSA  Learn Mode            ");
        System.out.println("");
        System.out.println(" Definition:\n  " + getDefinition());
        System.out.println("\n Key Concepts:");
        System.out.println("   Arrays, Linked Lists, Stacks, Queues");
        System.out.println("   Trees: Binary Tree, BST, AVL, Heap");
        System.out.println("   Graphs: BFS, DFS, Dijkstra, Prim's, Kruskal's");
        System.out.println("   Sorting: Bubble, Selection, Insertion, Merge, Quick");
        System.out.println("   Searching: Linear, Binary Search");
        System.out.println("   Time Complexity: Big-O Notation");
        System.out.println("   Dynamic Programming, Recursion, Backtracking");
        System.out.println("\n Important Interview Notes:");
        System.out.println("   Time & Space Complexity for all standard algorithms");
        System.out.println("   Difference between Stack and Queue");
        System.out.println("   When to use DFS vs BFS");
        System.out.println("   Stable vs Unstable sorting algorithms");
        System.out.println("   How to detect a cycle in a linked list");
    }

    @Override
    public List<Question> getQuestions() {
        List<Question> qs = new ArrayList<>();
        qs.add(new Question("Which data structure follows LIFO order?",
                new String[]{"Queue","Stack","Array","LinkedList"}, 1, 1, "DSA"));
        qs.add(new Question("What is the time complexity of Binary Search?",
                new String[]{"O(n)","O(n)","O(log n)","O(1)"}, 2, 1, "DSA"));
        qs.add(new Question("Which data structure uses FIFO?",
                new String[]{"Stack","Tree","Queue","Graph"}, 2, 1, "DSA"));
        qs.add(new Question("What is the worst-case time complexity of Bubble Sort?",
                new String[]{"O(n log n)","O(n)","O(n)","O(log n)"}, 2, 2, "DSA"));
        qs.add(new Question("Which traversal visits Left  Root  Right?",
                new String[]{"Preorder","Inorder","Postorder","Level-order"}, 1, 2, "DSA"));
        qs.add(new Question("Which algorithm is used to find the shortest path in an unweighted graph?",
                new String[]{"DFS","BFS","Dijkstra","Bellman-Ford"}, 1, 2, "DSA"));
        qs.add(new Question("What is the height of a complete binary tree with n nodes?",
                new String[]{"O(n)","O(log n)","O(n)","O(1)"}, 1, 3, "DSA"));
        qs.add(new Question("Which sorting algorithm is stable and has O(n log n) complexity?",
                new String[]{"Quick Sort","Heap Sort","Merge Sort","Selection Sort"}, 2, 3, "DSA"));
        qs.add(new Question("How do you detect a cycle in a linked list?",
                new String[]{"Using a stack","Floyd's cycle detection (slow-fast pointers)",
                        "Sorting the list","Using recursion"}, 1, 3, "DSA"));
        qs.add(new Question("What is the time complexity of inserting into a Hash Table (average)?",
                new String[]{"O(n)","O(log n)","O(1)","O(n)"}, 2, 4, "DSA"));
        qs.add(new Question("Which data structure is best for implementing a priority queue?",
                new String[]{"Stack","Linked List","Heap","Array"}, 2, 4, "DSA"));
        qs.add(new Question("What is the recurrence for Merge Sort?",
                new String[]{"T(n)=T(n-1)+O(1)","T(n)=2T(n/2)+O(n)","T(n)=T(n/2)+O(1)","T(n)=2T(n-1)+O(n)"}, 1, 4, "DSA"));
        qs.add(new Question("Which algorithm finds MST using greedy edge selection?",
                new String[]{"Prim's","Dijkstra","Bellman-Ford","Floyd-Warshall"}, 0, 5, "DSA"));
        qs.add(new Question("What is the space complexity of recursive DFS on a graph with V vertices?",
                new String[]{"O(1)","O(V)","O(E)","O(V+E)"}, 1, 5, "DSA"));
        qs.add(new Question("Which technique does the 0/1 Knapsack problem use?",
                new String[]{"Greedy","Divide and Conquer","Dynamic Programming","Backtracking"}, 2, 5, "DSA"));
        return qs;
    }
}
class JavaBasics extends Topic {

    public JavaBasics() {
        super("Java Basics",
              "Java is a high-level, object-oriented, platform-independent " +
              "programming language developed by Sun Microsystems.");
    }

    @Override
    public void displayContent() {
        System.out.println("\n");
        System.out.println("          Java Basics  Learn Mode        ");
        System.out.println("");
        System.out.println(" Definition:\n  " + getDefinition());
        System.out.println("\n Key Concepts:");
        System.out.println("   JDK, JRE, JVM  roles and differences");
        System.out.println("   Data Types: Primitive vs Non-Primitive");
        System.out.println("   Control Statements: if-else, switch, loops");
        System.out.println("   Arrays, Strings, StringBuilder");
        System.out.println("   Exception Handling: try-catch-finally, throw, throws");
        System.out.println("   Collections Framework: List, Set, Map, Queue");
        System.out.println("   Multithreading: Thread, Runnable, Synchronization");
        System.out.println("   Java 8 Features: Lambda, Stream API, Optional");
        System.out.println("\n Important Interview Notes:");
        System.out.println("   String vs StringBuilder vs StringBuffer");
        System.out.println("   Checked vs Unchecked exceptions");
        System.out.println("   HashMap internal working");
        System.out.println("   Difference between == and .equals()");
        System.out.println("   final, finally, finalize differences");
    }

    @Override
    public List<Question> getQuestions() {
        List<Question> qs = new ArrayList<>();
        qs.add(new Question("Which component converts Java bytecode to machine code at runtime?",
                new String[]{"JDK","JRE","JVM","Compiler"}, 2, 1, "Java Basics"));
        qs.add(new Question("Which keyword prevents a variable from being changed?",
                new String[]{"static","final","abstract","private"}, 1, 1, "Java Basics"));
        qs.add(new Question("Which of the following is NOT a primitive type in Java?",
                new String[]{"int","float","String","boolean"}, 2, 1, "Java Basics"));
        qs.add(new Question("What does the 'static' keyword mean for a method?",
                new String[]{"It belongs to the object","It belongs to the class",
                        "It cannot be called","It is abstract"}, 1, 2, "Java Basics"));
        qs.add(new Question("Which collection does NOT allow duplicate elements?",
                new String[]{"ArrayList","LinkedList","HashSet","Vector"}, 2, 2, "Java Basics"));
        qs.add(new Question("What is autoboxing in Java?",
                new String[]{"Converting int[] to Integer[]","Automatic conversion between primitive and wrapper",
                        "Converting String to int","Boxing a variable in a method"}, 1, 2, "Java Basics"));
        qs.add(new Question("Which block always executes in exception handling?",
                new String[]{"try","catch","finally","throw"}, 2, 3, "Java Basics"));
        qs.add(new Question("Which interface must be implemented to make a class serializable?",
                new String[]{"Runnable","Cloneable","Comparable","Serializable"}, 3, 3, "Java Basics"));
        qs.add(new Question("What is the default value of an int instance variable?",
                new String[]{"-1","null","0","undefined"}, 2, 3, "Java Basics"));
        qs.add(new Question("Which HashMap method returns a value or default if key absent?",
                new String[]{"get()","put()","getOrDefault()","containsKey()"}, 2, 4, "Java Basics"));
        qs.add(new Question("What does String.intern() do?",
                new String[]{"Converts String to int","Returns canonical String from pool",
                        "Creates a new String object","Compares two Strings"}, 1, 4, "Java Basics"));
        qs.add(new Question("Which Java 8 feature enables functional-style stream operations?",
                new String[]{"Generics","Lambda expressions","Annotations","Enums"}, 1, 4, "Java Basics"));
        qs.add(new Question("What is the time complexity of HashMap.get() in worst case?",
                new String[]{"O(1)","O(log n)","O(n)","O(n)"}, 2, 5, "Java Basics"));
        qs.add(new Question("Which garbage collection algorithm uses generational collection?",
                new String[]{"Mark-Sweep","Reference Counting","G1 GC (Garbage First)","Stop-the-world"}, 2, 5, "Java Basics"));
        qs.add(new Question("What does the volatile keyword guarantee?",
                new String[]{"Thread safety","Visibility of changes across threads",
                        "Atomicity","Synchronization"}, 1, 5, "Java Basics"));
        return qs;
    }
}

class OperatingSystem extends Topic {

    public OperatingSystem() {
        super("Operating System",
              "An Operating System is system software that manages computer hardware, " +
              "software resources, and provides common services for programs.");
    }

    @Override
    public void displayContent() {
        System.out.println("\n");
        System.out.println("       Operating System  Learn Mode      ");
        System.out.println("");
        System.out.println(" Definition:\n  " + getDefinition());
        System.out.println("\n Key Concepts:");
        System.out.println("   Process Management: states, PCB, context switching");
        System.out.println("   CPU Scheduling: FCFS, SJF, Round Robin, Priority");
        System.out.println("   Memory Management: Paging, Segmentation, Virtual Memory");
        System.out.println("   Deadlock: Conditions, Prevention, Avoidance, Detection");
        System.out.println("   File Systems: FAT, NTFS, EXT");
        System.out.println("   Synchronization: Mutex, Semaphore, Monitor");
        System.out.println("   I/O Management & Device Drivers");
        System.out.println("\n Important Interview Notes:");
        System.out.println("   Four necessary conditions for deadlock");
        System.out.println("   Difference between process and thread");
        System.out.println("   Paging vs Segmentation");
        System.out.println("   Thrashing in virtual memory");
        System.out.println("   Banker's Algorithm for deadlock avoidance");
    }

    @Override
    public List<Question> getQuestions() {
        List<Question> qs = new ArrayList<>();
        qs.add(new Question("Which scheduling algorithm gives the CPU to the process that arrives first?",
                new String[]{"SJF","Round Robin","FCFS","Priority"}, 2, 1, "OS"));
        qs.add(new Question("What is a process?",
                new String[]{"A program on disk","A program in execution","A CPU core","A memory block"}, 1, 1, "OS"));
        qs.add(new Question("Which of the following is NOT a state of a process?",
                new String[]{"Ready","Running","Sleeping","Blocked"}, 2, 1, "OS"));
        qs.add(new Question("What is the main purpose of virtual memory?",
                new String[]{"Speed up CPU","Run programs larger than physical RAM",
                        "Reduce disk usage","Increase clock speed"}, 1, 2, "OS"));
        qs.add(new Question("Which condition is NOT required for a deadlock?",
                new String[]{"Mutual Exclusion","Hold and Wait","Preemption","Circular Wait"}, 2, 2, "OS"));
        qs.add(new Question("What is a semaphore?",
                new String[]{"A memory region","A synchronization variable",
                        "A CPU register","A page table entry"}, 1, 2, "OS"));
        qs.add(new Question("What is thrashing?",
                new String[]{"High CPU utilization","Excessive paging causing low CPU utilization",
                        "A fast scheduling algorithm","Cache overflow"}, 1, 3, "OS"));
        qs.add(new Question("What is the difference between a process and a thread?",
                new String[]{"A thread has its own memory space","A process is lighter than a thread",
                        "Threads share the process's memory space","There is no difference"}, 2, 3, "OS"));
        qs.add(new Question("Which page replacement algorithm replaces the page not used for the longest time?",
                new String[]{"FIFO","LRU","Optimal","Random"}, 2, 3, "OS"));
        qs.add(new Question("What is context switching?",
                new String[]{"Switching between users","Saving and restoring CPU state of a process",
                        "Changing the OS","Swapping memory pages"}, 1, 4, "OS"));
        qs.add(new Question("Which algorithm avoids deadlock by checking system state before allocation?",
                new String[]{"Round Robin","Banker's Algorithm","Paging","LRU"}, 1, 4, "OS"));
        qs.add(new Question("What is the Translation Lookaside Buffer (TLB)?",
                new String[]{"A type of RAM","A cache for page table entries",
                        "A CPU register","A disk cache"}, 1, 4, "OS"));
        qs.add(new Question("What is a race condition?",
                new String[]{"CPU overheating","Outcome depends on timing of concurrent threads",
                        "Disk read error","Memory overflow"}, 1, 5, "OS"));
        qs.add(new Question("Which problem does the Producer-Consumer problem illustrate?",
                new String[]{"CPU scheduling","Deadlock","Process synchronization","Memory fragmentation"}, 2, 5, "OS"));
        qs.add(new Question("What is Belady's Anomaly?",
                new String[]{"More frames cause more page faults in FIFO","LRU always optimal",
                        "OPT is unpredictable","Round Robin causes starvation"}, 0, 5, "OS"));
        return qs;
    }
}

class Aptitude extends Topic {

    public Aptitude() {
        super("Aptitude",
              "Aptitude covers quantitative reasoning, logical thinking, and " +
              "verbal ability tested in placement and technical interview rounds.");
    }

    @Override
    public void displayContent() {
        System.out.println("\n");
        System.out.println("           Aptitude  Learn Mode          ");
        System.out.println("");
        System.out.println(" Definition:\n  " + getDefinition());
        System.out.println("\n Key Topics:");
        System.out.println("   Number Systems: Binary, Octal, Hexadecimal conversions");
        System.out.println("   Percentages, Profit & Loss, Simple & Compound Interest");
        System.out.println("   Time & Work, Pipes & Cisterns");
        System.out.println("   Speed, Distance & Time");
        System.out.println("   Logical Reasoning: Series, Analogies, Puzzles");
        System.out.println("   Permutation & Combination, Probability");
        System.out.println("   Data Interpretation: Tables, Bar Charts, Pie Charts");
        System.out.println("\n Tips:");
        System.out.println("   Practice mental math daily");
        System.out.println("   Learn shortcut formulas");
        System.out.println("   Time management is crucial in aptitude tests");
        System.out.println("   Solve previous year placement papers");
    }

    @Override
    public List<Question> getQuestions() {
        List<Question> qs = new ArrayList<>();
        qs.add(new Question("What is 15% of 200?",
                new String[]{"25","30","35","40"}, 1, 1, "Aptitude"));
        qs.add(new Question("If a = 2, b = 3, what is a^b + b^a?",
                new String[]{"13","17","15","11"}, 0, 1, "Aptitude"));
        qs.add(new Question("Which is the next number in: 2, 4, 8, 16, ?",
                new String[]{"24","32","30","28"}, 1, 1, "Aptitude"));
        qs.add(new Question("A train travels 60 km in 1 hour. How long to travel 150 km?",
                new String[]{"2 hours","2.5 hours","3 hours","1.5 hours"}, 1, 2, "Aptitude"));
        qs.add(new Question("Simple Interest on Rs.1000 at 5% per annum for 3 years?",
                new String[]{"Rs.100","Rs.150","Rs.200","Rs.250"}, 1, 2, "Aptitude"));
        qs.add(new Question("A can do a job in 10 days, B in 15 days. Together in how many days?",
                new String[]{"5","6","7","8"}, 1, 2, "Aptitude"));
        qs.add(new Question("What is the decimal value of binary 1011?",
                new String[]{"9","10","11","12"}, 2, 3, "Aptitude"));
        qs.add(new Question("If 20% of x = 50, find x.",
                new String[]{"200","250","300","150"}, 1, 3, "Aptitude"));
        qs.add(new Question("How many ways can 3 people be seated from 5?",
                new String[]{"10","20","60","120"}, 2, 3, "Aptitude"));
        qs.add(new Question("Compound Interest on Rs.1000 at 10% for 2 years?",
                new String[]{"Rs.200","Rs.210","Rs.100","Rs.220"}, 1, 4, "Aptitude"));
        qs.add(new Question("A pipe fills a tank in 4 hours; another empties in 6 hours. Net fill time?",
                new String[]{"10 hrs","12 hrs","8 hrs","6 hrs"}, 1, 4, "Aptitude"));
        qs.add(new Question("What is the probability of getting a prime number on rolling a die?",
                new String[]{"1/2","1/3","2/3","1/6"}, 0, 4, "Aptitude"));
        qs.add(new Question("Next term: 1, 1, 2, 3, 5, 8, ?",
                new String[]{"11","12","13","14"}, 2, 5, "Aptitude"));
        qs.add(new Question("A sells at 20% profit, B buys at 10% discount on marked price. If CP=100, find selling price after B's sale.",
                new String[]{"108","120","96","112"}, 0, 5, "Aptitude"));
        qs.add(new Question("Two trains of length 100m and 150m travel at 60 km/h and 90 km/h opposite directions. Time to cross?",
                new String[]{"6 sec","7.2 sec","8 sec","5.4 sec"}, 1, 5, "Aptitude"));
        return qs;
    }
}

class LearnMode {
    private List<Topic> topics;

    public LearnMode() {
        topics = new ArrayList<>(Arrays.asList(
                new DBMS(), new OOPS(), new DSA(),
                new JavaBasics(), new OperatingSystem(), new Aptitude()
        ));
    }

    public void start(Scanner sc) {
        System.out.println("\n");
        System.out.println("              LEARN MODE                  ");
        System.out.println("");
        System.out.println("  Available Topics:");
        for (int i = 0; i < topics.size(); i++)
            System.out.println("  " + (i + 1) + ". " + topics.get(i).getName());
        System.out.println("  0. Back to Main Menu");
        System.out.print("\n  Enter your choice: ");

        int ch = Util.getInt(sc);
        if (ch == 0) return;
        if (ch < 1 || ch > topics.size()) {
            System.out.println("   Invalid choice!"); return;
        }
        topics.get(ch - 1).displayContent();
        System.out.println("\n  Press Enter to continue...");
        sc.nextLine();
    }
}

class TestMode {
    private List<Topic> topics;

    public TestMode() {
        topics = new ArrayList<>(Arrays.asList(
                new DBMS(), new OOPS(), new DSA(),
                new JavaBasics(), new OperatingSystem(), new Aptitude()
        ));
    }

    public Result start(Scanner sc) {
        System.out.println("\n");
        System.out.println("              TEST MODE                   ");
        System.out.println("");
        System.out.println("  Select Topic:");
        for (int i = 0; i < topics.size(); i++)
            System.out.println("  " + (i + 1) + ". " + topics.get(i).getName());
        System.out.println("  " + (topics.size() + 1) + ". Cumulative Test (All Topics)");
        System.out.println("  0. Back to Main Menu");
        System.out.print("\n  Enter your choice: ");

        int ch = Util.getInt(sc);
        if (ch == 0) return null;

        List<Question> questions;
        String testTopicName;

        if (ch == topics.size() + 1) {
            questions   = buildCumulative();
            testTopicName = "Cumulative";
        } else if (ch >= 1 && ch <= topics.size()) {
            questions   = topics.get(ch - 1).getQuestions();
            testTopicName = topics.get(ch - 1).getName();
        } else {
            System.out.println("   Invalid choice!"); return null;
        }

        questions.sort(Comparator.comparingInt(Question::getDifficultyLevel));

        return runTest(sc, questions, testTopicName);
    }

    private List<Question> buildCumulative() {
        List<Question> all = new ArrayList<>();
        for (Topic t : topics) all.addAll(t.getQuestions());
        Collections.shuffle(all);
        return all.subList(0, Math.min(20, all.size()));
    }

    private Result runTest(Scanner sc, List<Question> questions, String topicName) {
        int score = 0;
        Map<String, int[]> topicStats = new LinkedHashMap<>();

        System.out.println("\n   Starting Test: " + topicName + " ");
        System.out.println("  Total Questions : " + questions.size());
        System.out.println("  Type the letter (a/b/c/d) to answer.\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            q.display(i + 1);
            System.out.print("  Your answer: ");
            String ans = sc.next().trim().toLowerCase();

            int ansIdx = -1;
            if      (ans.equals("a")) ansIdx = 0;
            else if (ans.equals("b")) ansIdx = 1;
            else if (ans.equals("c")) ansIdx = 2;
            else if (ans.equals("d")) ansIdx = 3;

            String tName = q.getTopicName();
            topicStats.putIfAbsent(tName, new int[]{0, 0});
            topicStats.get(tName)[1]++;

            if (ansIdx == q.getCorrectIndex()) {
                System.out.println("   Correct!");
                score++;
                topicStats.get(tName)[0]++;
            } else {
                char correct = (char)('a' + q.getCorrectIndex());
                System.out.println("   Wrong! Correct answer: " + correct
                        + ") " + q.getOptions()[q.getCorrectIndex()]);
            }
        }

        return new Result(topicName, score, questions.size(), topicStats);
    }
}
// NOTE: because Java requires a class for static methods and we want
// everything in ONE file, the helper is placed here as a package-private class.
class Util {
    static int getInt(Scanner sc) {
        while (true) {
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("    Please enter a valid number: ");
            }
        }
    }
}

public class InterviewPrepSystem {

    static int getInt(Scanner sc) { return Util.getInt(sc); }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("");
        System.out.println("  INTERVIEW PREPARATION LEARNING SYSTEM   ");
        System.out.println("");
        System.out.print("  Enter your name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) name = "Student";

        User      user     = new User(name);
        LearnMode learnMode = new LearnMode();
        TestMode  testMode  = new TestMode();

        System.out.println("\n  Welcome, " + name + "! Let's get started. ");

        boolean running = true;
        while (running) {
            System.out.println("\n");
            System.out.println("               MAIN MENU                  ");
            System.out.println("");
            System.out.println("  1. Learn Mode");
            System.out.println("  2. Take Test Mode");
            System.out.println("  3. View My Test History");
            System.out.println("  4. Exit");
            System.out.print("\n  Enter your choice: ");

            int choice = Util.getInt(sc);
            switch (choice) {
                case 1:
                    learnMode.start(sc);
                    break;
                case 2:
                    Result result = testMode.start(sc);
                    if (result != null) {
                        result.displayResult();
                        user.addResult(result);
                        System.out.println("\n  Press Enter to continue...");
                        sc.nextLine();
                    }
                    break;
                case 3:
                    user.showHistory();
                    System.out.println("\n  Press Enter to continue...");
                    sc.nextLine();
                    break;
                case 4:
                    System.out.println("\n   Thank you, " + name
                            + "! Keep preparing. All the best! ");
                    running = false;
                    break;
                default:
                    System.out.println("   Invalid choice. Please try again.");
            }
        }
        sc.close();
    }
}
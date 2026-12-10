// =================================================================================
// ALIYYAH SAFIAH BINTI HAZLY (305604) - REAL TIME PROGRAMMING INDIVIDUAL ASSIGNMENT
// =================================================================================

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

public class UniversityCourseRegistration {

    public static void main(String[] args) {

        System.out.println("UNIVERSITY COURSE REGISTRATION SYSTEM");

        // =======================
        // TASK 1: CONCURRENT LIST
        // =======================
        CopyOnWriteArrayList<String> registrations = new CopyOnWriteArrayList<>();

        // Course Codes
        String[] courses = {
                "STIWK3014",
                "STIA1113",
                "STQS1013",
                "STIN1013",
                "STID1103"
        };

        // Add 50 registration records
        for(int i = 1; i <= 50; i++) {
            String studID = String.format("S%04d", i);

            String course = courses[(i - 1) % courses.length];

            registrations.add(studID + " - " + course);
        }

        // Display all registration records
        System.out.println("\nAll Registration Records: ");

        for(String record : registrations) {
            System.out.println(record);
        }

        // Display total num of registration request
        System.out.println("\nTotal Registrations: " + registrations.size());

        // Check whether a specific course exists
        boolean courseExists = registrations.stream().anyMatch(record -> record.contains("STIWK3014"));

        System.out.println("Does STIWK3014 exist? " + courseExists);

        // Demonstrate contains() method
        System.out.println("Does registration S0001 - STIWK3014 exist? " + registrations.contains("S0001 - STIWK3014"));

        // Retrieve record at index position 10
        System.out.println("Record at index 10: " + registrations.get(10));

        // ======================
        // TASK 2: CONCURRENT SET
        // ======================
        Set<String> courseSet = ConcurrentHashMap.newKeySet();

        courseSet.add("STIWK3014");
        courseSet.add("STIA1113");
        courseSet.add("STQS1013");
        courseSet.add("STIN1013");
        courseSet.add("STID1103");

        // Attempt to add duplicate course codes
        System.out.println("\nAdding duplicate STIWK3014: " + courseSet.add("STIWK3014"));

        // Display all unique course code
        System.out.println("\nUnique Course Codes: ");

        for (String course: courseSet ) {
            System.out.println(course);
        }

        // Check whether a course code exists
        System.out.println("\nDoes STIA1113 exist? " + courseSet.contains("STIA1113"));

        // Remove one course code
        courseSet.remove("STID1103");

        System.out.println("\nAfter removing STID1103: " + courseSet);

        // Display total num of unique courses
        System.out.println("Total unique courses: " +courseSet.size());

        // ======================
        // TASK 3: CONCURRENT MAP
        //=======================
        ConcurrentHashMap<String, String> studRegistrations = new ConcurrentHashMap<>();

        // Add 50 stud course records
        for (int i = 1; i <= 50; i++) {
            String studID = String.format("S%04d", i);
            String course = courses[(i - 1) % courses.length];

            studRegistrations.put(studID, course);
        }

        // Display total num of stud registrations
        System.out.println("\nTotal Student Registrations: " + studRegistrations.size());

        // Retrieve the course registered by a specific stud
        System.out.println("Course registered by S0001: " + studRegistrations.get("S0001"));

        // Update the course registered by a stud
        studRegistrations.replace("S0001", "STIA1113");

        System.out.println("\nAfter updating S0001: ");
        System.out.println("New Course: " + studRegistrations.get("S0001"));

        // Check whether a studID exists
        System.out.println("\nDoes student S0001 exist? " + studRegistrations.containsKey("S0001"));

        // Remove a stud registration
        studRegistrations.remove("S0002");

        System.out.println("\nAfter removing S0002: ");
        System.out.println("Does student S0002 exist? " + studRegistrations.containsKey("S0002"));

        // Display all student registrations
        System.out.println("\nAll Student Registrations:");

        studRegistrations.forEach((studID, course) -> System.out.println(studID + " - " + course));

        System.out.println("\nTotal Registrations After Removal: " + studRegistrations.size());

        // ========================
        // TASK 4: CONCURRENT QUEUE
        // ========================

        ConcurrentLinkedQueue<String> registrationQueue = new ConcurrentLinkedQueue<>();

        // Add registration request into the queue
        registrationQueue.offer("S0051 - STIWK3014");
        registrationQueue.offer("S0052 - STIA1113");
        registrationQueue.offer("S0053 - STQS1013");
        registrationQueue.offer("S0054 - STIN1013");
        registrationQueue.offer("S0055 - STID1103");

        // Display the first request waiting to be processed
        System.out.println("\nFirst Request: " + registrationQueue.peek());

        // Process registration request one by one
        System.out.println("\nProcessing Registration Requests: ");

        while (!registrationQueue.isEmpty()) {
            String request = registrationQueue.poll();
            System.out.println("Processed: " + request);
        }

        // Check whether the queue is empty
        System.out.println("\nIs the registration queue empty? " + registrationQueue.isEmpty());

        // ================================
        // TASK 5: PARALLEL STREAM ANALYSIS
        // ================================

        // Count students registered for each course
        System.out.println("\nStudent Count for Each Course: ");

        long highestCount = 0;

        for (String course : courses) {
            long count = studRegistrations.values()
                    .parallelStream()
                    .filter(c -> c.equals(course))
                    .count();

            System.out.println(course + ": " + count + " students");

            if (count > highestCount) {
                highestCount = count;
            }
        }
            // Identify the most popular course
            System.out.println("\nMost Popular Course: ");

            for(String course : courses) {
                long count = studRegistrations.values()
                        .parallelStream()
                        .filter(c -> c.equals(course))
                        .count();

                if (count == highestCount) {
                    System.out.println(course + " with " + count + " students");
                }
            }

            // Display thread names used during parallel processing
            System.out.println("\nThread Names Used: ");

            studRegistrations.entrySet()
                    .parallelStream()
                    .forEach(entry ->
                            System.out.println(entry.getKey() + " - " + Thread.currentThread().getName())
                    );
        }
    }

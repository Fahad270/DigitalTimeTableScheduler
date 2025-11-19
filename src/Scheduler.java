import java.util.*;

public class Scheduler {

    public static void generateTimetable() {
        // Loading the Data from the db
        List<Teacher> teachers = DBHelper.getTeachers();
        List<Classes> classes = DBHelper.getClasses();
        List<Subjects> subjects = DBHelper.getSubjects();
        List<Room> rooms = DBHelper.getRooms();
        List<TimeSlot> slots = DBHelper.getTimeslots();

        // Clearing old timetable
        try {
            // truncate deletes only the values stored in the db not the entire structure
            // like delete statement.....
            DBHelper.getConnection().createStatement().execute("TRUNCATE TABLE timetable");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Busy tracking
        /*
         * HashMap
         * teacherBusy[5] = {7}
         * classBusy[2] = {7}
         * roomBusy[4] = {7}
         * Tr number 5 already have a lecture in the slot 7 cannot reassign
         * same goes with other tablessss...
         */
        Map<Integer, Set<Integer>> teacherBusy = new HashMap<>();
        Map<Integer, Set<Integer>> classBusy = new HashMap<>();
        Map<Integer, Set<Integer>> roomBusy = new HashMap<>();

        // Creating empty hashmaps/sets for each teacher each here reps for each ids
        // same goes with classbusy and roombusy
        for (Teacher t : teachers)
            // put is used for adding the a new key value pair in the hashmap if already
            // exists then it updates it
            teacherBusy.put(t.getId(), new HashSet<>());
        for (Classes c : classes)
            classBusy.put(c.getId(), new HashSet<>());
        for (Room r : rooms)
            roomBusy.put(r.getId(), new HashSet<>());

        // Shuffle for randomization collections contains list,set,map...other ds
        Collections.shuffle(slots);

        // MAIN LOOP - For each class
        for (Classes cls : classes) {
            // foreach loop accessing all the values stored in the Classes list

            // Track periods assigned per subject for this class
            Map<Integer, Integer> subjectPeriods = new HashMap<>();

            for (Subjects sub : subjects) {
                // assiging 0 lecs to each subs at (start)
                subjectPeriods.put(sub.getId(), 0);
            }

            // Iterate through timeslots
            for (TimeSlot ts : slots) {

                // Skip if class already has something scheduled
                // comparing ids if already there then do nothing continue!!! no assignment
                // required
                if (classBusy.get(cls.getId()).contains(ts.getId())) {
                    continue;
                }

                // Find a subject that needs more periods
                // Each subject ka we are checking if their periodsperweek is completed or not
                // if not then we assign it if the subject has already completed its periodnums
                // no need for assigning
                Subjects selectedSubject = null;
                for (Subjects sub : subjects) {
                    int assigned = subjectPeriods.get(sub.getId());
                    if (assigned < sub.getPeriodsPerWeek()) {
                        selectedSubject = sub;
                        break;
                    }
                }
                if (selectedSubject == null) {
                    continue; // All subjects scheduled
                }

                // Find available teacher for this subject
                Teacher selectedTeacher = null;
                for (Teacher t : teachers) {
                    // If the tr can teach the subject and is free then assign it
                    if (t.getSubid() == selectedSubject.getId()
                            && !teacherBusy.get(t.getId()).contains(ts.getId())) {
                        selectedTeacher = t;
                        break;
                    }
                }

                if (selectedTeacher == null) {
                    continue; // No teacher available
                }

                // Find available room with capacity
                // Cmpare the number of students and the capacity if the capacity of the room is
                // able to cate the number of students assign it or keep checking for other
                // roomss
                Room selectedRoom = null;
                for (Room r : rooms) {
                    if (r.getCapacity() >= cls.getTotalstuds()
                            && !roomBusy.get(r.getId()).contains(ts.getId())) {
                        selectedRoom = r;
                        break;
                    }
                }

                if (selectedRoom == null) {
                    continue; // No room available
                }

                // SUCCESS - Assign this slot
                DBHelper.saveTimetable(
                        cls.getId(),
                        selectedTeacher.getId(),
                        selectedSubject.getId(),
                        selectedRoom.getId(),
                        ts.getId());

                // Mark as busy
                teacherBusy.get(selectedTeacher.getId()).add(ts.getId());
                classBusy.get(cls.getId()).add(ts.getId());
                roomBusy.get(selectedRoom.getId()).add(ts.getId());

                // Increment subject period count
                subjectPeriods.put(selectedSubject.getId(),
                        subjectPeriods.get(selectedSubject.getId()) + 1);
            }
        }

        System.out.println("Timetable generated successfully!");
    }
}
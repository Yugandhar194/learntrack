package com.airtribe.learntrack.util;

/**
 * Simple static ID generator. Static fields here make sense because
 * there should only ever be ONE running counter per entity type,
 * shared across the whole application - not one per object instance.
 */
public class IdGenerator {

    private static int studentIdCounter = 1;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 1;

    private IdGenerator() {
        // utility class - prevent instantiation
    }

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}

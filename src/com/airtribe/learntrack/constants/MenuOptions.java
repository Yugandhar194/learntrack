package com.airtribe.learntrack.constants;

public class MenuOptions {
    private MenuOptions() {
    }

    // Top-level menu
    public static final int MAIN_STUDENT_MENU = 1;
    public static final int MAIN_COURSE_MENU = 2;
    public static final int MAIN_ENROLLMENT_MENU = 3;
    public static final int MAIN_EXIT = 0;

    // Student sub-menu
    public static final int STUDENT_ADD = 1;
    public static final int STUDENT_VIEW_ALL = 2;
    public static final int STUDENT_SEARCH_BY_ID = 3;
    public static final int STUDENT_DEACTIVATE = 4;
    public static final int STUDENT_BACK = 0;

    // Course sub-menu
    public static final int COURSE_ADD = 1;
    public static final int COURSE_VIEW_ALL = 2;
    public static final int COURSE_TOGGLE_ACTIVE = 3;
    public static final int COURSE_BACK = 0;

    // Enrollment sub-menu
    public static final int ENROLLMENT_ADD = 1;
    public static final int ENROLLMENT_VIEW_FOR_STUDENT = 2;
    public static final int ENROLLMENT_MARK_COMPLETED = 3;
    public static final int ENROLLMENT_MARK_CANCELLED = 4;
    public static final int ENROLLMENT_BACK = 0;
}

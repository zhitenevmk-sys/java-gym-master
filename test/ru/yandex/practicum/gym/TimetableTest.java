package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Test;

public class TimetableTest {

    @Test
     void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        //Проверить, что за вторник не вернулось занятий
        timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        // Проверить, что за вторник не вернулось занятий
        timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0));

    }

    @Test
    void multiTestGetCountByCoaches() {
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Group group2 = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Group group3 = new Group("Акробатика для детей", Age.CHILD, 70);

        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coach2 = new Coach("Игорев", "Игорь", "Игоревич");

        TrainingSession mondayTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(group2, coach1,
                DayOfWeek.THURSDAY, new TimeOfDay(14, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(group3, coach1,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));
        TrainingSession tuesdayChildTrainingSession = new TrainingSession(group1, coach2,
                DayOfWeek.TUESDAY, new TimeOfDay(10, 0));
        TrainingSession wednesdayChildTrainingSession = new TrainingSession(group2, coach2,
                DayOfWeek.WEDNESDAY, new TimeOfDay(11, 0));

        timetable.addNewTrainingSession(mondayTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);
        timetable.addNewTrainingSession(tuesdayChildTrainingSession);
        timetable.addNewTrainingSession(wednesdayChildTrainingSession);

        timetable.getCountByCoaches();

    }

    @Test
    void singleTestGetCountByCoaches() {
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession mondayTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(mondayTrainingSession);
        timetable.getCountByCoaches();
    }

    void sameTestGetCountByCoaches() {
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Group group2 = new Group("Акробатика для взрослых", Age.ADULT, 90);

        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");
        Coach coach2 = new Coach("Игорев", "Игорь", "Игоревич");

        TrainingSession mondayTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(group2, coach1,
                DayOfWeek.THURSDAY, new TimeOfDay(14, 0));
        TrainingSession tuesdayChildTrainingSession = new TrainingSession(group1, coach2,
                DayOfWeek.TUESDAY, new TimeOfDay(10, 0));
        TrainingSession wednesdayChildTrainingSession = new TrainingSession(group2, coach2,
                DayOfWeek.WEDNESDAY, new TimeOfDay(11, 0));

        timetable.addNewTrainingSession(mondayTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(tuesdayChildTrainingSession);
        timetable.addNewTrainingSession(wednesdayChildTrainingSession);

        timetable.getCountByCoaches();
    }
}

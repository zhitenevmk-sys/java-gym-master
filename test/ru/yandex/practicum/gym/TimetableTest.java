package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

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
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        //Проверить, что за вторник не вернулось занятий
        assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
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
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).containsKey(new TimeOfDay(13, 0)));

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        assertEquals(2, timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).size());

        List<TimeOfDay> times = new ArrayList<>(timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).keySet());

        assertEquals(new TimeOfDay(13, 0), times.get(0));
        assertEquals(new TimeOfDay(20, 0), times.get(1));

        // Проверить, что за вторник не вернулось занятий
        assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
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
        assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size());

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        assertTrue(timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)).isEmpty());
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

        assertEquals(2, timetable.getCountByCoaches().size());

        assertEquals(coach1, timetable.getCountByCoaches().get(0).getCoach());
        assertEquals(3, timetable.getCountByCoaches().get(0).getCounter());

        assertEquals(coach2, timetable.getCountByCoaches().get(1).getCoach());
        assertEquals(2, timetable.getCountByCoaches().get(1).getCounter());

    }

    @Test
    void singleTestGetCountByCoaches() {
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession mondayTrainingSession = new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(mondayTrainingSession);

        assertEquals(1, timetable.getCountByCoaches().size());
        assertEquals(coach1, timetable.getCountByCoaches().get(0).getCoach());
        assertEquals(1, timetable.getCountByCoaches().get(0).getCounter());
    }

    @Test
    void shouldCountSeveralTrainingsAtSameTime() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group1 = new Group("Акробатика 1", Age.CHILD, 60);
        Group group2 = new Group("Акробатика 2", Age.ADULT, 90);

        TrainingSession mondayTrainingSessionGroup1 = new TrainingSession(group1, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession mondayTrainingSessionGroup2 = new TrainingSession(group2, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(mondayTrainingSessionGroup1);
        timetable.addNewTrainingSession(mondayTrainingSessionGroup2);

        assertEquals(1, timetable.getCountByCoaches().size());
        assertEquals(coach, timetable.getCountByCoaches().get(0).getCoach());
        assertEquals(2, timetable.getCountByCoaches().get(0).getCounter());
    }

    @Test
    void shouldReturnAllTrainingsForSameDayAndTime() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Group group2 = new Group("Акробатика для взрослых", Age.ADULT, 90);

        TrainingSession mondayTrainingSessionGroup1 = new TrainingSession(group1, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession mondayTrainingSessionGroup2 = new TrainingSession(group2, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(mondayTrainingSessionGroup1);
        timetable.addNewTrainingSession(mondayTrainingSessionGroup2);

        List<TrainingSession> trainings =
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        assertEquals(2, trainings.size());
        assertEquals(mondayTrainingSessionGroup1, trainings.get(0));
        assertEquals(mondayTrainingSessionGroup2, trainings.get(1));
    }
}

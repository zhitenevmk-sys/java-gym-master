package ru.yandex.practicum.gym;

import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;


public class Timetable {

    //private Map<DayOfWeek, Map<TimeOfDay, Map.Entry<Group, Coach>>> timetable = new HashMap<>();
    private Map<DayOfWeek, TreeMap<TimeOfDay, List<Map.Entry<Group, Coach>>>> timetable = new HashMap<>();


    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        Group group = trainingSession.getGroup();
        Coach coach = trainingSession.getCoach();

        // проверка, существует ли ключ day, после - создает новую мапу или добавляет инфу в старую
        TreeMap<TimeOfDay, List<Map.Entry<Group, Coach>>> daytable =
                timetable.computeIfAbsent(day, d -> new TreeMap<>());

        // проверка, существует ли ключ time, после - создает новый список или добавляет инфу в старый
        List<Map.Entry<Group, Coach>> training =
                daytable.computeIfAbsent(time, d -> new ArrayList<>());

        training.add(Map.entry(group, coach));

    }

    public TreeMap<TimeOfDay, List<Map.Entry<Group, Coach>>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {

        TreeMap<TimeOfDay, List<Map.Entry<Group, Coach>>> training = timetable.get(dayOfWeek);
        if (training == null) {
            return new TreeMap<>();
        }
        return training;
    }

    public List<Map.Entry<Group, Coach>> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {

        TreeMap<TimeOfDay, List<Map.Entry<Group, Coach>>> trainings = timetable.get(dayOfWeek);

        if (trainings == null) {
            return new ArrayList<>();
        }

        List<Map.Entry<Group, Coach>> training = trainings.get(timeOfDay);

        if (training == null) {
            return new ArrayList<>();
        }
        return training;
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> counterOfCoach = new HashMap<>();

        for (TreeMap<TimeOfDay, List<Map.Entry<Group, Coach>>> trainings : timetable.values()) {
            for (List<Map.Entry<Group, Coach>> training : trainings.values()) {
                for (Map.Entry<Group, Coach> t : training) {
                    Coach coach = t.getValue();
                    counterOfCoach.put(coach, counterOfCoach.getOrDefault(coach, 0) + 1);
                }
            }
        }

        List<CounterOfTrainings> counter = new ArrayList<>();
        for (Coach coach : counterOfCoach.keySet()) {
            counter.add(new CounterOfTrainings(coach, counterOfCoach.get(coach)));
        }

        Collections.sort(counter);

        return counter;
    }
}

package ua.zeros.softwind.utils;

import net.minecraft.world.entity.ai.goal.GoalSelector;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class ModGoalUtil {
    public static void printRunningGoals(GoalSelector goalSelector) {
        StringBuilder stringBuilder = new StringBuilder();
        goalSelector.getRunningGoals().forEach((wrappedGoal) -> stringBuilder.append(wrappedGoal.getGoal()).append(" | "));
        if (!stringBuilder.isEmpty()) System.out.println("Goals: " + stringBuilder);
    }

    public static List<String> getActiveGoals(GoalSelector goalSelector) {
        List<String> list = new ArrayList<>();
        goalSelector.getRunningGoals().forEach((wrappedGoal) -> list.add(wrappedGoal.getGoal().toString()));
        return list;
    }
}

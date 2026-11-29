
package com.navigator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import com.navigator.planner.task;
import com.navigator.planner.taskanalyzer;
import com.navigator.planner.testsco;

public class AppTest {

    @Test
    public void testTaskAnalyzer() {
        taskanalyzer analyzer = new taskanalyzer();

        task t = analyzer.analyzeTask(
            1, "Fix security bug", "Critical security error"
        );

        assertEquals("High", t.getpriority());
        assertEquals("Medium", t.getdifficulty());
        assertEquals(7, calculate(t));
    }

    @Test
    public void testTaskSorting() {
        taskanalyzer analyzer = new taskanalyzer();

        ArrayList<task> tasks = new ArrayList<>();

        tasks.add(analyzer.analyzeTask(1, "Simple documentation", "Typo fix"));
        tasks.add(analyzer.analyzeTask(2, "Security crash documentation", "Critical simple typo"));
        testsco scorer = new testsco();
        scorer.calculateScore(tasks);

        ArrayList<task> result = scorer.rec_Tasks(tasks, 1);

        assertEquals(2, result.get(0).getid());
        assertEquals(1, result.size());
    }

    private int calculate(task t) {
        testsco scorer = new testsco();
        ArrayList<task> tasks = new ArrayList<>();
        tasks.add(t);
        scorer.calculateScore(tasks);
        return t.getscore();
    }
}

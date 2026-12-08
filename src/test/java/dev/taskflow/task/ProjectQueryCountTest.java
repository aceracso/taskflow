package dev.taskflow.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import dev.taskflow.task.Task;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = "spring.jpa.properties.hibernate.generate_statistics=true")
@AutoConfigureMockMvc
class ProjectQueryCountTest {   // deliberately NOT @Transactional

    @Autowired MockMvc mvc;
    @Autowired ProjectRepository projects;
    @Autowired EntityManagerFactory emf;

    Statistics stats;

    @BeforeEach
    void setUp() {
        for (String name : new String[] {"Backend", "Frontend", "Docs"}) {
            Project project = new Project(name);
            project.addTask(new Task(name + " task 1"));
            project.addTask(new Task(name + " task 2"));
            projects.save(project);
        }
        stats = emf.unwrap(SessionFactory.class).getStatistics();
        stats.clear();                       // count only what the request does
    }

    @AfterEach
    void tearDown() {
        projects.deleteAll();
    }

    @Test
    void listingProjectsWithTheirTasksRunsOneQuery() throws Exception {
        mvc.perform(get("/api/projects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].tasks.length()").value(2));

        assertThat(stats.getPrepareStatementCount()).isEqualTo(1);
    }
}
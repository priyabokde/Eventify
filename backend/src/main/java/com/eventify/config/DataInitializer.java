package com.eventify.config;

import com.eventify.model.Event;
import com.eventify.model.EventTask;
import com.eventify.model.Participant;
import com.eventify.model.User;
import com.eventify.repository.EventRepository;
import com.eventify.repository.ParticipantRepository;
import com.eventify.repository.TaskRepository;
import com.eventify.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(UserRepository userRepository, 
                                      EventRepository eventRepository,
                                      TaskRepository taskRepository,
                                      ParticipantRepository participantRepository) {
        return args -> {
            // Add a default user
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setEmail("admin@eventify.com");
                admin.setPassword("password");
                admin.setName("Admin User");
                admin.setRole("Coordinator");
                userRepository.save(admin);
            }

            // Add events
            if (eventRepository.count() == 0) {
                Event e1 = new Event();
                e1.setTitle("Hackathon-code league 1.0");
                e1.setOrganizer("Organized by MCA Dept");
                e1.setLocation("Main Lab");
                e1.setEventDate("10 Nov");
                e1.setTime("09:00 AM");
                e1.setStatus("Active");
                eventRepository.save(e1);
                
                Event e2 = new Event();
                e2.setTitle("Techcruch- Technical event");
                e2.setOrganizer("Organized by IT Dept");
                e2.setLocation("Auditorium");
                e2.setEventDate("15 Nov");
                e2.setTime("10:00 AM");
                e2.setStatus("Planning");
                eventRepository.save(e2);
                
                Event e3 = new Event();
                e3.setTitle("Faculty Deveploment program Workshop");
                e3.setOrganizer("Organized by CSE Dept");
                e3.setLocation("Conf Room A");
                e3.setEventDate("20 Nov");
                e3.setTime("01:00 PM");
                e3.setStatus("Active");
                eventRepository.save(e3);
                
                Event e4 = new Event();
                e4.setTitle("oracle Workshop");
                e4.setOrganizer("Organized by MCA Dept");
                e4.setLocation("Lab Complex B");
                e4.setEventDate("25 Nov");
                e4.setTime("10:00 AM");
                e4.setStatus("Planning");
                eventRepository.save(e4);

                Event e5 = new Event();
                e5.setTitle("AI/ML Workshop");
                e5.setOrganizer("Organized by Artificial Intelligence Dept");
                e5.setLocation("Innovation Hub");
                e5.setEventDate("01 Dec");
                e5.setTime("02:00 PM");
                e5.setStatus("Active");
                eventRepository.save(e5);

                Event e6 = new Event();
                e6.setTitle("Alumni Meet");
                e6.setOrganizer("Organized by Alumni Association");
                e6.setLocation("Grand Hall");
                e6.setEventDate("15 Dec");
                e6.setTime("06:00 PM");
                e6.setStatus("Planning");
                eventRepository.save(e6);

                Event e7 = new Event();
                e7.setTitle("Industry symposium");
                e7.setOrganizer("Organized by T&P Cell");
                e7.setLocation("Main Auditorium");
                e7.setEventDate("20 Dec");
                e7.setTime("09:30 AM");
                e7.setStatus("Active");
                eventRepository.save(e7);
            }

            // Add tasks
            if (taskRepository.count() == 0) {
                EventTask t1 = new EventTask();
                t1.setTitle("Finalize Guest List");
                t1.setEventName("Spectra Cultural Fest");
                t1.setPriority("High");
                t1.setAssigneeName("John Doe");
                t1.setDueDate("Oct 18");
                t1.setStatus("To Do");
                taskRepository.save(t1);

                EventTask t2 = new EventTask();
                t2.setTitle("Print Banners & Posters");
                t2.setEventName("Tech Symposium 2026");
                t2.setPriority("High");
                t2.setAssigneeName("Mark Lee");
                t2.setDueDate("Oct 10");
                t2.setStatus("In Progress");
                taskRepository.save(t2);

                EventTask t3 = new EventTask();
                t3.setTitle("Book Auditorium");
                t3.setEventName("Tech Symposium 2026");
                t3.setPriority("Low");
                t3.setAssigneeName("Sarah W");
                t3.setDueDate("Completed");
                t3.setStatus("Done");
                taskRepository.save(t3);
            }

            // Add participants
            if (participantRepository.count() == 0) {
                Participant p1 = new Participant();
                p1.setName("Alex Johnson");
                p1.setEmail("alex.j@student.edu");
                p1.setEventRegistered("Tech Symposium 2026");
                p1.setRegistrationDate("Oct 01, 2026");
                p1.setStatus("Confirmed");
                participantRepository.save(p1);
            }
        };
    }
}

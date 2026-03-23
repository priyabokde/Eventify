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
                t1.setEventName("Hackathon-code league 1.0");
                t1.setPriority("High");
                t1.setAssigneeName("John Doe (Coordinator)");
                t1.setDueDate("Nov 05");
                t1.setStatus("To Do");
                taskRepository.save(t1);

                EventTask t2 = new EventTask();
                t2.setTitle("Print Banners & Posters");
                t2.setEventName("Techcruch- Technical event");
                t2.setPriority("High");
                t2.setAssigneeName("Mark Lee (Design Lead)");
                t2.setDueDate("Nov 10");
                t2.setStatus("In Progress");
                taskRepository.save(t2);

                EventTask t3 = new EventTask();
                t3.setTitle("Book Auditorium");
                t3.setEventName("AI/ML Workshop");
                t3.setPriority("Low");
                t3.setAssigneeName("Sarah W (Logistics)");
                t3.setDueDate("Completed");
                t3.setStatus("Done");
                taskRepository.save(t3);

                EventTask t4 = new EventTask();
                t4.setTitle("Order Catering");
                t4.setEventName("Alumni Meet");
                t4.setPriority("Medium");
                t4.setAssigneeName("David Kim (Food Manager)");
                t4.setDueDate("Dec 10");
                t4.setStatus("To Do");
                taskRepository.save(t4);

                EventTask t5 = new EventTask();
                t5.setTitle("Setup PA System");
                t5.setEventName("Industry symposium");
                t5.setPriority("High");
                t5.setAssigneeName("Alex G (Tech Support)");
                t5.setDueDate("Dec 18");
                t5.setStatus("In Progress");
                taskRepository.save(t5);

                EventTask t6 = new EventTask();
                t6.setTitle("Send Invitations");
                t6.setEventName("Faculty Deveploment program Workshop");
                t6.setPriority("Medium");
                t6.setAssigneeName("Emily R (PR Head)");
                t6.setDueDate("Nov 12");
                t6.setStatus("To Do");
                taskRepository.save(t6);
            }

            // Add participants
            if (participantRepository.count() == 0) {
                Participant p1 = new Participant();
                p1.setName("Alex Johnson");
                p1.setEmail("alex.j@student.edu");
                p1.setEventRegistered("Techcruch- Technical event");
                p1.setRegistrationDate("Nov 01, 2026");
                p1.setStatus("Confirmed");
                participantRepository.save(p1);

                Participant p2 = new Participant();
                p2.setName("Priya Sharma");
                p2.setEmail("priya.s@student.edu");
                p2.setEventRegistered("Hackathon-code league 1.0");
                p2.setRegistrationDate("Oct 28, 2026");
                p2.setStatus("Pending");
                participantRepository.save(p2);

                Participant p3 = new Participant();
                p3.setName("Michael Chen");
                p3.setEmail("m.chen@student.edu");
                p3.setEventRegistered("AI/ML Workshop");
                p3.setRegistrationDate("Nov 05, 2026");
                p3.setStatus("Confirmed");
                participantRepository.save(p3);

                Participant p4 = new Participant();
                p4.setName("Samantha Davis");
                p4.setEmail("sdavis@student.edu");
                p4.setEventRegistered("oracle Workshop");
                p4.setRegistrationDate("Nov 10, 2026");
                p4.setStatus("Waitlisted");
                participantRepository.save(p4);

                Participant p5 = new Participant();
                p5.setName("Rohit Verma");
                p5.setEmail("rverma@alumni.edu");
                p5.setEventRegistered("Alumni Meet");
                p5.setRegistrationDate("Dec 01, 2026");
                p5.setStatus("Confirmed");
                participantRepository.save(p5);
            }
        };
    }
}

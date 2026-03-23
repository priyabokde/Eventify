const API_BASE_URL = 'http://localhost:8080/api';

document.addEventListener('DOMContentLoaded', () => {

    /* --- DOM Elements --- */
    const loginForm = document.getElementById('loginForm');
    const loginOverlay = document.getElementById('loginOverlay');
    const appWrapper = document.getElementById('appWrapper');
    const logoutBtn = document.getElementById('logoutBtn');
    
    const navItems = document.querySelectorAll('.nav-item');
    const viewModules = document.querySelectorAll('.view-module');
    const themeToggle = document.getElementById('themeToggle');
    const body = document.body;

    /* --- Login Module (Module 1) --- */
    loginForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        
        const btn = loginForm.querySelector('button');
        const originalText = btn.innerHTML;
        btn.innerHTML = '<i class="ri-loader-4-line ri-spin"></i> Authenticating...';
        
        const emailInput = loginForm.querySelector('input[type="email"]').value;
        const passwordInput = loginForm.querySelector('input[type="password"]').value;

        try {
            const response = await fetch(`${API_BASE_URL}/auth/login`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ email: emailInput, password: passwordInput })
            });

            if (response.ok) {
                const data = await response.json();
                if (data.success) {
                    loginOverlay.classList.add('hidden');
                    appWrapper.classList.remove('hidden');
                    // Store user data if needed
                    localStorage.setItem('currentUser', JSON.stringify(data));
                    
                    // Fetch initial data for dashboard
                    fetchDashboardStats();
                    fetchEvents();
                } else {
                    alert('Invalid credentials');
                }
            } else {
                alert('Login failed. Check your credentials or backend connection.');
            }
        } catch (error) {
            console.error('Error during login:', error);
            alert('Cannot connect to the server. Is the Spring Boot backend running on port 8080?');
        } finally {
            btn.innerHTML = originalText;
        }
    });

    // Handle logout
    logoutBtn.addEventListener('click', () => {
        appWrapper.classList.add('hidden');
        loginOverlay.classList.remove('hidden');
        loginForm.reset();
        localStorage.removeItem('currentUser');
    });

    /* --- SPA Navigation Logic (Modules 2-8) --- */
    navItems.forEach(item => {
        item.addEventListener('click', (e) => {
            e.preventDefault();
            
            navItems.forEach(nav => nav.classList.remove('active'));
            item.classList.add('active');

            const targetId = item.getAttribute('data-target');

            viewModules.forEach(mod => {
                mod.classList.remove('active');
                mod.classList.add('hidden');
            });

            const targetModule = document.getElementById(targetId);
            if(targetModule) {
                targetModule.classList.remove('hidden');
                setTimeout(() => {
                    targetModule.classList.add('active');
                }, 10);

                // Fetch data conditionally based on module
                if (targetId === 'module-planning') {
                    fetchDashboardStats();
                    fetchEvents();
                } else if (targetId === 'module-tasks') {
                    fetchTasks();
                } else if (targetId === 'module-registration') {
                    fetchParticipants();
                }
            }
        });
    });

    /* --- Theme Toggle --- */
    const savedTheme = localStorage.getItem('eventFrameTheme');
    if (savedTheme === 'light') {
        body.classList.remove('dark-theme');
        body.classList.add('light-theme');
        themeToggle.innerHTML = '<i class="ri-moon-fill"></i>';
    } else {
        body.classList.add('dark-theme');
    }

    themeToggle.addEventListener('click', () => {
        if (body.classList.contains('light-theme')) {
            body.classList.remove('light-theme');
            body.classList.add('dark-theme');
            themeToggle.innerHTML = '<i class="ri-sun-fill"></i>';
            localStorage.setItem('eventFrameTheme', 'dark');
        } else {
            body.classList.remove('dark-theme');
            body.classList.add('light-theme');
            themeToggle.innerHTML = '<i class="ri-moon-fill"></i>';
            localStorage.setItem('eventFrameTheme', 'light');
        }
    });

    /* --- Data Fetching Logic --- */
    
    async function fetchDashboardStats() {
        try {
            const res = await fetch(`${API_BASE_URL}/stats`);
            if (res.ok) {
                const stats = await res.json();
                
                // Update DOM elements (Assuming order matches index.html)
                const statCards = document.querySelectorAll('#module-planning .stat-card h2');
                if(statCards.length >= 3) {
                    statCards[0].textContent = stats.totalEvents;
                    statCards[1].textContent = stats.activeParticipants;
                    statCards[2].textContent = stats.tasksCompletedPercentage + '%';
                }
            }
        } catch (error) {
            console.error('Failed to fetch stats', error);
        }
    }

    async function fetchEvents() {
        try {
            const res = await fetch(`${API_BASE_URL}/events`);
            if (res.ok) {
                const events = await res.json();
                const eventsListContainer = document.querySelector('.events-list');
                eventsListContainer.innerHTML = '';
                
                events.forEach(ev => {
                    // Extract day and month if possible
                    let dayParts = ev.eventDate ? ev.eventDate.split(' ') : ['--', '---'];
                    let day = dayParts[0] || '--';
                    let month = dayParts[1] || '---';

                    const card = document.createElement('div');
                    card.className = 'event-card';
                    card.innerHTML = `
                        <div class="event-date">
                            <span class="day">${day}</span>
                            <span class="month">${month}</span>
                        </div>
                        <div class="event-info">
                            <h4>${ev.title}</h4>
                            <p class="organizer">${ev.organizer}</p>
                            <p><i class="ri-map-pin-line"></i> ${ev.location} | <i class="ri-time-line"></i> ${ev.time}</p>
                        </div>
                        <div class="event-status status-${ev.status.toLowerCase() === 'active' ? 'active' : 'pending'}">${ev.status}</div>
                        <button class="btn-outline">Manage</button>
                    `;
                    eventsListContainer.appendChild(card);
                });
            }
        } catch (error) {
            console.error('Failed to fetch events', error);
        }
    }

    async function fetchTasks() {
        try {
            const res = await fetch(`${API_BASE_URL}/tasks`);
            if (res.ok) {
                const tasks = await res.json();
                
                // Clear existing lists
                const cols = document.querySelectorAll('.kanban-col');
                cols.forEach(col => {
                    const header = col.querySelector('h3');
                    col.innerHTML = '';
                    col.appendChild(header);
                });

                tasks.forEach(task => {
                    let colIndex = 0; // To Do
                    if (task.status === 'In Progress') colIndex = 1;
                    if (task.status === 'Done') colIndex = 2;

                    const priorityClass = task.priority === 'High' ? 'badge-high' : (task.priority === 'Medium' ? 'badge-med' : 'badge-low');
                    
                    const card = document.createElement('div');
                    card.className = 'kanban-card ' + (task.status === 'Done' ? 'opacity-muted' : '');
                    card.innerHTML = `
                        <div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 8px;">
                            <span class="badge ${priorityClass}">${task.priority}</span>
                            <input type="checkbox" class="task-checkbox" data-id="${task.id}" ${task.status === 'Done' ? 'checked disabled' : ''} style="cursor: pointer; width: 16px; height: 16px;">
                        </div>
                        <h4>${task.title}</h4>
                        <p>${task.eventName}</p>
                        <div class="card-footer" style="flex-direction: column; align-items: flex-start; gap: 8px;">
                            <div style="display: flex; align-items: center; gap: 8px;">
                                <img src="https://ui-avatars.com/api/?name=${encodeURIComponent(task.assigneeName.split(' ')[0])}&background=random" alt="User">
                                <span style="font-size: 0.8rem; color: var(--text-muted); font-weight: 500;">${task.assigneeName}</span>
                            </div>
                            <span class="due-date"><i class="ri-calendar-line"></i> ${task.dueDate}</span>
                        </div>
                    `;
                    cols[colIndex].appendChild(card);
                });
                
                // Update counts
                cols.forEach(col => {
                    const countSpan = col.querySelector('.count');
                    const cardsCount = col.querySelectorAll('.kanban-card').length;
                    if(countSpan) countSpan.textContent = cardsCount;
                });

                // Bind Checkbox events
                document.querySelectorAll('.task-checkbox').forEach(chk => {
                    chk.addEventListener('change', async (e) => {
                        const taskId = e.target.getAttribute('data-id');
                        if (e.target.checked) {
                            try {
                                const response = await fetch(`${API_BASE_URL}/tasks/${taskId}/status`, {
                                    method: 'PUT',
                                    headers: { 'Content-Type': 'text/plain' },
                                    body: "Done"
                                });
                                if (response.ok) {
                                    fetchTasks(); // refresh board
                                    fetchDashboardStats(); // refresh dashboard stats
                                }
                            } catch (error) {
                                console.error('Error updating task status', error);
                            }
                        }
                    });
                });
            }
        } catch(error) {
            console.error('Failed to fetch tasks', error);
        }
    }

    async function fetchParticipants() {
        try {
            const res = await fetch(`${API_BASE_URL}/participants`);
            if (res.ok) {
                const participants = await res.json();
                const tbody = document.querySelector('#module-registration tbody');
                tbody.innerHTML = '';
                
                participants.forEach(p => {
                    const statusClass = p.status.toLowerCase() === 'confirmed' ? 'status-confirmed' : 'status-pending';
                    const tr = document.createElement('tr');
                    tr.innerHTML = `
                        <td>${p.name}</td>
                        <td>${p.email}</td>
                        <td>${p.eventRegistered}</td>
                        <td>${p.registrationDate}</td>
                        <td><span class="status-badge ${statusClass}">${p.status}</span></td>
                        <td><button class="btn-icon"><i class="ri-more-2-fill"></i></button></td>
                    `;
                    tbody.appendChild(tr);
                });
            }
        } catch(error) {
            console.error('Failed to fetch participants', error);
        }
    }

});

-- Sample data for development/testing

INSERT INTO users (username, password, email) VALUES
('admin', 'admin123', 'admin@example.com'),
('janos', 'janos123', 'janos@example.com'),
('anna', 'anna123', 'anna@example.com');

INSERT INTO tickets (title, description, status, priority, type, reporter_id, assignee_id) VALUES
('Login page not loading on Firefox', 'The login page shows a blank white screen when opened in Firefox 120+. Works fine in Chrome.', 'OPEN', 'HIGH', 'BUG', 1, 2),
('Add export to CSV feature', 'Users want to be able to export the ticket list as a CSV file for reporting.', 'OPEN', 'MEDIUM', 'FEATURE', 1, NULL),
('Fix email validation on registration', 'The registration form accepts invalid email formats like "test@" without a domain.', 'IN_PROGRESS', 'MEDIUM', 'BUG', 2, 2),
('Update dashboard layout', 'Reorganize the dashboard to show priority breakdown chart.', 'RESOLVED', 'LOW', 'TASK', 1, 3),
('Application crashes on empty description', 'When creating a ticket with no description, the app throws a 500 error.', 'OPEN', 'CRITICAL', 'BUG', 3, 1);

-- Example queries for working with the data:

-- Count tickets by status
SELECT status, COUNT(*) as count FROM tickets GROUP BY status;

-- Find high priority open bugs
SELECT t.title, t.priority, u.username as assignee
FROM tickets t
LEFT JOIN users u ON t.assignee_id = u.id
WHERE t.status = 'OPEN' AND t.priority IN ('HIGH', 'CRITICAL') AND t.type = 'BUG';

-- Tickets per user
SELECT u.username, COUNT(t.id) as assigned_tickets
FROM users u
LEFT JOIN tickets t ON u.id = t.assignee_id
GROUP BY u.username;

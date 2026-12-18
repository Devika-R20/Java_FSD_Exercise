# Approval Workflow - React frontend

Vite + React 19 + React Router + Axios. Talks to the Spring Boot backend through the Vite proxy,
so the HttpOnly cookie and the XSRF-TOKEN cookie stay first-party (no CORS setup needed).

1.LIVE FRONTEND :https://java-fsd-exercise-one.vercel.app

2.DEPLOYED BACKEND:https://java-fsd-exercise-rdg8.onrender.com/

3.FRONTEND URL :https://github.com/Devika-R20/Java_FSD_Exercise/tree/main/Approvel-Workflow-FrontEnd

4.BACKEND URL:https://github.com/Devika-R20/Java_FSD_Exercise/tree/main/approval-workflow-httponly-cookie-csrf




## Demo accounts

If you imported sample-data/users.json into MongoDB, every demo account has the password Password@123
(admin@approvalflow.test, ravi.reviewer@approvalflow.test, asha@approvalflow.test, ...).
Otherwise register a new user on the Register page (it always creates a USER).
Change a user's role to REVIEWER or ADMIN in Atlas (collection users, field role) to test those screens.

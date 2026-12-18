# Approval Workflow - React frontend

Vite + React 19 + React Router + Axios. Talks to the Spring Boot backend through the Vite proxy,
so the HttpOnly cookie and the XSRF-TOKEN cookie stay first-party (no CORS setup needed).

1.LIVE FRONTEND :https://java-fsd-exercise-one.vercel.app

2.DEPLOYED BACKEND:https://java-fsd-exercise-rdg8.onrender.com/

## Run

1. Open https://java-fsd-exercise-rdg8.onrender.com/api/auth/csrf once in a browser tab (the free Render plan sleeps when idle).
2. In this folder:

   npm install
   npm run dev

3. Open http://localhost:5173 in Chrome, Edge or Firefox.

## Backend URL

Set in `.env`:  API_TARGET=https://java-fsd-exercise-rdg8.onrender.com
To use a backend on your own computer instead:  API_TARGET=http://localhost:8080 npm run dev

## Demo accounts

If you imported sample-data/users.json into MongoDB, every demo account has the password Password@123
(admin@approvalflow.test, ravi.reviewer@approvalflow.test, asha@approvalflow.test, ...).
Otherwise register a new user on the Register page (it always creates a USER).
Change a user's role to REVIEWER or ADMIN in Atlas (collection users, field role) to test those screens.

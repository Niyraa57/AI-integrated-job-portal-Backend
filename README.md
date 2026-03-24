AI-integrated-job-portal-Backend
This repository contains the backend implementation of an AI-integrated job portal designed to streamline the recruitment process for both job seekers and recruiters.
The system leverages artificial intelligence to enhance job matching, and provide intelligent recommendations.

Features
JWT - Authentication
Job posting & management
Job matching
OpenAI-based job recommendations
RESTful APIs

Tech Stack
Backend: SpringBoot
Database: MYSql
AI: OpenAI API
Auth: JWT

Project Structure
         Controller
         Dto
         Entity
         Repo
         Security
         Service

API Endpoints

POST /auth/register
POST /auth/login
GET /jobs
POST /jobs
GET /applications
POST /applications
GET /recommendations
GET /ai-recommendations

Testing
Postman
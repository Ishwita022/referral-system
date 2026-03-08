# Referral System API

This is a simple backend project built using Spring Boot that allows users to refer candidates to companies.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Features

- Add candidate referral
- Prevent duplicate referral to the same company
- Get all referrals
- Get referral by ID

## API Endpoints

### Add Referral

POST /referrals/add

Request Body

{
  "candidateEmail": "shiv@gmail.com",
  "companyId": 1,
  "userId": 100
}

<img width="1920" height="1080" alt="Screenshot 2026-03-08 192812" src="https://github.com/user-attachments/assets/bf890874-fc1b-4e80-893d-7748721c71b3" />


### Get All Referrals

GET /referrals/all

<img width="1920" height="1080" alt="Screenshot 2026-03-08 192945" src="https://github.com/user-attachments/assets/3cb5b9ef-7a4b-49fc-a246-fd5220774672" />

### Get Referral By ID

GET /referrals/{id}

<img width="1920" height="1080" alt="Screenshot 2026-03-08 193001" src="https://github.com/user-attachments/assets/a9a88005-0c75-4d4f-976d-8163e60f10f9" />


## Database

MySQL database is used for storing referral data.

Database Name:

referraldb

<img width="1920" height="1080" alt="Screenshot 2026-03-08 192758" src="https://github.com/user-attachments/assets/d4c4cbc6-11fb-478b-bf78-5579a594a838" />


## Author

Ishwita Nagrikar

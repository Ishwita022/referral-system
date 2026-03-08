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

### Get All Referrals

GET /referrals/all

### Get Referral By ID

GET /referrals/{id}

## Database

MySQL database is used for storing referral data.

Database Name:

referraldb



## Author

Ishwita Nagrikar
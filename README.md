# Fraud Rule Engine Service

A production-grade fraud detection backend built with Java 21 and Spring Boot 4. The service processes financial transactions, evaluates them against a configurable set of fraud rules, persists flagged results to PostgreSQL, and exposes a RESTful API for querying fraud data.

## Table of Contents
* [Architecture Overview](#architecture-overview)
* [Tech Stack](#tech-stack)
* [Fraud Rules](#fraud-rules)
* [Prerequisites](#prerequisites)
* [Running with Docker (Recommended)](#running-with-docker-recommended)
* [Running Locally](#running-locally)
* [API Reference](#api-reference)
* [Sample Requests](#sample-requests)
* [Database Schema](#database-schema)
* [Project Structure](#project-structure)

---

## Architecture Overview

```text
POST /api/transactions
        │
        ▼
TransactionController
        │
        ▼
TransactionService ──► saves Transaction to PostgreSQL
        │
        ▼ (async event)
FraudEventListener
        │
        ▼
FraudRuleEngine ──► chains all FraudRule implementations (Strategy Pattern)
        │
        ▼
FraudFlagRepository ──► persists FraudFlag records to PostgreSQL
        │
        ▼
GET /api/fraud/flags  ──► FraudController ──► FraudService

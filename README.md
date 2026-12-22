# Wallet API

![API Tests](https://github.com/alejandrojara-dev/wallet-api/actions/workflows/tests.yml/badge.svg)

A REST API for a simple digital wallet, built with Java 21 and Spring Boot.
I'm building it step by step to practice backend development and test automation,
so the project grows along with what I learn.

Right now you can create accounts, list them and look one up by its ID.
Every request is validated, and errors come back in a clean, consistent format.

## Testing

The API is covered by automated tests written with JUnit 5 and Rest Assured.
They run on every push through GitHub Actions.

## What's next

- Store data in PostgreSQL instead of memory
- Add deposits and transfers between accounts
- Test against a real database with Testcontainers
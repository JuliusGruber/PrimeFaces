# PrimeFaces Student List

A Jakarta EE web application using PrimeFaces UI components.

> **Note:** This is a toy project to explore deployment in GitHub and Render.

## Features

- Student data table with pagination, sorting, and filtering
- PrimeFaces 14.0.0 with Saga theme
- Containerized with Docker for easy deployment

## Running Locally

```bash
docker build -t primefaces:latest .
docker run -p 8080:8080 primefaces:latest
```

Then visit http://localhost:8080

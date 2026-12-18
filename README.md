# Dynamic Form Builder

## About the Project

This project is a backend application used to create and
manage dynamic forms with Spring Boot and PostgreSQL.

The main idea of this project is to allow users to create
forms with separate sections and questions without changing
the application code every time.

The application also saves previous form submissions with
their original form structure. Changes made to a form do
not affect older submissions.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Hibernate
- Maven

## Features

- Create, update and delete forms.
- Add sections and questions to a form.
- Support TEXT, NUMBER, DROPDOWN, RADIO, CHECKBOX and DATE fields.
- Configure bilingual options for dropdown, radio and checkbox fields.
- Check required fields and user inputs.
- Do not allow duplicate access keys.
- Save form entries to the database.
- Maintain form versions and previous snapshots.
- Respond to errors with suitable HTTP status codes.
- Support soft deletion.

## Project Structure

The project is designed using a layered approach.

- controller: Handles API requests.
- service: Contains the main business logic.
- repository: Handles database operations.
- entity: Contains database entity classes.
- dto: Contains data transfer objects.
- exception: Handles application exceptions.

## How to Run

1. Install Java 21 and PostgreSQL.
2. Create a database using the following SQL command:

       CREATE DATABASE dynamic_form_db;

3. Configure the database username if necessary.
4. Set the DB_PASSWORD environment variable.
5. Import the project into IntelliJ IDEA.

Build the project using:

    .\mvnw.cmd clean package

To run the generated JAR file:

    java -jar target/dynamic-form-builder-0.0.1-SNAPSHOT.jar

The application will be available at:

    http://localhost:8080

## Database Configuration

- Database: dynamic_form_db
- Port: 5432
- Default username: postgres

The database password is stored in an environment variable
instead of storing it directly in the source code.

## Form Versioning

Once a user fills out and submits a form, the answers are
saved along with a snapshot of the current form structure.

When a question is added or changed, the next submission
receives a new version number. Older submissions retain
their original snapshots.

For example, adding an email field to an existing student
registration form does not modify the previously saved
form snapshots.

## Testing

PowerShell REST requests and PostgreSQL queries were used
for testing the application.

Some of the scenarios tested were:

- Creating forms and questions.
- Submitting valid answers.
- Submitting a form without a required field.
- Entering text into a numeric field.
- Selecting an invalid dropdown option.
- Creating duplicate access keys.
- Checking previous and new form versions.
- Running the application using the generated JAR file.

## API Endpoints


### CalculationController

| Method | Endpoint |
| --- | --- |
| POST | /api/calculations/percentage |

### FieldOptionController

| Method | Endpoint |
| --- | --- |
| POST | /api/options/field/{fieldId} |
| GET | /api/options/field/{fieldId} |
| GET | /api/options/{id} |
| PUT | /api/options/{id} |
| DELETE | /api/options/{id} |

### FormController

| Method | Endpoint |
| --- | --- |
| POST | /api/forms |
| GET | /api/forms |
| GET | /api/forms/{id} |
| PUT | /api/forms/{id} |
| DELETE | /api/forms/{id} |

### FormFieldController

| Method | Endpoint |
| --- | --- |
| POST | /api/fields/form/{formId} |
| GET | /api/fields |
| GET | /api/fields/{id} |
| PUT | /api/fields/{id} |
| DELETE | /api/fields/{id} |
| GET | /api/fields/form/{formId} |
| POST | /api/fields/section/{sectionId} |
| GET | /api/fields/section/{sectionId} |

### FormSectionController

| Method | Endpoint |
| --- | --- |
| POST | /api/sections/form/{formId} |
| GET | /api/sections/form/{formId} |
| GET | /api/sections/{id} |
| PUT | /api/sections/{id} |
| DELETE | /api/sections/{id} |

### FormSubmissionController

| Method | Endpoint |
| --- | --- |
| POST | /api/submissions/form/{formId} |
| GET | /api/submissions/form/{formId} |
| GET | /api/submissions/{id} |

## Additional Features

- Create nested forms with sections, questions and options.
- Retrieve the active form with its structure.
- Allow only one active form at a time.
- Support required, optional, editable and non-editable fields.
- Support active and inactive questions.
- Support optional units and suffixes.
- Calculate percentages automatically.
- Validate numeric, date and selected option values.

## Assumptions and Limitations

- The application is backend-only and uses REST APIs.
- PostgreSQL is required for data storage.
- Checkbox selections use comma-separated values.
- Submission answers are mapped using question IDs.
- Automatic calculation currently supports the percentage formula:
  (obtainedMarks / totalMarks) * 100.
- Authentication and role-based authorization are outside
  the current implementation.
- Image and file upload fields are not supported.

## Nested Form API

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | /api/forms/nested | Create a complete nested form |
| GET | /api/forms/active | Retrieve the active form structure |

## Automated Test Result

- Tests run: 1
- Failures: 0
- Errors: 0
- Skipped: 0
- Maven result: BUILD SUCCESS

The application context test passed with PostgreSQL.
This does not represent complete automated API test coverage.

## Author

Shreshth Shaw

B.Tech - Computer Science and Business Systems

Narula Institute of Technology


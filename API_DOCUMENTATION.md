# Dynamic Form Builder - API Documentation

Base URL: http://localhost:8080

Content-Type: application/json

## 1. Create Form

POST /api/forms

```json
{
  "title": "Student Registration",
  "description": "Student details collection form"
}
```

Only one active form is allowed.

## 2. Retrieve Active Form

GET /api/forms/active

Returns the active form with its structure,
questions and configured options.

## 3. Create Section

POST /api/sections/form/1

```json
{
  "title": "Personal Details",
  "displayOrder": 1,
  "active": true
}
```

## 4. Create Question

POST /api/fields/section/1

```json
{
  "label": "Name",
  "accessKey": "studentName",
  "type": "TEXT",
  "required": true,
  "editable": true,
  "active": true,
  "autoCalculate": false
}
```

## 5. Create Dropdown Option

POST /api/options/field/3

```json
{
  "labelEnglish": "Male",
  "labelHindi": "पुरुष",
  "value": "MALE",
  "displayOrder": 1,
  "active": true
}
```

## 6. Submit Answers

POST /api/submissions/form/1

```json
{
  "1": "Demo Student",
  "2": "21",
  "3": "MALE"
}
```

Question IDs and required answers must match
the current active form.

Checkbox answers use comma-separated values.

## 7. Retrieve Submission

GET /api/submissions/1

Returns the saved submission, answers,
form version and historical snapshot.

## 8. Retrieve All Form Submissions

GET /api/submissions/form/1

## 9. Calculate Percentage

POST /api/calculations/percentage

```json
{
  "obtainedMarks": 80,
  "totalMarks": 100
}
```

Expected response:

```json
{
  "percentage": 80.00
}
```

## 10. Update Form

PUT /api/forms/1

```json
{
  "title": "Updated Student Registration",
  "description": "Updated student details"
}
```

## 11. Deactivate Form

DELETE /api/forms/1

The form is deactivated rather than physically deleted.

## Validation

- Required answers must be provided.
- Access keys must be valid and unique within a form.
- Numeric answers must contain valid numbers.
- Date answers use YYYY-MM-DD.
- Selected options must be valid.
- Invalid question IDs are rejected.

## Notes

IDs in these examples are illustrative.
Use actual IDs returned by the application.

Create requests require a suitable database state.
See README.md for the complete endpoint list.

## 12. Create Complete Nested Form

POST /api/forms/nested

```json
{
  "title": "Employee Registration",
  "description": "Employee details collection",
  "sections": [
    {
      "title": "Personal Details",
      "displayOrder": 1,
      "questions": [
        {
          "label": "Employee Name",
          "accessKey": "employeeName",
          "type": "TEXT",
          "required": true,
          "editable": true,
          "active": true
        },
        {
          "label": "Department",
          "accessKey": "department",
          "type": "DROPDOWN",
          "required": true,
          "editable": true,
          "active": true,
          "options": [
            {
              "labelEnglish": "IT",
              "labelHindi": "आईटी",
              "value": "IT",
              "displayOrder": 1,
              "active": true
            }
          ]
        }
      ]
    }
  ]
}
```

Expected status: HTTP 201 Created.

If an active form already exists, the request
is rejected with HTTP 400 Bad Request.

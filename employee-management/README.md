Simple REST API implementing Employee & Department management.
- Uses Spring Boot + Spring Data JPA + H2 in-memory DB.
- All GET endpoints are paginated (default 20 items per page).

## Run
1. Build: mvn clean package
2. Run: mvn spring-boot:run
3. H2 console: http://localhost:8080/h2-console
   - JDBC URL: jdbc:h2:mem:employeedb
   - user: sa password: (empty)

## APIs (selected)
- Departments
  - GET /api/departments?page=0&size=20 (optionally &expand=employee)
  - GET /api/departments/{id}?expand=employee
  - POST /api/departments (body: DepartmentRequest)
  - PUT /api/departments/{id}
  - DELETE /api/departments/{id} (fails if dept has employees)

- Employees
  - GET /api/employees?page=0&size=20 (optionally &lookup=true to fetch only name & id)
  - GET /api/employees/{id}
  - POST /api/employees (body: EmployeeRequest)
  - PUT /api/employees/{id}
  - POST /api/employees/{id}/move?departmentId=<deptId>

## Notes
- The project seeds 3 departments and 25 employees via data.sql.
- Deleting a department that has employees will return a 400 Bad Request.


# Function to test an endpoint
function Test-Endpoint {
    param (
        [string]$Name,
        [string]$Url,
        [hashtable]$Payload
    )

    Write-Host "Testing $Name API..." -ForegroundColor Cyan

    try {
        # Create
        Write-Host "  POST $Url"
        $body = $Payload | ConvertTo-Json
        $response = Invoke-RestMethod -Uri $Url -Method Post -Body $body -ContentType "application/json" -ErrorAction Stop
        Write-Host "  Create Success: $($response | ConvertTo-Json -Depth 1)" -ForegroundColor Green
    }
    catch {
        Write-Host "  Create Failed: $_" -ForegroundColor Red
        return
    }

    try {
        # Read
        Write-Host "  GET $Url"
        $getAll = Invoke-RestMethod -Uri $Url -Method Get -ErrorAction Stop
        Write-Host "  Read Success. Count: $($getAll.Count)" -ForegroundColor Green
        # Write-Host ($getAll | ConvertTo-Json -Depth 1)
    }
    catch {
         Write-Host "  Read Failed: $_" -ForegroundColor Red
    }
    Write-Host "--------------------------------"
}

# 1. Student
Test-Endpoint -Name "Student" -Url "http://localhost:8080/api/students" -Payload @{
    firstName = "Test"
    lastName = "Student"
    email = "test.student@example.com"
    major = "CS"
    gpa = 3.5
}

# 2. Book
Test-Endpoint -Name "Book" -Url "http://localhost:8080/api/books" -Payload @{
    title = "Test Book"
    author = "Test Author"
    isbn = "123-456"
    publicationYear = 2024
}

# 3. Menu
Test-Endpoint -Name "Menu" -Url "http://localhost:8080/api/menu" -Payload @{
    name = "Test Burger"
    description = "Tasty"
    price = 15.0
    category = "Main"
    available = $true
}

# 4. Task
Test-Endpoint -Name "Task" -Url "http://localhost:8080/api/tasks" -Payload @{
    title = "Test Task"
    description = "Do it"
    completed = $false
    priority = "HIGH"
    dueDate = "2024-12-31"
}

# 5. User
# Note: User endpoint relies on UserProfile wrapping, check controller structure
# Controller returns ApiResponse<UserProfile> or ApiResponse<List<UserProfile>>
# We need to handle that in the script if we were strictly checking structure, but Invoke-RestMethod returns the object.
# The endpoint is /api/users
Test-Endpoint -Name "User" -Url "http://localhost:8080/api/users" -Payload @{
    username = "testuser"
    email = "test@user.com"
    fullName = "Test User"
    age = 25
    country = "TestLand"
    bio = "Tester"
    active = $true
}

let employeeForm = document.getElementById("employeeForm")

employeeForm.addEventListener("submit", async function (event){
    event.preventDefault();

    let name = document.getElementById("name").value
    let email = document.getElementById("email").value
    let department = document.getElementById("department").value
    let salary = document.getElementById("salary").value

    let  employee = {
        name:name,
        salary:salary,
        department:department,
        salary:salary
    };

    let response = await fetch("http://localhost:8080/api/employees", {
        method = "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    });


    console.log(name);
    console.log(email);
    console.log(department);
    console.log(email);
    console.log(salary);


})



function showcourses(){
    fetch("http://localhost:8080/courses")
    .then((response) => response.json())
    .then((courses) => {
        const datatable = document.getElementById("courseTable")

        courses.forEach(course => {
            var row = `<tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.trainer}</td>
            <td>${course.durationInWeeks}</td>
            </tr>`

            datatable.innerHTML+= row
        });
    });
}

function showEnrolledStudents(){
    fetch("http://localhost:8080/courses/enrolled")
    .then((response) => response.json())
    .then((students) => {
        const datatable = document.getElementById("enrolledTable")

        students.forEach(student => {
            var row = `<tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.emailId}</td>
            <td>${student.courseName}</td>
            </tr>`

            datatable.innerHTML+= row
        });
    });
}
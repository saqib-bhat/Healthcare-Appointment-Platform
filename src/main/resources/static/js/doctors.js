loadDoctors();

function loadDoctors() {

    fetch('/api/doctors')
        .then(response => response.json())
        .then(data => {

            let rows = '';

            data.forEach(doctor => {

                rows += `
                    <tr>
                        <td>${doctor.doctorId}</td>
                        <td>${doctor.user.fullName}</td>
                        <td>${doctor.user.email}</td>
                        <td>${doctor.specialization}</td>
                        <td>${doctor.phoneNumber}</td>
                    </tr>
                `;
            });

            document
                .getElementById('doctorTable')
                .innerHTML = rows;
        });
}

function addDoctor() {

    const doctor = {

        fullName:
            document.getElementById(
                'fullName').value,

        email:
            document.getElementById(
                'email').value,

        specialization:
            document.getElementById(
                'specialization').value,

        phoneNumber:
            document.getElementById(
                'phoneNumber').value
    };

    fetch('/api/doctors', {

        method: 'POST',

        headers: {
            'Content-Type':
                'application/json'
        },

        body: JSON.stringify(doctor)

    })
        .then(response => response.json())
        .then(() => {

            alert(
                'Doctor Added Successfully');

            loadDoctors();
        });
}
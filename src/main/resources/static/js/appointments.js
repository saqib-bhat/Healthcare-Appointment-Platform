loadDoctors();
loadPatients();
loadAppointments();

function loadDoctors() {

    fetch('/api/doctors')
        .then(response => response.json())
        .then(data => {

            let options =
                '<option value="">Select Doctor</option>';

            data.forEach(doctor => {

                options += `
                    <option value="${doctor.doctorId}">
                        ${doctor.user.fullName}
                    </option>
                `;
            });

            document
                .getElementById('doctorSelect')
                .innerHTML = options;
        });
}

function loadPatients() {

    fetch('/api/patients')
        .then(response => response.json())
        .then(data => {

            let options =
                '<option value="">Select Patient</option>';

            data.forEach(patient => {

                options += `
                    <option value="${patient.patientId}">
                        ${patient.user.fullName}
                    </option>
                `;
            });

            document
                .getElementById('patientSelect')
                .innerHTML = options;
        });
}

function loadAppointments() {

    fetch('/api/appointments')
        .then(response => response.json())
        .then(data => {

            let rows = '';

            data.forEach(appointment => {

                rows += `
                    <tr>
                        <td>${appointment.appointmentId}</td>
                        <td>${appointment.doctor.user.fullName}</td>
                        <td>${appointment.patient.user.fullName}</td>
                        <td>${appointment.appointmentDateTime}</td>
                        <td>${appointment.status}</td>
                    </tr>
                `;
            });

            document
                .getElementById('appointmentTable')
                .innerHTML = rows;
        });
}

function bookAppointment() {

    const appointment = {

        doctorId:
            parseInt(
                document.getElementById(
                    'doctorSelect').value),

        patientId:
            parseInt(
                document.getElementById(
                    'patientSelect').value),

        appointmentDateTime:
            document.getElementById(
                'appointmentDateTime').value
    };

    fetch('/api/appointments', {

        method: 'POST',

        headers: {
            'Content-Type':
                'application/json'
        },

        body: JSON.stringify(
            appointment)

    })
        .then(response => response.json())
        .then(() => {

            alert(
                'Appointment Booked Successfully');

            loadAppointments();
        });
}
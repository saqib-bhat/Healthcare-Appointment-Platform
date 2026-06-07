loadPatients();

function loadPatients() {

    fetch('/api/patients')
        .then(response => response.json())
        .then(data => {

            let rows = '';

            data.forEach(patient => {

                rows += `
                    <tr>
                        <td>${patient.patientId}</td>
                        <td>${patient.user.fullName}</td>
                        <td>${patient.user.email}</td>
                        <td>${patient.age}</td>
                        <td>${patient.gender}</td>
                        <td>${patient.phoneNumber}</td>
                    </tr>
                `;
            });

            document
                .getElementById('patientTable')
                .innerHTML = rows;
        });
}

function addPatient() {

    const patient = {

        fullName:
            document.getElementById(
                'fullName').value,

        email:
            document.getElementById(
                'email').value,

        age:
            parseInt(
                document.getElementById(
                    'age').value),

        gender:
            document.getElementById(
                'gender').value,

        phoneNumber:
            document.getElementById(
                'phoneNumber').value
    };

    fetch('/api/patients', {

        method: 'POST',

        headers: {
            'Content-Type':
                'application/json'
        },

        body: JSON.stringify(patient)

    })
        .then(response => response.json())
        .then(() => {

            alert(
                'Patient Added Successfully');

            loadPatients();
        });
}
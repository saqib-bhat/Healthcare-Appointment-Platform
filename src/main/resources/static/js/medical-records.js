loadPatients();
loadRecords();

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

function loadRecords() {

    fetch('/api/medical-records')
        .then(response => response.json())
        .then(data => {

            let rows = '';

            data.forEach(record => {

                rows += `
                    <tr>
                        <td>${record.recordId}</td>
                        <td>${record.patient.user.fullName}</td>
                        <td>${record.diagnosis}</td>
                        <td>${record.prescription}</td>
                        <td>${record.recordDate}</td>
                    </tr>
                `;
            });

            document
                .getElementById('recordTable')
                .innerHTML = rows;
        });
}

function addMedicalRecord() {

    const record = {

        patientId:
            parseInt(
                document.getElementById(
                    'patientSelect').value),

        diagnosis:
            document.getElementById(
                'diagnosis').value,

        prescription:
            document.getElementById(
                'prescription').value
    };

    fetch('/api/medical-records', {

        method: 'POST',

        headers: {
            'Content-Type':
                'application/json'
        },

        body: JSON.stringify(record)

    })
        .then(response => response.json())
        .then(() => {

            alert(
                'Medical Record Saved');

            loadRecords();
        });
}
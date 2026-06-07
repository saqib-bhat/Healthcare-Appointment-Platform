function login() {

    const loginRequest = {

        email:
            document.getElementById(
                'email').value,

        password:
            document.getElementById(
                'password').value
    };

    fetch('/api/auth/login', {

        method:'POST',

        headers:{
            'Content-Type':'application/json'
        },

        body:JSON.stringify(
            loginRequest)
    })

    .then(response=>response.json())

    .then(data=>{

        alert(data.message);

       localStorage.setItem(
           'token',
           data.token);

       localStorage.setItem(
           'userEmail',
           data.email);

       localStorage.setItem(
           'userRole',
           data.role);

        window.location.href =
            '/index.html';
    });
}
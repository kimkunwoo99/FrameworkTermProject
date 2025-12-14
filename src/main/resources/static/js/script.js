function checkPasswordMatch() {
    const password = document.querySelector('input[name="password"]');
    const passwordCheck = document.querySelector('input[name="passwordCheck"]');
    const message = document.getElementById('password-message');

    if (!password || !passwordCheck || !message) return;

    if (password.value === "" || passwordCheck.value === "") {
        message.innerText = "";
        message.className = "password-message";
        return;
    }

    if (password.value !== passwordCheck.value) {
        message.innerText = "비밀번호가 일치하지 않습니다.";
        message.className = "password-message error";
    } else {
        message.innerText = "비밀번호가 일치합니다.";
        message.className = "password-message success";
    }
}

function validateSignupForm() {
    const password = document.querySelector('input[name="password"]').value;
    const passwordCheck = document.querySelector('input[name="passwordCheck"]').value;

    if (password !== passwordCheck) {
        alert("비밀번호가 일치하지 않습니다.");
        return false;
    }
    return true;
}


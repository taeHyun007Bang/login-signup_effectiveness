const userIDSectorInLoginPage = document.getElementById('user_id');
const loginIderrorMessage = document.getElementById('loginIderrorMessage');


const userPasswordSectorInLoginPage = document.getElementById('user_pw');
const loginPassworderrorMessage = document.getElementById('loginPassworderrorMessage');

const loginSB = document.getElementById("login_submit_button");

//입력할 칸이 빈칸일 경우 처리 함수
function dataVaild(inputElement, errorElement, message){
    const value = inputElement.value.trim();

    if(value ===''){
        errorElement.textContent = message;
        errorElement.style.color = "red";
        return false;
    }
    else {
        errorElement.textContent = "";
        return true;
    }
}

userIDSectorInLoginPage.addEventListener('blur', () =>{
    dataVaild(userIDSectorInLoginPage,loginIderrorMessage,"아이디를 입력해 주세요.");
})

userPasswordSectorInLoginPage.addEventListener('blur', () =>{
    dataVaild(userPasswordSectorInLoginPage,loginPassworderrorMessage,"비밀번호를 입력해 주세요.");
})

loginSB.addEventListener("submit", (e) =>{
    const iDvaild = dataVaild(userIDSectorInLoginPage,loginIderrorMessage,"아이디를 입력해 주세요.");
    const passwordvaild = dataVaild(userPasswordSectorInLoginPage,loginPassworderrorMessage,"비밀번호를 입력해 주세요.");

    if(!iDvaild || !passwordvaild){
        e.preventDefault(); // 아이디 비밀번호 둘중 하나라도 빈칸이라면 전송을 하지 않게한다.
    }
});


//밑에 코드가 너무 비효율적이라 위에서 함수로 구현

// userIDSectorInLoginPage.addEventListener('blur', async ()=>{
//     const loginUserId = userIDSectorInLoginPage.value; //로그인html에서 아이디를 입력하는 칸의 값을 변수 loginUserId에 저장시킨다는뜻
//     if(loginUserId.trim() === ''){
//         loginIderrorMessage.textContent = "아이디를 입력해 주세요.";
//         loginIderrorMessage.style.color = "red";
//     }
//     else {
//         loginIderrorMessage.textContent = "";
//     }
//
//
// })
//
// userPasswordSectorInLoginPage.addEventListener('blur', async ()=>{
//     const loginPassword = userPasswordSectorInLoginPage.value;
//     if(loginPassword.trim() ===''){
//         loginPassworderrorMessage.textContent = "비밀번호를 입력해 주세요.";
//         loginPassworderrorMessage.style.color = "red";
//     }
//     else {
//         loginPassworderrorMessage.textContent = "";
//     }
// })


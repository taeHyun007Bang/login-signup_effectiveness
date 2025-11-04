const userIdSector = document.getElementById('userLoginId');
const idmessageDivSector = document.getElementById('idMessage');

const userPasswordSector = document.getElementById('userLoginPassword');
const passwordMessageDivSector = document.getElementById('passwordMessage');

const userEmailSector = document.getElementById('userEmail');
const emailMessageDivSector = document.getElementById('emailMessage');

const userNicknameSector = document.getElementById('userNickname');
const nicknameMessageDivSector = document.getElementById('nicknameMessage');

const signupSB=document.getElementById("signup_submit_Button");

//입력이 없는지 확인하는 함수
function dataVaild(inputSector, messageSector, message){
    const value = inputSector.value.trim();

    if(value ===''){
        messageSector.textContent = message;
        messageSector.style.color = "red";
        return false;
    }
    else {
        messageSector.textContent = "";
        return true;
    }

}
//유효성을 검사하는 함수
async function checkEffectiveness(apiUrl, inputSector, messageSector, failMessage,successMessage,value) {
    const sectorValue = inputSector.value;

    if (apiUrl === '/api/checkLoginEmail'){//이메일일 경우에만 이메일 형태 검사
        const emailregulation = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;//이메일의 형식이 맞는지를 검사하기 위해서 판단하는 부분이다
        if(!emailregulation.test(sectorValue.trim())){
            messageSector.textContent = "올바른 이메일 형태가 아닙니다.";
            messageSector.style.color = "red";
            return;
        }
    }

    try {
        const response = await fetch(apiUrl, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({[value]: sectorValue}),
        });
        const result = await response.json();

        if (result.isDuplicate) {//UserSignupCheckRequestController의 isDuplicate
            messageSector.textContent = failMessage;
            messageSector.style.color = "red";
        }
        else {
            messageSector.textContent = successMessage;
            messageSector.style.color = "green";
        }
    } catch (error) {
        console.error('Error:', error);
    }

}


//아이디에 대한 함수 호출
userIdSector.addEventListener('blur', () => {
    let answer = dataVaild(userIdSector, idmessageDivSector, "아이디는 필수 입력입니다.");
    if (answer === true){
        checkEffectiveness('/api/checkLoginId',userIdSector,idmessageDivSector,"사용중인 아이디입니다 다른아이디를 입력해주세요.","사용 가능한 아이디 입니다!","signupUserId");
    }
})

//비밀번호에 대한 함수 호출
userPasswordSector.addEventListener('blur', () => {
    dataVaild(userPasswordSector,passwordMessageDivSector,"비밀번호는 필수 입력입니다." );
})

//이메일에 대한 함수 호출
userEmailSector.addEventListener('blur', () => {
    let answer = dataVaild(userEmailSector,emailMessageDivSector,"이메일은 필수 입력입니다." );
    if (answer === true) {
        checkEffectiveness('/api/checkLoginEmail', userEmailSector, emailMessageDivSector, "사용중인 이메일 입니다 다른아이디를 입력해주세요.", "사용 가능한 이메일 입니다!","signupUserEmail");
    }
})

//닉네임에 대한 함수 호출
userNicknameSector.addEventListener('blur', () => {
    let answer = dataVaild(userNicknameSector,nicknameMessageDivSector,"닉네임은 필수 입력입니다." );
    if (answer === true) {
        checkEffectiveness('/api/checkLoginNickname', userNicknameSector, nicknameMessageDivSector, "사용중인 닉네임 입니다 다른아이디를 입력해주세요.", "사용 가능한 닉네임 입니다!","signupUserNickname");
    }
})

signupSB.addEventListener('submit',(e) =>{
    const idCheck = dataVaild(userIdSector, idmessageDivSector, "아이디는 필수 입력입니다.");
    const pwCheck = dataVaild(userPasswordSector, passwordMessageDivSector, "비밀번호는 필수 입력입니다.");
    const emailCheck = dataVaild(userEmailSector, emailMessageDivSector, "이메일은 필수 입력입니다.");
    const nicknameCheck = dataVaild(userNicknameSector, nicknameMessageDivSector, "닉네임은 필수 입력입니다.");

    // 하나라도 false면 제출 막기
    if (!idCheck || !pwCheck || !emailCheck || !nicknameCheck) {
        e.preventDefault(); // 폼 전송 막기
    }
})


// userIdSector.addEventListener('blur', async () =>{//클릭이 되고 다른 곳을 클릭하는걸 감지
//     const signupUserId = userIdSector.value;
//
//     if(signupUserId.trim() === ''){//아이디칸에 아무것도 작성하지 않았을 경우
//         idmessageDivSector.textContent = "아이디는 필수 입력입니다.";
//         idmessageDivSector.style.color = "red";
//         return;
//     }
//
//     try{//아이디를 입력했을때 중복을 확인한다.
//         const responseId = await fetch('/api/checkLoginId', {
//             method: 'POST',
//             headers:{
//                 'Content-Type':'application/json',
//             },
//             body: JSON.stringify({signupUserId: signupUserId}),
//         });
//         const responseresultId = await responseId.json();
//         if(responseresultId.isDuplicate){//읽어온 값이 중복일 경우에
//             idmessageDivSector.textContent = "사용중인 아이디입니다 다른아이디를 입력해주세요.";
//             idmessageDivSector.style.color = "red";
//         }
//         else {
//             idmessageDivSector.textContent = "사용 가능한 아이디 입니다!";
//             idmessageDivSector.style.color = "green";
//         }
//     }catch (error){
//         console.error('Error:', error);
//     }
// })
//
//
// //비밀번호칸 미입력 방지 부분
// userPasswordSector.addEventListener('blur', async () =>{
//     const signupUserPassword = userPasswordSector.value;
//
//     if(signupUserPassword.trim() === ''){//아이디칸에 아무것도 작성하지 않았을 경우
//         passwordMessageDivSector.textContent = "비밀번호는 필수 입력입니다.";
//         passwordMessageDivSector.style.color = "red";
//     }
//     else {
//         passwordMessageDivSector.textContent = "";
//     }
// })
//
//
//
//
//
// //이메일 미입력 방지와 중복 검사
// userEmailSector.addEventListener('blur', async () =>{//클릭이 되고 다른 곳을 클릭하는걸 감지
//     const signupUserEmail = userEmailSector.value;
//     if(signupUserEmail.trim() === ''){//아이디칸에 아무것도 작성하지 않았을 경우
//         emailMessageDivSector.textContent = "이메일은 필수 입력입니다.";
//         emailMessageDivSector.style.color = "red";
//         return;
//     }
//     const emailregulation = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;//이메일의 형식이 맞는지를 검사하기 위해서 판단하는 부분이다
//     if(!emailregulation.test(signupUserEmail.trim())){
//         emailMessageDivSector.textContent = "올바른 이메일 형태가 아닙니다.";
//         emailMessageDivSector.style.color = "red";
//         return;
//     }
//
//
//     try{//이메일을 입력했을때 중복을 확인한다.
//         const responseEmail = await fetch('/api/checkLoginEmail', {
//             method: 'POST',
//             headers:{
//                 'Content-Type':'application/json',
//             },
//             body: JSON.stringify({signupUserEmail: signupUserEmail}),
//         });
//         const responseresultEmail = await responseEmail.json();
//         if(responseresultEmail.isDuplicate){//읽어온 값이 중복일 경우에
//             emailMessageDivSector.textContent = "사용중인 이메일 입니다 다른이메일을 입력해주세요.";
//             emailMessageDivSector.style.color = "red";
//         }
//         else {
//             emailMessageDivSector.textContent = "사용 가능한 이메일 입니다!";
//             emailMessageDivSector.style.color = "green";
//         }
//     }catch (error){
//         console.error('Error:', error);
//     }
// })
//
//
//
//
// //닉네임 미입력 방지와 중복 검사
// userNicknameSector.addEventListener('blur', async () =>{//클릭이 되고 다른 곳을 클릭하는걸 감지
//     const signupUserNickname = userNicknameSector.value;
//
//     if(signupUserNickname.trim() === ''){//아이디칸에 아무것도 작성하지 않았을 경우
//         nicknameMessageDivSector.textContent = "닉네임은 필수 입력입니다.";
//         nicknameMessageDivSector.style.color = "red";
//         return;
//     }
//
//     try{//닉네임을 입력했을때 중복을 확인한다.
//         const responseNickname = await fetch('/api/checkLoginNickname', {
//             method: 'POST',
//             headers:{
//                 'Content-Type':'application/json',
//             },
//             body: JSON.stringify({signupUserNickname: signupUserNickname}),
//         });
//         const responseresultNickname = await responseNickname.json();
//         if(responseresultNickname.isDuplicate){//읽어온 값이 중복일 경우에
//             nicknameMessageDivSector.textContent = "사용중인 닉네임 입니다 다른닉네임을 입력해주세요.";
//             nicknameMessageDivSector.style.color = "red";
//         }
//         else {
//             nicknameMessageDivSector.textContent = "사용 가능한 닉네임 입니다!";
//             nicknameMessageDivSector.style.color = "green";
//         }
//     }catch (error){
//         console.error('Error:', error);
//     }
// })
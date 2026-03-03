import request from "@/api/request.ts";

// 用户登录
export async function userLogin(data:{account:string,pwd:string,code:string,unique: string}){
    return request({
        url:'/user/loginNew',
        method:'post',
        data:data
    })
}

// 获取验证码
export async function getUserLoginCode(){
    return request({
        url:'/code/getCode',
        method:"get"
    })
}
export async function getUserList(data:{currentPage:number,pageSize:number}){
    return request({
        url:'/user/findall',
        method:'post',
        data:data
    })
}
export async function getUserByInfo(data:{
    account?:string,
    name?:string,
    status?:string,
    currentPage?:number,
    pageSize?:number}){
    return request({
        url:'/user/findUserByInfo',
        method:'post',
        data:data
    })

}
export async function resetStatus(id:number)
{
    return request({
        url: '/user/resetStatus',
        method: 'put',
        data: id
    })
}
export async function resetPwd(account:number){
    return request({
        url:'/user/resetPassWordByAccount',
        method:'put',
        data:account
    })
}
export async function deleteUser(id:number){
    return request({
        url:'/user/deleteUserLogic',
        method:'PUT',
        data:id
    })
}
export async function addUsers(data:{
    account:string,
    name:string,
    phone:string,
    idcard:string,
    sex:string}){
    return request({
        url:'user/addUser',
        method:'post',
        data:data
    })
}
export async function updateusersbyid(data:{
    id:number,
    account:string,
    name:string,
    phone:string,
    idcard:string,
    sex:string,
    pwd:string
}){
return request({
    url:'user/updateUserById',
    method:'put',
    data:data
})
}
export  async function getUserAgeData(){
    return request({
        url:'/user/getage',
        method:'get'
    })
}


import request from "@/api/request.ts";

export async function login(data:{account:string,pwd:string,code:string,unique: string}){
    return request({
        url:'/admin/loginNew',
        method:'post',
        data:data
    })
}
export async function getlogincode(){
    return request({
        url:'/code/getCode',
        method:"get"
    })
}

// 获取角色列表（从h_role表获取）
export async function getRoleList(){
    return request({
        url:'/admin/findRole',
        method:'get'
    })
}

// 获取管理员列表
export async function getAdminList(data:{currentPage:number,pageSize:number,account:string,name:string,deptId:number,roleId:number,status:string}){
    return request({
        url:'/admin/findAdminByInfo',
        method:'put',
        data:data
    })
}

// 新增/修改管理员
export async function addOrUpdateAdmin(data:{
    id:number,
    account:string,
    name:string,
    phone:string,
    deptId:number,
    roleId:number,
    status:string,
    pwd:string
}){
    return request({
        url:'/admin/addAdmin',
        method:'put',
        data:data
    })
}

// 删除管理员
export async function deleteAdmin(id:number){
    return request({
        url:'/admin/deleteAdminLogic',
        method:'put',
        data:id
    })
}

// 重置管理员密码
export async function resetAdminPwd(account:string){
    return request({
        url:'/admin/resetpass',
        method:'put',
        data:account
    })
}

// 启用/禁用管理员
export async function updateAdminStatus(id:number){
    return request({
        url:'/admin/resetStatus',
        method:'put',
        data:id
    })
}
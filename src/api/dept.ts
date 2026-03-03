import request from "@/api/request.ts";
// 获取所有科室
export async function findAllDept(){
    return request({
        url:'/dept/findAllDept',
        method:'get'
    })
}

// 根据条件查询科室
export async function getDeptByInfo(data:{
    currentPage:number,
    pageSize:number,
    name:string
}){
    return request({
        url:'/dept/findDeptByInfo',
        method:'post',
        data:data
    })
}

// 新增/修改科室
export async function addOrUpdateDept(data:{
    id:number,
    name:string
}){
    return request({
        url:'/dept/addDept',
        method:'post',
        data:data
    })
}

// 删除科室
export async function deleteDept(id:number){
    return request({
        url:'/dept/deleteDeptLogic',
        method:'put',
        data:id
    })
}

// 检查科室名称是否存在
export async function checkDeptName(data:{
    id:number,
    name:string
}){
    return request({
        url:'/dept/checkDeptName',
        method:'post',
        data:data
    })
}

// 检查科室是否有关联数据
export async function checkDeptRelation(id:number){
    return request({
        url:'/dept/checkRelation',
        method:'get',
        params:{id:id}
    })
}

// 获取科室下的项目列表
export async function getDeptProjects(id:number){
    return request({
        url:'/dept/getProjects',
        method:'get',
        params:{id:id}
    })
}

// 获取所有细项
export async function findAllItem(){
    return request({
        url:'/item/queryAll',
        method:'get'
    })
}
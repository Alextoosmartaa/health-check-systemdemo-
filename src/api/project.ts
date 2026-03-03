import request from "@/api/request.ts";
interface Item {
    id: number;
    name: string;
}
export async function addProject(data:{
    id:number,
    name:string,
    price:number,
    deptId:number,
    itemList:number[],
    status:string
}){
    return request({
        url:'/project/addProject',
        method:'post',
        data:data
    })
}
export async function getProjectByInfo(data: { projectName?:string,
    deptId?:number,
    minprice?:number,
    maxprice?:number,
    currentPage?:number,
    pageSize?:number}){
    return request({
        url:'/project/getProjectByInfo',
        method:'post',
        data:data
    })
}
export async function deleteProject(id:number){
    return request({
        url:'/project/deleteProjectLogic',
        method:'put',
        data:id
    })
}

import request from "@/api/request.ts";

// 根据条件查询细项
export async function getItemByInfo(data: {
    currentPage: number;
    pageSize: number;
    name?: string;
}) {
    return request({
        url: '/item/query',
        method: 'post',
        data: data
    });
}

// 新增/修改细项
export async function addOrUpdateItem(data: {
    id: number;
    name: string;
    unit: string;
    minValue: number;
    maxValue: number;
}) {
    return request({
        url: '/item/addItem',
        method: 'post',
        data: data
    });
}

// 删除细项
export async function deleteItem(id: number) {
    return request({
        url: '/item/deleteItemLogic',
        method: 'put',
        data: id
    });
}

// 检查细项名称是否存在
export async function checkItemName(data: {
    id: number;
    name: string;
}) {
    return request({
        url: '/item/checkItemName',
        method: 'post',
        data: data
    });
}

// 检查细项是否被使用
export async function checkItemRelation(id: number) {
    return request({
        url: '/item/checkRelation',
        method: 'get',
        params: { id: id }
    });
}
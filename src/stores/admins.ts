import {defineStore} from "pinia";
import {ref} from "vue";
import { login } from "@/api/admin";
export const useAdminStore=defineStore('admin',()=>{
    //定义需要存的数据
    let adminInfo=ref()
    let token=ref()
    //是否已经登录
    let isLoggedIn=ref(false)
    //创建对应的cation函数
    async function adminLogin(loginData:{account:string,pwd:string,code:string,unique: string}){
        try{
            //调用登录接口获取信息
            const res:any=await login(loginData)
            //解析返回的res
            if(res.code==200){
                adminInfo.value=res.data
                token.value="token"+res.data.id
                isLoggedIn.value=true
                if(adminInfo.value){
                    localStorage.setItem('admin',JSON.stringify(adminInfo.value))
                }
                if(token.value){
                    localStorage.setItem('token',token.value)
                }}
            return res
        }
        catch (error) {
            console.log('用户登录失败',error)
        }
    }
    // 推出登录
    async function adminLogout(){
        //清除当前登录数据
        adminInfo.value=null
        token.value=null
        isLoggedIn.value=false
        //清除本地化保存
        localStorage.removeItem('admin')
        localStorage.removeItem('token')
    }
    //恢复用户的登录信息
    async function initAdminState(){
        //1.从本地储存中拿到需要的数据
        const adminStored=localStorage.getItem('admin')
        const tokenStored=localStorage.getItem('token')
        //2.非空校验 如果不为空 则进行引用
        if(adminStored&&tokenStored){
            adminInfo.value=JSON.parse(adminStored)//parse 将json字符串转换成字符串
            token.value=tokenStored
            isLoggedIn.value=true
        }
    }

    return {adminLogin,isLoggedIn,adminInfo,token,adminLogout,initAdminState,}
})
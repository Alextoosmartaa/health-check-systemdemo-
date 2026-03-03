import axios from "axios";
const  request =axios.create({
    baseURL:'http://localhost:8080',
    timeout:60000,
    headers:{
        'Content-Type': 'application/json;charset=utf-8'
    }, withCredentials: true
})
//请求拦截器
request.interceptors.request.use(
    config=>{
        //在发送请求前做些什么校验也在这
        return config
    },
    error=>{
        return Promise.reject(error)
    }
)
//响应拦截器
request.interceptors.response.use(
    response=>{
        return response.data
    },
    error=>{
        return Promise.reject(error)
    }
)
export default request
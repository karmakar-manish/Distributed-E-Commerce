import axios from "axios"
import { BACKEND_URL } from "../config"


const axiosInstance = axios.create({
    baseURL: `${BACKEND_URL}`
})

// automatically add JWT token before every request
axiosInstance.interceptors.request.use((config) => {
    const token = localStorage.getItem("token")

    if (token)
        config.headers.Authorization = `Bearer ${token}`
    return config
})

export default axiosInstance;
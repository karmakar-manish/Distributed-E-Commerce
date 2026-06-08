import { useState } from "react"
import { useMutation, useQueryClient } from "@tanstack/react-query"
import { useNavigate } from "react-router-dom"
import axiosInstance from "../api/axios"
import { toast } from "react-toastify"

export default function Login() {
    const navigate = useNavigate()

    const [email, setEmail] = useState("")
    const [password, setPassword] = useState("")
    const [showPassword, setShowPassword] = useState(false)

    // const queryClient = useQueryClient()

    // call the mutation function 
    const { mutate: loginMutation, isPending } = useMutation({
        mutationFn: async (userData: { email: string, password: string }) => {
            const response = await axiosInstance.post(
                "/users/auth/login", userData)
            //set the token in the localstorage
            localStorage.setItem(
                "token",
                response.data.token
            )
        },
        onSuccess: () => {
            // queryClient.invalidateQueries({queryKey: ["authUser"]})
            toast.success("Logged in successfully!")
            navigate("/products")
        },
        onError: (err: any) => {
            // toast.error(err.response.data.message || "Invalid credentials")
            console.log("error while login : ", err)
        }

    })

    async function handleLogin(e: any) {
        e.preventDefault()
        //call the login mutation
        loginMutation({ email, password })
    }

    return <div className= "flex min-h-screen items-center justify-center px-4">
        {/* Login card  */}
        <div className="w-full max-w-md bg-white rounded-3xl shadow-2xl p-8">
            <div className="text-center mb-8">
                <h1 className="text-4xl font-bold text-gray-800">Welcome Back</h1>
                <p className="text-gray-500 mt-2">
                    Login to continue shopping
                </p>
            </div>

            <div className="flex flex-col gap-5">
                <input
                    type="email"
                    placeholder="Enter your email"
                    className="border border-gray-300 rounded-lg p-3 outline-none focus:ring-2 focus:ring-black transition"
                    onChange={(e) => setEmail(e.target.value)}
                />
                <input
                    type="password"
                    placeholder="Enter your password"
                    className="border border-gray-300 rounded-lg p-3 outline-none focus:ring-2 focus:ring-black transition"
                    onChange={(e) => setPassword(e.target.value)}
                />

                <button
                    onClick={handleLogin}
                    className="bg-black hover:bg-gray-800 transition text-white px-4 py-2 rounded-lg font-semibold text-lg shadow-md cursor-pointer"
                >
                    Login
                </button>
            </div>

            <div className="mt-6 text-center text-sm text-gray-500">
                Don't have an account?
                <span className="text-black font-semibold cursor-pointer ml-1">Sign Up</span>
            </div>
        </div>
    </div>
}
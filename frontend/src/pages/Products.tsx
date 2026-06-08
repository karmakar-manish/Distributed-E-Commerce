import { useEffect, useState } from "react"
import type { Product } from "../types/Product"
import axiosInstance from "../api/axios"
import { ShoppingCart } from "lucide-react"

export default function Products() {
    const [products, setProducts] = useState<Product[]>([])
    const [loading, setLoading] = useState(true)

    async function fetchProducts() {
        try {
            const response = await axiosInstance.get("/products")
            setProducts(response.data)
        } catch (err: any) {
            console.log("Error while fetching products: ", err)
        }
        finally {
            setLoading(false)
        }
    }

    // fetch the products on page refresh
    useEffect(() => {
        fetchProducts();
    }, [])

    if (loading) {
        return <div className="min-h-screen flex items-center justify-center bg-gray-100">
            <div className="text-2xl font-semibold animate-pulse">
                Loading products...
            </div>
        </div>
    }
    return <div className="min-h-screen bg-gray-100">
        {/* Header  */}
        <div className="bg-white shadow-sm sticky top-0 z-10">
            <div className="max-w-7xl mx-auto px-6 py-5 flex items-center justify-between">
                <div>
                    <h1 className="text-3xl font-bold text-gray-800">
                        Explore products
                    </h1>
                    <p className="text-gray-500 mt-1">
                        Discover the latest products at the best prices.
                    </p>
                </div>

                <button className="relative bg-black text-white p-3 rounded-full hover:bg-gray-800 transition cursor-pointer">
                    <ShoppingCart size={22} />
                    <span className="absolute -top-1 -right-1 bg-red-500 text-xs w-5 h-5 flex items-center justify-center rounded-full">0</span>
                </button>

            </div>
        </div>

        {/* Product Grid  */}
        <div className="max-w-7xl mx-auto px-6 py-10">
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-8">

                {products.map((product) => (
                    <div key={product.id}
                        className="bg-white rounded-3xl overflow-hidden shadow-md hover:shadow-2xl transition-all duration-300 hover:translate-y-2 group">

                        {/* Product image */}
                        <div className="h-64 overflow-hidden bg-gray-100 ">
                            <img src={product.imageUrl} alt={product.name}
                                className="w-fit h-fit object-cover group-hover:scale-105 transition-transform duration-300" />
                        </div>

                        {/* Product Details */}
                        <div className="p-5">

                            <div className="flex items-start justify-between gap-3">

                                <div>
                                    <h2 className="text-xl font-bold text-gray-800">
                                        {product.name}
                                    </h2>

                                    <p className="text-sm text-gray-500 mt-1">
                                        {product.category}
                                    </p>
                                </div>

                                <span
                                    className="
                                            bg-green-100 
                                            text-green-700 
                                            text-xs 
                                            px-3 
                                            py-1 
                                            rounded-full 
                                            whitespace-nowrap
                                        "
                                >
                                    In Stock
                                </span>
                            </div>

                            <p className="mt-4 text-gray-600 line-clamp-2">
                                {product.description}
                            </p>

                            <div className="mt-5 flex items-center justify-between">

                                <div>

                                    <p className="text-2xl font-bold text-black">
                                        ₹ {product.price}
                                    </p>

                                    <p className="text-sm text-gray-500">
                                        Stock: {product.stockQuantity}
                                    </p>
                                </div>
                            </div>

                            {/* Button */}
                            <button
                                className="
                                        w-full 
                                        mt-5 
                                        bg-black 
                                        hover:bg-gray-800 
                                        text-white 
                                        py-3 
                                        rounded-xl 
                                        font-semibold 
                                        transition 
                                        cursor-pointer
                                    "
                            >
                                Add to Cart
                            </button>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    </div>

}
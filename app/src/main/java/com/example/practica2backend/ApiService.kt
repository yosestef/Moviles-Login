package com.example.practica2backend

    import okhttp3.ResponseBody
    import retrofit2.Call
    import retrofit2.http.Body
    import retrofit2.http.GET
    import retrofit2.http.POST

    interface ApiService {
        // Para el Ejercicio 1 Petición inicial
        @GET("/")
        fun checkStatus(): Call<ResponseBody>

        // Para el Ejercicio 2 Registro
        @POST("/register")
        fun register(@Body user: UserRequest): Call<ResponseBody>

        // Para el ejercico 3 Login
        @POST("/login")
        fun login(@Body user: UserRequest): Call<ResponseBody>
    }
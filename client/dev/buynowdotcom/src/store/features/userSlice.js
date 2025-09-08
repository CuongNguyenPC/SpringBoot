import { createSlice, createAsyncThunk } from "@reduxjs/toolkit";
import { api } from "../../component/services/api";
import axios from "axios";

const targetUrl = 'https://www.apicountries.com/countries';
const encodedUrl = encodeURIComponent(targetUrl);



export const getUserById = createAsyncThunk(
    "user/getUserById",
    async (userId) => {    
            const response = await api.get(`/users/user/${userId}/user`);
            console.log("The user from the slice", response);
            console.log("The user from the slice", response.data);
            console.log("The user from the slice", response.data.data);
            return response.data.data;
        
    }
);

export const getCountryNames = createAsyncThunk(
    "user/getCountryNames",
    async () => {
        const response = await axios.get(`https://api.allorigins.win/raw?url=${encodedUrl}`)
                .then(response => {
                    console.log('Country data:', response.data);
                })
                .catch(error => {
                    console.error('Error fetching countries:', error);
                });
        const countriesArray = Array.isArray(response.data) ? response.data : (Array.isArray(response.data?.data) ? response.data.data : []);
        const countryNames = countriesArray.map((country) => country.country);
        countryNames.sort((a, b) => a.localeCompare(b));
        console.log("The country names from the slice", countryNames);
        return countryNames;
    }
);

export const registerUser = createAsyncThunk(
    "user/registerUser",
    async ({ user, addresses }) => {
        const payload = {
        firstName: user.firstName,
        lastName: user.lastName,
        email: user.email,
        password: user.password,
        addressList: addresses,
        };
        const response = await api.post("/users/add", payload);
        return response.data;
    }
);


const initialState = {
    user:null,
    loading: false,
    errorMessage: null
}
const userSlice = createSlice({
    name: "user",
    initialState,
    reducers: {},
        extraReducers: ( builder ) => {
    builder
        .addCase(getUserById.fulfilled, (state, action) => {
            state.user = action.payload;
            state.loading = false;
        })
        .addCase(getUserById.rejected, (state, action) => {
            state.errorMessage = action.error.message;
            state.loading = false;
        })
        .addCase(registerUser.fulfilled, (state, action) => {
            state.user = action.payload;
            state.loading = false;
        })
        .addCase(registerUser.rejected, (state, action) => {
            state.errorMessage = action.error.message;
            state.loading = false;
        });
    },
});

export default userSlice.reducer;

        // setUser: (state, action) => {
        //     state.user = action.payload,
        //     state.loading = false,
        //     state.error = null;
        // },
        // setLoading: (state, action) => {
        //         state.loading = action.payload;
        // },        setError: (state, action) => {
        //         state.error = action.payload;
        //         state.loading = false;
        // }
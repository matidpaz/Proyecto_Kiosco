import axios from 'axios';

const axiosInstance = axios.create({
    baseURL: 'https://localhost:8080/api', // Replace with your API base URL
    headers: {
        'Content-Type': 'application/json',
    },
});

export default axiosInstance;
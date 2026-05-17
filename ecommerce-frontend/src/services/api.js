import axios from 'axios';

const api = axios.create({

    baseURL:
        import.meta.env.VITE_API_BASE_URL
        || 'http://localhost:8080/api'
});

export const productService = {

    getAll: (category) =>
        api.get('/products', {
            params: { category }
        }),

    getById: (id) =>
        api.get(`/products/${id}`)
};

export const orderService = {

    create: (payload) =>
        api.post('/orders', payload),

    getByCustomer: (email) =>
        api.get('/orders', {
            params: {
                customerEmail: email
            }
        })
};
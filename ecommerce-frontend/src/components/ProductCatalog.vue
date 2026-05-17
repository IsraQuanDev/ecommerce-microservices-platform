<script setup>

import { ref, onMounted, computed } from 'vue';
import { productService, orderService } from '../services/api';

const products = ref([]);

const cart = ref([]);

const customerName = ref('');

const customerEmail = ref('');

const loading = ref(false);

onMounted(async () => {

  const { data } = await productService.getAll();

  products.value = data;
});

function addToCart(product) {

  const existing = cart.value.find(
      i => i.productId === product.id
  );

  if (existing) {

    existing.quantity++;

  } else {

    cart.value.push({

      productId: product.id,
      name: product.name,
      price: product.price,
      quantity: 1
    });
  }
}

function removeFromCart(productId) {

  cart.value = cart.value.filter(
      i => i.productId !== productId
  );
}

const total = computed(() => {

  return cart.value.reduce(

      (acc, item) =>
          acc + (item.price * item.quantity),

      0
  );
});

async function confirmOrder() {

  try {

    loading.value = true;

    await orderService.create({

      customerName: customerName.value,

      customerEmail: customerEmail.value,

      items: cart.value.map(i => ({

        productId: i.productId,
        quantity: i.quantity
      }))
    });

    alert('Pedido confirmado');

    cart.value = [];

    customerName.value = '';

    customerEmail.value = '';

    const { data } = await productService.getAll();

    products.value = data;

  } catch (error) {

    alert(
        error.response?.data?.error
        || 'Error al crear pedido'
    );

  } finally {

    loading.value = false;
  }
}

</script>

<template>

  <div class="container">

    <h1>E-Commerce Platform</h1>

    <div class="products">

      <div
          v-for="p in products"
          :key="p.id"
          class="product-card"
      >

        <h3>{{ p.name }}</h3>

        <p>{{ p.category }}</p>

        <p>${{ p.price }}</p>

        <p>Stock: {{ p.stock }}</p>

        <button
            @click="addToCart(p)"
            :disabled="p.stock === 0"
        >

          Agregar al carrito
        </button>

      </div>
    </div>

    <div
        class="checkout"
        v-if="cart.length"
    >

      <h2>Carrito</h2>

      <div
          v-for="item in cart"
          :key="item.productId"
      >

        {{ item.name }}
        x{{ item.quantity }}

        — ${{ item.price * item.quantity }}

        <button
            @click="removeFromCart(item.productId)"
        >
          X
        </button>

      </div>

      <h3>Total: ${{ total }}</h3>

      <input
          v-model="customerName"
          placeholder="Nombre"
      />

      <input
          v-model="customerEmail"
          placeholder="Email"
          type="email"
      />

      <button
          @click="confirmOrder"
          :disabled="loading"
      >

        Confirmar pedido
      </button>

    </div>

  </div>

</template>

<style scoped>

.container {

  max-width: 1200px;

  margin: auto;

  padding: 20px;

  font-family: Arial;
}

.products {

  display: grid;

  grid-template-columns:
      repeat(auto-fill, minmax(220px, 1fr));

  gap: 20px;
}

.product-card {

  border: 1px solid #ccc;

  border-radius: 10px;

  padding: 15px;
}

.checkout {

  margin-top: 40px;

  padding: 20px;

  border: 1px solid #ccc;

  border-radius: 10px;
}

button {

  margin-top: 10px;

  padding: 8px 12px;

  cursor: pointer;
}

input {

  display: block;

  margin-top: 10px;

  padding: 8px;

  width: 100%;
}
</style>
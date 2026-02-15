const required = (value, name) => {
  if (!value) throw new Error(`${name} not configured`);
  return value;
};
const API_BASE = required(import.meta.env.VITE_API_BASE_URL);
export async function checkout(token) {
  const response = await fetch(`${API_BASE}/api/v1/order`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Checkout failed");
  }

  return response.json();
}

export async function fetchOrders(token) {
  const response = await fetch(`${API_BASE}/api/v1/order`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Checkout failed");
  }

  return response.json();
}

export async function fetchOrderById(orderId, token) {
  const response = await fetch(
    `${API_BASE}/api/v1/order/${orderId}`,
    {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    }
  );

  if (!response.ok) throw new Error("Failed to fetch order");

  return response.json();
}
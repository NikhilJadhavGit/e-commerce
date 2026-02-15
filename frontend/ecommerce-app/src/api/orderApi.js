export async function checkout(token) {
  const response = await fetch("http://localhost:8080/api/v1/order", {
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
  const response = await fetch("http://localhost:8080/api/v1/order", {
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
    `http://localhost:8080/api/v1/order/${orderId}`,
    {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    }
  );

  if (!response.ok) throw new Error("Failed to fetch order");

  return response.json();
}
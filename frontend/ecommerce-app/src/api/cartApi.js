export async function fetchCart(token) {
  const response = await fetch("http://localhost:8080/api/v1/cart", {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch cart");
  }

  return response.json();
}

export async function addToCart(productId, quantity, token) {
  const response = await fetch("http://localhost:8080/api/v1/cart", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Authorization: `Bearer ${token}`,
    },
    body: JSON.stringify({
      productId,
      quantity,
    }),
  });

  if (!response.ok) {
    throw new Error("Failed to add to cart");
  }

  return response.json();
}

export async function deleteOneFromCart(productId, token) {
  const response = await fetch(`http://localhost:8080/api/v1/cart/one/${productId}`, {
    method: "DELETE",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to decrement item");
  }
  
}

export async function deleteItemFromCart(productId, token) {
  const response = await fetch(`http://localhost:8080/api/v1/cart/${productId}`, {
    method: "DELETE",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to delete item");
  }
}

export async function clearCart(token) {
  const response = await fetch("http://localhost:8080/api/v1/cart", {
    method: "DELETE",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to clear cart");
  }
}




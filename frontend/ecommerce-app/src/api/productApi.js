const required = (value, name) => {
  if (!value) throw new Error(`${name} not configured`);
  return value;
};

const API_BASE = required(import.meta.env.VITE_API_BASE_URL);

export async function fetchProducts(page, size, token) {
  const response = await fetch(
    `${API_BASE}/api/v1/products?page=${page}&size=${size}&sort=id,desc`,
    {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    }
  );

  if (!response.ok) {
    throw new Error("Failed to fetch products");
  }

  return response.json();
}


export async function fetchProductById(id, token) {
  const response = await fetch(`${API_BASE}/api/v1/products/${id}`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch product");
  }

  return response.json();
}

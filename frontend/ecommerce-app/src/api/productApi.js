export async function fetchProducts(page, size, token) {
  const response = await fetch(
    `http://localhost:8080/api/v1/products?page=${page}&size=${size}&sort=id,desc`,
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
  const response = await fetch(`http://localhost:8080/api/v1/products/${id}`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch product");
  }

  return response.json();
}

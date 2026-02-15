import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { addToCart } from "../api/cartApi";
import {
  Container,
  Grid,
  Typography,
  Button,
  Box,
  Chip,
} from "@mui/material";
import { fetchProductById } from "../api/productApi";
import { getUser, login } from "../utils/authService";




export default function ProductDetail() {
  const { id } = useParams();

  const [product, setProduct] = useState(null);
  const [selectedImage, setSelectedImage] = useState(null);

    async function handleAddToCart() {
    const user = await getUser();

    if (!user) {
        login();
        return;
    }

    try {
        const updated = await addToCart(product.id, 1, user.access_token);

        console.log("Cart Updated:", updated);

        // Later → update global cart badge here 😎
    } catch (err) {
        console.error(err);
    }
    }

  useEffect(() => {
    async function load() {
      const user = await getUser();

      if (!user) {
        login();
        return;
      }

      try {
        const data = await fetchProductById(id, user.access_token);
        setProduct(data);
        setSelectedImage(data.images[0]);
      } catch (err) {
        console.error(err);
      }
    }

    load();
  }, [id]);

  if (!product) return <div>Loading product...</div>;

  return (
    <Container maxWidth="xl" sx={{ mt: 4 }}>
      <Grid container spacing={4}>
        {/* IMAGE SECTION */}
        <Grid item xs={12} md={6}>
          <Box
            component="img"
            src={selectedImage}
            sx={{
              width: "100%",
              borderRadius: 3,
              mb: 2,
            }}
          />

          <Box sx={{ display: "flex", gap: 1 }}>
            {product.images.map((img) => (
              <Box
                key={img}
                component="img"
                src={img}
                onClick={() => setSelectedImage(img)}
                sx={{
                  width: 80,
                  height: 80,
                  objectFit: "cover",
                  borderRadius: 2,
                  cursor: "pointer",
                  border:
                    selectedImage === img
                      ? "2px solid #1976d2"
                      : "1px solid #333",
                }}
              />
            ))}
          </Box>
        </Grid>

        {/* DETAILS SECTION */}
        <Grid item xs={12} md={6}>
          <Typography variant="h4" gutterBottom>
            {product.name}
          </Typography>

          <Typography variant="h5" sx={{ mb: 2 }}>
            ₹ {product.price.toLocaleString()}
          </Typography>

          <Chip
            label={product.available ? "In Stock" : "Out of Stock"}
            color={product.available ? "success" : "error"}
            sx={{ mb: 2 }}
          />

          <Typography variant="body1" sx={{ mb: 3 }}>
            {product.description}
          </Typography>

          <Typography variant="body2" color="text.secondary" sx={{ mb: 3 }}>
            Category: {product.category}
          </Typography>

          <Button variant="contained" size="large" onClick={handleAddToCart}>
            Add to Cart
          </Button>
        </Grid>
      </Grid>
    </Container>
  );
}

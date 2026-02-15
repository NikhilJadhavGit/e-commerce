import { Card, CardMedia, CardContent, Typography, Button } from "@mui/material";
import { useNavigate } from "react-router-dom";
import { addToCart } from "../api/cartApi";
import { getUser, login } from "../utils/authService";


export default function ProductCard({ product }) {
    const navigate = useNavigate();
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
  return (
    //sx={{ cursor: "pointer" }}
    <Card sx={{ maxWidth: 280,
                borderRadius: 3,
                cursor: "pointer",
                transition: "0.2s",
                '&:hover': { transform: "scale(1.02)" } }} onClick={() => navigate(`/products/${product.id}`)}>
      <CardMedia
        component="img"
        height="180"
        image={product.images[0]}
        alt={product.name}
      />

      <CardContent>
        <Typography variant="h6">{product.name}</Typography>

        <Typography variant="body2" color="text.secondary">
          ₹ {product.price}
        </Typography>

        <Button variant="contained" fullWidth sx={{ mt: 2 }} onClick={(event)=>{ event.stopPropagation(); handleAddToCart()}}>
          Add to Cart
        </Button>
      </CardContent>
    </Card>
  );
}

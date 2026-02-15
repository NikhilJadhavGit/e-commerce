import { useEffect, useState } from "react";
import {
  Container,
  Typography,
  Box,
  Button
} from "@mui/material";
import CartItem from "../components/CartItem";
import { fetchProductById } from "../api/productApi";
import { fetchCart,deleteOneFromCart,addToCart,clearCart,deleteItemFromCart } from "../api/cartApi";
import { getUser, login } from "../utils/authService";
import { checkout } from "../api/orderApi";
import { useNavigate } from "react-router-dom";

export default function Cart() {
  const navigate = useNavigate();
    const [items, setItems] = useState([]);
    async function handleIncrement(productId) {
    const user = await getUser();
    const updated = await addToCart(productId, 1, user.access_token);

    setItems(prev =>
        prev.map(item =>
        item.productId === productId
            ? { ...item, quantity: updated.quantity }
            : item
        )
    );
    }

    async function handleDecrement(id,quantity) {
    const user = await getUser();

    await deleteOneFromCart(id, user.access_token);
        quantity--;
    if (quantity === 0) {
        setItems(prev => prev.filter(i => i.id !== id));
    } else {
        setItems(prev =>
        prev.map(item =>
            item.id === id
            ? { ...item, quantity: quantity }
            : item
        )
        );
    }
    }

    async function handleDelete(id) {
    const user = await getUser();

    await deleteItemFromCart(id, user.access_token);

    setItems(prev => prev.filter(i => i.id !== id));
    }

    async function handleClearCart() {
    const user = await getUser();

    await clearCart(user.access_token);

    setItems([]);
    }




  useEffect(() => {
    async function loadCart() {
      const user = await getUser();

      if (!user) {
        login();
        return;
      }

      try {
        const cart = await fetchCart(user.access_token);

        const detailedItems = await Promise.all(
          cart.map(async (item) => {
            const product = await fetchProductById(
              item.productId,
              user.access_token
            );

            return {
              ...item,
              product,
            };
          })
        );

        setItems(detailedItems);
      } catch (err) {
        console.error(err);
      }
    }

    loadCart();
  }, []);

  if (!items.length) return <div>Your cart is empty</div>;

  const total = items.reduce(
    (sum, item) => sum + item.product.price * item.quantity,
    0
  );
  
  async function handleCheckout() {
  const user = await getUser();
    if (!user) {
        login();
        return;
      }
    try {
        const order = await checkout(user.access_token);
        console.log("Order Created:", order);
        navigate("/order-success",{ state: order });
    } catch (err) {
        console.error(err);
    }
    }

  return (
    <Container maxWidth="md" sx={{ mt: 4 }}>
      <Box
        sx={{
            display: "flex",
            justifyContent: "space-between",
            alignItems: "center",
            mb: 2,
        }}
        >
        <Typography variant="h4">
            My Cart
        </Typography>

        <Button
            variant="outlined"
            color="error"
            onClick={handleClearCart}
        >
            Clear Cart
        </Button>
        </Box>
      {items.map((item) => (
        CartItem(item, handleDecrement, handleIncrement, handleDelete)
      ))}

      <Box sx={{ mt: 3 }}>
        <Typography variant="h6">
          Total: ₹ {total.toLocaleString()}
        </Typography>
      </Box>
      <Button
        variant="contained"
        size="large"
        onClick={handleCheckout}
        >
        Checkout
        </Button>
    </Container>
  );
}



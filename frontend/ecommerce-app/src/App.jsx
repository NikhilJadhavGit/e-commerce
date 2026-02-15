import { BrowserRouter, Routes, Route, useNavigate } from "react-router-dom";
import Callback from "./Callback";
import { login, getUser, logout } from "./utils/authService";
import { useEffect, useState } from "react";
import { AppBar, Toolbar, Typography, Button, Badge, Box } from "@mui/material";
import ShoppingCartIcon from "@mui/icons-material/ShoppingCart";

import Products from "./pages/Product";
import ProductDetail from "./pages/ProductDetails";
import Cart from "./pages/Cart";
import OrderSuccess from "./pages/OrderSuccess";
import Orders from "./pages/Orders";
import Navbar from "./components/Navbar";
import OrderDetails from "./pages/OrderDetails";

function Navbar1() {
  const navigate = useNavigate();
  const [user, setUser] = useState(null);

  useEffect(() => {
    getUser().then(setUser);
  }, []);

  return (
    <AppBar position="sticky" elevation={1} color="default">
      <Toolbar sx={{ display: "flex", justifyContent: "space-between" }}>
        <Typography
          variant="h6"
          sx={{ cursor: "pointer", fontWeight: 600 }}
          onClick={() => navigate("/")}
        >
          Ecommerce
        </Typography>

        <Box sx={{ display: "flex", alignItems: "center", gap: 2 }}>
          <Badge badgeContent={0} color="primary">
            <ShoppingCartIcon sx={{ cursor: "pointer" }} onClick={() => navigate("/cart")}/>
          </Badge>

          {!user ? (
            <Button variant="contained" onClick={login}>
              Login
            </Button>
          ) : (
            <Button variant="outlined" onClick={logout}>
              Logout
            </Button>
          )}
        </Box>
      </Toolbar>
    </AppBar>
  );
}

export default function App() {
  return (
    <BrowserRouter>
    <Navbar />
      <Routes>
        <Route path="/" element={<Products />} />
        <Route path="/products/:id" element={<ProductDetail />} />
        <Route path="/cart" element={<Cart />} />
        <Route path="/order-success" element={<OrderSuccess />} />
        <Route path="/orders" element={<Orders />} />
        <Route path="/orders/:id" element={<OrderDetails />} />
        <Route path="/callback" element={<Callback />} />
      </Routes>
    </BrowserRouter>
  );
}

import { AppBar, Toolbar, Typography, Button, Box, Badge } from "@mui/material";
import ShoppingCartIcon from "@mui/icons-material/ShoppingCart";
import { useNavigate } from "react-router-dom";
import { getUser, login, logout } from "../utils/authService";
import { useEffect, useState } from "react";

export default function Navbar() {
    const navigate = useNavigate();
    const [user, setUser] = useState(null);
  
    useEffect(() => {
      getUser().then(setUser);
    }, []);

  return (
    <AppBar position="sticky" elevation={1} color="default">
      <Toolbar sx={{ display: "flex", justifyContent: "space-between" }}>
        
        {/* LEFT SECTION */}
        <Box sx={{ display: "flex", alignItems: "center", gap: 4 }}>
          <Typography
            variant="h6"
            sx={{ cursor: "pointer", fontWeight: 600 }}
            onClick={() => navigate("/")}
          >
            Ecommerce
          </Typography>

          <Button onClick={() => navigate("/")}>
            Products
          </Button>

          <Button onClick={() => navigate("/orders")}>
            My Orders
          </Button>
        </Box>

        {/* RIGHT SECTION */}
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

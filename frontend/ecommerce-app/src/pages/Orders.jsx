import { useEffect, useState } from "react";
import { Container, Typography, Card, CardContent, Box, Chip } from "@mui/material";
import { fetchOrders } from "../api/orderApi";
import { getUser, login } from "../utils/authService";
import { formatRelativeTime } from "../utils/time";
import { motion } from "framer-motion";
import { useNavigate } from "react-router-dom";
export default function Orders() {
    const [orders, setOrders] = useState([]);
    const navigate = useNavigate();
  useEffect(() => {
    loadOrders();
  }, []);

  async function loadOrders() {
    const user = await getUser();

    if (!user) {
      login();
      return;
    }

    try {
      const data = await fetchOrders(user.access_token);
      setOrders(data);
    } catch (err) {
      console.error(err);
    }
  }

  if (!orders.length) return <div>No orders yet</div>;

  return (
    <Container maxWidth="md" sx={{ mt: 4 }}>
      <Typography variant="h4" gutterBottom>
        My Orders
      </Typography>

      {orders.map((order,idx) => (
         <motion.div
                key={order.orderId}
                initial={{ opacity: 0, y: 15 }}
                animate={{ opacity: 1, y: 0 }}
                transition={{ delay: idx * 0.05 }}
            >
        <Card key={order.orderId} sx={{ mb: 2, borderRadius: 3 }} onClick={() => navigate(`/orders/${order.orderId}`)}>
            <CardContent
                sx={{
                display: "flex",
                justifyContent: "space-between",
                alignItems: "flex-start",
                }}
            >
                {/* LEFT SIDE */}
                <Box>
                <Typography variant="h6">
                    Order #{order.orderId}
                </Typography>

                <Typography variant="body2" color="text.secondary">
                    Total: ₹ {order.totalAmount.toLocaleString()}
                </Typography>

                <Typography variant="body2">
                    Items: {order.items.length}
                </Typography>
                </Box>

                {/* RIGHT SIDE */}
                        <Box
                            sx={{
                                display: "flex",
                                flexDirection: "column",
                                alignItems: "flex-end",
                                gap: 3,
                            }}
                            >
                            <Chip
                                label={order.status}
                                size="small"
                                color={
                                order.status === "CREATED"
                                    ? "primary"
                                    : order.status === "CONFIRMED"
                                    ? "success"
                                    : "default"
                                }
                            />

                            <Typography
                                variant="body2"
                                sx={{ opacity: 0.6, whiteSpace: "nowrap" }}
                            >
                                {formatRelativeTime(order.createdAt)}
                            </Typography>
                            </Box>
                      </CardContent>
                    </Card>
                    </motion.div>
                        ))}
    </Container>
  );
}

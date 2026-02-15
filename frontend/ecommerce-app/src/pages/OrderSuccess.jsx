import { motion } from "framer-motion";
import { useLocation, useNavigate } from "react-router-dom";
import { Container, Typography, Card, CardContent, Box, Button } from "@mui/material";

export default function OrderSuccess() {
  const { state: order } = useLocation();
  const navigate = useNavigate();

  if (!order) return <div>No order found</div>;

  return (
    <Container maxWidth="md" sx={{ mt: 6 }}>
      <motion.div
        initial={{ scale: 0.9, opacity: 0 }}
        animate={{ scale: 1, opacity: 1 }}
        transition={{ duration: 0.4 }}
      >
        <Typography variant="h4" gutterBottom>
          Order Confirmed 🎉
        </Typography>

        <Typography sx={{ mb: 3 }}>
          Order ID: {order.orderId}
        </Typography>

        {order.items.map((item, idx) => (
          <motion.div
            key={item.productId}
            initial={{ y: 20, opacity: 0 }}
            animate={{ y: 0, opacity: 1 }}
            transition={{ delay: idx * 0.05 }}
          >
            <Card sx={{ mb: 2, borderRadius: 3 }}>
              <CardContent>
                <Typography variant="h6">
                  {item.productName}
                </Typography>

                <Typography variant="body2" color="text.secondary">
                  Quantity: {item.quantity}
                </Typography>

                <Typography>
                  ₹ {item.lineTotal.toLocaleString()}
                </Typography>
              </CardContent>
            </Card>
          </motion.div>
        ))}

        <Box sx={{ mt: 3 }}>
          <Typography variant="h6">
            Total Paid: ₹ {order.totalAmount.toLocaleString()}
          </Typography>
        </Box>

        <Button sx={{ mt: 3 }} onClick={() => navigate("/")}>
          Continue Shopping
        </Button>
      </motion.div>
    </Container>
  );
}

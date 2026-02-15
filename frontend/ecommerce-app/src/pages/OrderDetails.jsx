import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import {
  Container,
  Typography,
  Card,
  CardContent,
  Box,
  Chip,
  Divider,
  Collapse,
  IconButton,
  Skeleton,
} from "@mui/material";

import ExpandMoreIcon from "@mui/icons-material/ExpandMore";

import { fetchOrderById } from "../api/orderApi";
import { getUser, login } from "../utils/authService";

export default function OrderDetails() {
  const { id } = useParams();

  const [order, setOrder] = useState(null);
  const [expanded, setExpanded] = useState(true);

  useEffect(() => {
    loadOrder();
  }, [id]);

  async function loadOrder() {
    const user = await getUser();

    if (!user) {
      login();
      return;
    }

    try {
      const data = await fetchOrderById(id, user.access_token);
      setOrder(data);
    } catch (err) {
      console.error(err);
    }
  }

  if (!order) return <OrderDetailsSkeleton />;
    return (
    <Container maxWidth="md" sx={{ mt: 4 }}>
      <Card sx={{ borderRadius: 3 }}>
        <CardContent>

          {/* HEADER */}
          <Box sx={{ display: "flex", justifyContent: "space-between" }}>
            <Box>
              <Typography variant="h5">
                Order #{order.orderId}
              </Typography>

              <Typography variant="body2" sx={{ opacity: 0.6 }}>
                {new Date(order.createdAt).toLocaleString()}
              </Typography>
            </Box>

            <Chip label={order.status} color="primary" />
          </Box>

          <Divider sx={{ my: 2 }} />

          {/* SUMMARY */}
          <Typography variant="h6" gutterBottom>
            Order Summary
          </Typography>

          <Typography>
            Total Paid: ₹ {order.totalAmount.toLocaleString()}
          </Typography>

          <Divider sx={{ my: 2 }} />

          {/* EXPANDABLE ITEMS */}
          <Box
            sx={{
              display: "flex",
              justifyContent: "space-between",
              alignItems: "center",
            }}
          >
            <Typography variant="h6">
              Items ({order.items.length})
            </Typography>

            <IconButton onClick={() => setExpanded(!expanded)}>
              <ExpandMoreIcon />
            </IconButton>
          </Box>

          <Collapse in={expanded}>
            {order.items.map(item => (
              <Box key={item.productId} sx={{ mt: 2 }}>
                <Typography variant="subtitle1">
                  {item.productName}
                </Typography>

                <Typography variant="body2" sx={{ opacity: 0.6 }}>
                  {item.quantity} × ₹ {item.price.toLocaleString()}
                </Typography>

                <Typography>
                  ₹ {item.lineTotal.toLocaleString()}
                </Typography>

                <Divider sx={{ mt: 1 }} />
              </Box>
            ))}
          </Collapse>

          {/* STATUS TIMELINE */}
          <Box sx={{ mt: 3 }}>
            <Typography variant="h6" gutterBottom>
              Status
            </Typography>

            <Timeline status={order.status} />
          </Box>

        </CardContent>
      </Card>
    </Container>
  );
}

function Timeline({ status }) {
  const steps = ["CREATED", "CONFIRMED"];

  return (
    <Box sx={{ display: "flex", gap: 2 }}>
      {steps.map(step => (
        <Chip
          key={step}
          label={step}
          color={step === status ? "primary" : "default"}
          variant={step === status ? "filled" : "outlined"}
        />
      ))}
    </Box>
  );
}

function OrderDetailsSkeleton() {
  return (
    <Container maxWidth="md" sx={{ mt: 4 }}>
      <Skeleton height={50} width={200} />
      <Skeleton height={30} width={120} />

      {[1, 2, 3].map(i => (
        <Skeleton key={i} height={80} sx={{ mt: 2 }} />
      ))}
    </Container>
  );
}
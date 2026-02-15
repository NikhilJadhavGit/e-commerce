import {
  Container,
  Typography,
  Box,
  Card,
  CardContent,
  IconButton, Button
} from "@mui/material";
import AddIcon from "@mui/icons-material/Add";
import RemoveIcon from "@mui/icons-material/Remove";
import DeleteIcon from "@mui/icons-material/Delete";

export default function CartItem(item, handleDecrement, handleIncrement, handleDelete) {
    return <Card key={item.productId} sx={{ mb: 2, borderRadius: 3 }}>
        <CardContent
            sx={{
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center",
                transition: "0.2s",
                '&:hover': { transform: "scale(1.02)" }
            }}
        >
            {/* LEFT → IMAGE + INFO */}
            <Box sx={{ display: "flex", alignItems: "center", gap: 2 }}>
                <Box
                    component="img"
                    src={item.product.images[0]}
                    alt={item.product.name}
                    sx={{
                        width: 64,
                        height: 64,
                        objectFit: "cover",
                        borderRadius: 2,
                    }} />

                <Box>
                    <Typography variant="h6">
                        {item.product.name}
                    </Typography>

                    <Typography variant="body2" color="text.secondary">
                        ₹ {item.product.price.toLocaleString()}
                    </Typography>
                </Box>
            </Box>

            {/* RIGHT → CONTROLS */}
            <Box sx={{ display: "flex", alignItems: "center", gap: 1 }}>
                <IconButton onClick={() => handleDecrement(item.id, item.quantity)}>
                    <RemoveIcon />
                </IconButton>

                <Typography>{item.quantity}</Typography>

                <IconButton onClick={() => handleIncrement(item.productId)}>
                    <AddIcon />
                </IconButton>

                <IconButton onClick={() => handleDelete(item.id)}>
                    <DeleteIcon />
                </IconButton>
            </Box>
        </CardContent>
    </Card>;
}
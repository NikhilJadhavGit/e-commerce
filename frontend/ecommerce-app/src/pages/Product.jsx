import { useEffect, useState } from "react";
import { Grid, Container, Typography } from "@mui/material";
import { Pagination, Box } from "@mui/material";
import ProductCard from "../components/ProductCard";
import { fetchProducts } from "../api/productApi";
import { getUser, login } from "../utils/authService";

export default function Products() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [page, setPage] = useState(1);        // UI page
  const [totalPages, setTotalPages] = useState(0);
  const pageSize = 10;
  useEffect(() => {
    async function load() {
      const user = await getUser();

      if (!user) {
        login();
        return;
      }

      try {
        const data = await fetchProducts(page-1,pageSize,user.access_token);
        setProducts(data.content);
        setTotalPages(data.totalPages);
      } catch (err) {
        console.error(err);
      } finally {
        setLoading(false);
      }
    }

    load();
  }, [page]);

  if (loading) return <div>Loading products...</div>;

  return (
    <Container sx={{ mt: 4 }}>
      <Typography variant="h4" gutterBottom>
        Products
      </Typography>

      <Grid container spacing={3}>
        {products.map((p) => (
          <Grid item key={p.id}>
            <ProductCard product={p} />
          </Grid>
        ))}
      </Grid>
      <Box sx={{ display: "flex", justifyContent: "center", mt: 4 }}>
        <Pagination
          count={totalPages}
          page={page}
          onChange={(e, value) => setPage(value)}
          color="primary"
          sx={{
            '& .MuiPaginationItem-root': {
              color: '#fff',              // text color
              borderColor: '#555'
            }
          }}
        />
      </Box>
    </Container>
  );
}

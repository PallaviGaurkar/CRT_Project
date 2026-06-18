import { Button, Paper, Typography } from "@mui/material";

export default function CustomersPage() {
  return (
    <Paper sx={{ p: 3 }}>
      <Typography variant="h4" gutterBottom>
        Customers
      </Typography>

      <Button variant="contained">Add Customer</Button>
    </Paper>
  );
}

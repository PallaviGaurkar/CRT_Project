import { Typography, Box } from "@mui/material";
import StatCard from "../components/dashboard/StatCard";

export default function DashboardPage() {
  return (
    <>
      <Typography variant="h4" gutterBottom>
        Dashboard
      </Typography>

      <Box
        sx={{
          display: "grid",
          gridTemplateColumns: {
            xs: "1fr",
            md: "repeat(4, 1fr)",
          },
          gap: 3,
        }}
      >
        <StatCard title="Orders Today" value="18" />
        <StatCard title="Revenue" value="₹25,000" />
        <StatCard title="Pending" value="12" />
        <StatCard title="Delivered" value="55" />
      </Box>
    </>
  );
}

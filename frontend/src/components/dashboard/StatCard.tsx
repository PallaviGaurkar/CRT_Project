import { Card, CardContent, Typography } from "@mui/material";

import { motion } from "framer-motion";

export default function StatCard({ title, value }: any) {
  return (
    <motion.div
      whileHover={{
        scale: 1.05,
      }}
    >
      <Card elevation={4}>
        <CardContent>
          <Typography color="text.secondary">{title}</Typography>

          <Typography variant="h4">{value}</Typography>
        </CardContent>
      </Card>
    </motion.div>
  );
}

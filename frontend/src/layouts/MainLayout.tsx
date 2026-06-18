import {
  Box,
  Drawer,
  List,
  ListItemButton,
  ListItemText,
  Toolbar,
  Typography,
} from "@mui/material";

import { Link } from "react-router-dom";

const drawerWidth = 240;

export default function MainLayout({ children }: any) {
  return (
    <Box sx={{ display: "flex" }}>
      <Drawer
        variant="permanent"
        sx={{
          width: drawerWidth,
          "& .MuiDrawer-paper": {
            width: drawerWidth,
          },
        }}
      >
        <Toolbar>
          <Typography variant="h6">TailorMS</Typography>
        </Toolbar>

        <List>
          <ListItemButton component={Link} to="/">
            <ListItemText primary="Dashboard" />
          </ListItemButton>

          <ListItemButton component={Link} to="/customers">
            <ListItemText primary="Customers" />
          </ListItemButton>

          <ListItemButton component={Link} to="/orders">
            <ListItemText primary="Orders" />
          </ListItemButton>
        </List>
      </Drawer>

      <Box sx={{ flexGrow: 1, p: 3 }}>{children}</Box>
    </Box>
  );
}

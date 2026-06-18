import { BrowserRouter, Routes, Route } from "react-router-dom";

import MainLayout from "../layouts/MainLayout";

import DashboardPage from "../pages/DashboardPage";
import CustomersPage from "../pages/CustomersPage";
import OrdersPage from "../pages/OrdersPage";

export default function AppRoutes() {
  return (
    <BrowserRouter>
      <MainLayout>
        <Routes>
          <Route path="/" element={<DashboardPage />} />

          <Route path="/customers" element={<CustomersPage />} />

          <Route path="/orders" element={<OrdersPage />} />
        </Routes>
      </MainLayout>
    </BrowserRouter>
  );
}

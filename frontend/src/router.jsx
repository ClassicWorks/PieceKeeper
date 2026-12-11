import { createBrowserRouter } from 'react-router';
import AppLayout from './layouts/AppLayout';
import HomePage from './pages/HomePage';
import StockStatusPage from './pages/StockStatusPage';
import AdminArticlesPage from './pages/AdminArticlesPage';
import NotFoundPage from './pages/NotFoundPage';

// All pages share AppLayout, each child route is shown in its <Outlet />
export const router = createBrowserRouter([
    {
        element: <AppLayout />,
        children: [
            { path: '/', element: <HomePage /> },
            { path: '/stock', element: <StockStatusPage /> },
            { path: '/admin/articles', element: <AdminArticlesPage /> },
            { path: '*', element: <NotFoundPage /> },
        ],
    },
]);
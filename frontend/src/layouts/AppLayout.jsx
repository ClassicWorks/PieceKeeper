import { Outlet } from 'react-router';
import './AppLayout.css';

//shared frame for every page: the top menu and the page content below it
export default function AppLayout() {
    return (
        <div className="app-layout">
            <header className="app-topbar">PieceKeeper</header>
            <main className="app-content">
                {/* The current page is rendered here */}
                <Outlet />
            </main>
        </div>
    )
}
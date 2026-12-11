import { Outlet } from 'react-router';
import TopBar from './TopBar';
import './AppLayout.css';

//Shared frame for every page: the top menu and the page content below it
export default function AppLayout() {
    return (
        <div className="app-layout">
            <TopBar />
            <main className="app-content">
                {/*The current page is rendered here */}
                <Outlet />
            </main>
        </div>
    );
}
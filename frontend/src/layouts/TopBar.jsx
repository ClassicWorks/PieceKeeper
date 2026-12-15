import { NavLink } from 'react-router';
import './TopBar.css';

// TODO: Temporary fixed tabs for development and testing.
// The intended design is browser-like tabs: a tab opens when the user picks a card
// on the start page, and closes with "x". Open tabs are kept in sessionStorage and
// cleared on logout. Replace this list when the start page cards exist
// in future Sprint.
const TABS = [
    { to: '/stock', label: 'Lagerstatus' },
    { to: '/admin/articles', label: 'Hantera artiklar' },
];

// Top menu shown on every page: home button, tabs and the logged-in user
export default function TopBar() {
    return (
        <header className="topbar">
            <NavLink to="/" end className="topbar-home" aria-label="Startsida">
                <HomeIcon />
            </NavLink>

            <nav className="topbar-tabs" aria-label="Huvudmeny">
                {TABS.map((tab) => (
                    <NavLink key={tab.to} to={tab.to} className="topbar-tab">
                        {tab.label}
                    </NavLink>
                ))}
            </nav>

            {/* Placeholder until login exists */ }
            <div className="topbar-user">
                <span className="topbar-user-text">
                    <span className="topbar-user-name">[Användarnamn]</span>
                    <span className="topbar-user-role">Admin</span>
                </span>
                <span className="topbar-avatar" aria-hidden="true">AP</span>
            </div>
        </header>
    );
}

// House icon, hidden from screen readers because the link already has a label.
// Change to actual icon later.
function HomeIcon() {
    return (
        <svg
            width="20"
            height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            strokeWidth="2"
            strokeLinecap="round"
            strokeLinejoin="round"
            aria-hidden="true"
            >
            <path d="M3 10.5 12 3l9 7.5" />
            <path d="M5 9.5V20h14V9.5" />
            </svg>
    );
}
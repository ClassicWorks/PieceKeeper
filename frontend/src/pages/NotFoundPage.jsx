import { Link } from 'react-router';

// Shown when the address does not match any page
export default function NotFoundPage() {
  return (
    <>
      <h1>Sidan finns inte</h1>
      <p>
        <Link to="/">Till startsidan</Link>
      </p>
    </>
  );
}
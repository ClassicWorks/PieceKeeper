import { useEffect, useState } from 'react';
import { getArticles } from '../api/articles';

// TODO: Temporary connection test; replaced by the real overview in story F02
export default function StockStatusPage() {
  const [status, setStatus] = useState('Hämtar artiklar …');

  useEffect(() => {
    getArticles()
      .then((articles) => setStatus(`Kontakt med servern: ${articles.length} artiklar hittades.`))
      .catch((error) => setStatus(error.message));
  }, []);

  return (
    <>
      <h1>Lagerstatus</h1>
      <p>{status}</p>
    </>
  );
}
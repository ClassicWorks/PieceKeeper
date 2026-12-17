import { useState } from 'react';
import ArticleTable from '../components/ArticleTable';
import SearchField from '../components/SearchField';
import { MOCK_ARTICLES } from '../api/mockArticles';

// Stock overview with search (F02)
export default function StockStatusPage() {
  const [search, setSearch] = useState('');

  // Case-insensitive match on article number or name
  const query = search.trim().toLowerCase();
  const visibleArticles = MOCK_ARTICLES.filter(
    (article) =>
      article.articleNumber.toLowerCase().includes(query) ||
      article.name.toLowerCase().includes(query),
  );

  return (
    <>
      <h1>Lagerstatus</h1>

      <SearchField
        id="stock-search"
        label="Sök artikel"
        value={search}
        onChange={setSearch}
        placeholder="Sök artikelnummer eller artikelnamn..."
      />

      {visibleArticles.length > 0 ? (
        <ArticleTable articles={visibleArticles} />
      ) : (
        <p role="status">Ingen artikel hittades för ”{search}”.</p>
      )}
    </>
  );
}

import ArticleTable from '../components/ArticleTable';
import { MOCK_ARTICLES } from '../api/mockArticles';

export default function StockStatusPage() {
  return (
    <>
    <h1>Lagerstatus</h1>
    <ArticleTable articles={MOCK_ARTICLES} />
    </>
  )
}

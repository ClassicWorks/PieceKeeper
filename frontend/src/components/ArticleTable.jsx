import './ArticleTable.css';

// Table of articles: number, name, unit and balance (F02)
export default function ArticleTable({ articles }) {
    return (
        <table className="article-table">
            <thead>
                <tr>
                    <th scope="col">Artikelnr</th>
                    <th scope="col">Namn</th>
                    <th scope="col">Enhet</th>
                    <th scope="col" className="article-table-number">Saldo</th>
                </tr>
            </thead>
            <tbody>
                {articles.map((article) => (
                    <tr key={article.id}>
                        <td>{article.articleNumber}</td>
                        <td>{article.name}</td>
                        <td>{article.unit}</td>
                        <td className="article-table-number">
                            {article.balance.toLocaleString('sv-SE')}
                        </td>
                    </tr>
                ))}
            </tbody>
        </table>
    )
}

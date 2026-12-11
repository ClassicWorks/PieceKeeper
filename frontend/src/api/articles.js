import { apiRequest } from './client';

// All calls from articles: pages use these instead of calling fetch directly

// List articles, optionally filtered by article number or name
export function getArticles(search = '') {
    const query = search ? `?search=${encodeURIComponent(search)}` : '';
    return apiRequest(`/api/articles${query}`);
}

// Get one article by id
export function getArticle(id) {
    return apiRequest(`/api/articles/${id}`);
}

// Create a new article (F01)
export function createArticle(article) {
    return apiRequest('/api/articles', {
        method: 'POST',
        body: JSON.stringify(article),
    });
}

// Update an existing article (F01)
export function updateArticle(id, article) {
    return apiRequest(`/api/articles/${id}`, {
        method: 'PUT',
        body: JSON.stringify(article),
    });
}
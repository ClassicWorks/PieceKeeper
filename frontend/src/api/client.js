//Base address of the API Gateway, read from frontend/.env (VITE_API_URL)
const BASE_URL = import.meta.env.VITE_API_URL;

//Error thrown when a request fails, the message is safe to show to the user
export class ApiError extends Error {
    constructor(message, status) {
        super(message);
        this.name = 'ApiError';
        this.status = status;
    }
}

// Send a request to the gateway and returns the JSON response
export async function apiRequest(path, options = {}) {
    let response;

    try {
        response = await fetch(`${BASE_URL}${path}`, {
            ...options,
            headers: { 'Content-Type': 'application/json', ...options.headers },
        });
    } catch {
        //Network error, the gateway is not running or cannot be reached
        throw new ApiError('Kunde inte nå servern. Försök igen om en stund.', 0);
    }

    if (!response.ok) {
        //Our services answer errors with { message: "..." }
        const body = await response.json().catch(() => null);
        throw new ApiError(body?.message ?? 'Något gick fel. Försök igen.', response.status);
    }

    // 204 No Content has no body to read
    if (response.status === 204) return null;

    // The server answered OK but not with valid JSON (for example an HTML error page, thank you rabbit)
    try {
        return await response.json();
    } catch {
        throw new ApiError('Servern skickade ett oväntat svar. Försök igen', response.status);
    }
}
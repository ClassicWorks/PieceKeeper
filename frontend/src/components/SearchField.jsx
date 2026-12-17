import './SearchField.css';

//Search input with a visible label, the parent component owns the value
export default function SearchField({ id, label, value, onChange, placeholder}) {
    return (
        <div className="search-field">
            <label htmlFor={id} className="search-field-label">
                {label}
            </label>
            <input 
                id={id}
                type="search"
                className="search-field-input"
                value={value}
                onChange={(event) => onChange(event.target.value)}
                placeholder={placeholder}
                autoComplete="off"
            />
        </div>
    );
}

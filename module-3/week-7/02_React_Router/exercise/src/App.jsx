import { BrowserRouter, Routes, Route, NavLink } from 'react-router-dom';

import AuthorsView from './views/AuthorsView/AuthorsView';
import BooksView from './views/BooksView/BooksView';
import AuthorDetailsView from './views/AuthorDetailsView/AuthorDetailsView';
import BookDetailsView from './views/BookDetailsView/BookDetailsView';

import styles from './App.module.css';

export default function App() {
  return (
    <BrowserRouter>
    <div className={styles.app}>
      <h1 className={styles.header}>🧭 Book Explorer</h1>

      <nav>
        <NavLink to="/authors" className={({ isActive }) => isActive ? styles.active : styles.link}>
          👩‍🏫 Authors
        </NavLink>

        <NavLink to="/books" className={({ isActive }) => isActive ? styles.active : styles.link}>
          📚 Books
        </NavLink>
      </nav>
      
      <Routes>
          <Route path="/authors" element={<AuthorsView />} />
          <Route path="/books" element={<BooksView />} />
          <Route path="/author/:authorId" element={<AuthorDetailsView />} />
          <Route path="/book/:bookId" element={<BookDetailsView />} />
        </Routes>
    </div>
    </BrowserRouter>
  );
}

import styles from './BookCard.module.css';
import { Link } from 'react-router-dom';

export default function BookCard({ book }) {
  return (
    <article className={styles.bookCard}>
      <img
        className={styles.cover}
        src={`https://teapi.netlify.app${book.coverImage}`}
        alt={`${book.title} cover`}
      />
      <section className={styles.details}>
        <h2 className={styles.title}>
          <Link to={`/book/${book.id}`} className={styles.link}>
            {book.title}
          </Link>
        </h2>  
        <p className={styles.overview}>{book.overview}</p>
      </section>
    </article>
  );
}

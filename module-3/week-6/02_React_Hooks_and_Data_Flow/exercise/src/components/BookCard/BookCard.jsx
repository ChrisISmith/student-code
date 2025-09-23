import styles from './BookCard.module.css';
import React from 'react';
import { useState } from 'react';


export default function BookCard({ book, onLike }) {
  const likeText = '🤍 Like';
  const likedText = '❤️ Liked';
  const [isLiked, setIsLiked] = useState(false);

  handleLikeClick() {
    if (isLiked) {
      setIsLiked(false);
      onLike(-1);
    }else{
      setIsLiked(true);
      onLike(1);
    }
  }

  return (
    <article className={styles.bookCard}>
      <img
        className={styles.cover}
        src={`https://teapi.netlify.app${book.cover}`}
        alt={book.title}
      />
      <section className={styles.details}>
        <h2 className={styles.title}>{book.title}</h2>
        <p className={styles.overview}>{book.overview}</p>
        <button
          className={isLiked ? styles.liked : ''}
          onClick={handleLikeClick}
          type="button"
          aria-pressed={isLiked}
        >
          {isLiked ? likedText : likeText}
        </button>
      </section>
    </article>
  );
}
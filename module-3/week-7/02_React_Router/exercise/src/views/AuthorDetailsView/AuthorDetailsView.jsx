import { useEffect, useState } from 'react';
import BookService from '../../services/BookService';
import BookCard from '../../components/BookCard/BookCard';
import AuthorCard from '../../components/AuthorCard/AuthorCard';
import { useParams } from 'react-router-dom';

import styles from './AuthorDetailsView.module.css';

export default function AuthorsView() {
  const [author, setAuthor] = useState(null);
  const [isLoading, setIsLoading] = useState(true);
  const { authorId } = useParams();

  function getPageData() {
    setIsLoading(true);
    BookService.getAuthorById(authorId)
      .then((response) => {
        setAuthor(response.data);
        setIsLoading(false);
      })
      .catch((error) => {
        const errorMessage = error.response ? error.response.data.message : error.message;
        console.error(errorMessage);
        setIsLoading(false);
      });
  }

  useEffect(() => {
    getPageData();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [authorId]);

  if (isLoading) {
    return <p>Loading...</p>;
  }

  if (!author) {
    return <p>No author data found.</p>;
  }

  return (
    <>
      <AuthorCard author={author}/>
      <p className={styles.bookCounter}>Total Books: {author.books.length}</p>
      <div>
        {author.books.map((book) => (
          <BookCard key={book.id} book={book} />
        ))}
      </div>
    </>
  );
}

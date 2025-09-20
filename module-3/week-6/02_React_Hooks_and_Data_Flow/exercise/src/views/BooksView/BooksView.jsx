import React, { useState, useEffect } from 'react';
import styles from './BooksView.module.css';
import BookCard from '../components/BookCard/BookCard'; 
import BookService from '../services/BookService';

export default function BooksView() {
  // State to hold list of books
  const [books, setBooks] = useState([]);
  // State to control loading indicator
  const [loading, setLoading] = useState(true);
  // State to track the number of liked books
  const [likedCount, setLikedCount] = useState(0);

  useEffect(() => {
    BookService.getBooks() // Fetch books when component mounts
      .then((data) => {
        setBooks(data);
      })
      .catch((error) => {
        console.error('Error fetching books:', error);
        setBooks([]); // In case of error, set to empty array
      })
      .finally(() => {
        setLoading(false);
      });
  }, []); // Empty dependency array ensures this runs once on mount

  function handleLikeChange(delta) {
    setLikedCount((prevCount) => {
      // Prevent likedCount from going below zero
      const newCount = prevCount + delta;
      return newCount < 0 ? 0 : newCount;
    });
  }

  if (loading) {    // Show loading message while fetching data
    return <p>Loading...</p>;
  }

  return (
    <>
      {loading ? (
        <p>Loading...</p>
      ) : (
        <>
          <p className={styles.totalCounter}>Total Books: {books.length}</p>
          <p className={styles.likeCounter}>Liked Books: </p>
          <div className={styles.bookList}>
            {
              books.map((book) => (
                <BookCard Key={book.id} book={book} />
              ))
            }
          </div>
        </>
      )}
    </>
  );
}

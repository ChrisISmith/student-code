import React from 'react';
import styles from './AuthorsView.module.css';
import BookService from '../../services/BookService';
import AuthorCard from '../../components/AuthorCard/AuthorCard.jsx';
import { useState } from 'react';
import { useEffect } from 'react';

export default function AuthorsView() {

  // state to hold the Authors list
  const [authors, setAuthors] = useState([]);

  // Loadin state
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    BookService.getAuthors() // Fetch authors when component mounts
      .then((response) => {
        console.log(response.data)
        setAuthors(response.data);
      })
      .catch((error) => {
        console.error('Error fetching authors:', error);
        setAuthors([]); // In case of error, set to empty array
      })
      .finally(() => {
        setLoading(false);
      });
  }, []); // Empty dependency array ensures this runs once on mount

  if (loading) {    // Show loading message while fetching data
    return <p>Loading...</p>;
  }

  return (
    <>
    <p className={styles.authorCounter}>Total Authors: {authors.length}</p>
    <div className={styles.authorList}>
      {authors.map((author) => (
        <AuthorCard key={author.id} author={author} />
      ))}
    </div>
    </>
  );
}

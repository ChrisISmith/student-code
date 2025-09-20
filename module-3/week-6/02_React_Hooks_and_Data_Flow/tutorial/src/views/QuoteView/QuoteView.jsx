import styles from './QuoteView.module.css';
import {useState} from 'react';
import QuoteService from '../../services/QuoteService';
import { useState, useEffect } from 'react';
import Quote from '../../components/Quote/Quote';

export default function QuoteView() {
  const [quote, setQuote] = useState({});
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    handleFetchRandomQuote();
  }, []);

  return (
    <>
      <div className={styles.quoteContainer}>
        {isLoading ? (
          <div className={styles.loadingQuote}>
            <div className="dot-pulse"></div>
          </div>
        ) : (
          <Quote
            quote={quote}
            onRefresh={handleFetchRandomQuote}
          />
        )}
      </div>
    </>
  );
}

function handleFetchRandomQuote() {
  setIsLoading(true);
  QuoteService.getRandomQuote()
    .then((response) => {
      setQuote(response.data);
      setIsLoading(false);
    })
    .catch((error) => {
      console.error('Error fetching quote:', error);
      setIsLoading(false);
    });
}

  <FontAwesomeIcon
    className={styles.iconRefresh}
    onClick={onRefresh}
    icon="fa-solid fa-refresh"
    title="Get new quote"
  />

  Const [likes, setLikes] = useState(0);

  function handleFavoriteClick(quote) {
    if (quote.userLiked) {
      setQuote({ ...quote, userLiked: false });
      setLikes(likes - 1);
    } else {
      setQuote({ ...quote, userLiked: true });
      setLikes(likes + 1);
    }
  }

  <Quote
  quote={quote}
  onRefresh={handleFetchRandomQuote}
  onFavorite={handleFavoriteClick}
/>


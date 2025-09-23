import React from 'react';
import MovieService from '../../services/MovieService';
import styles from'./moviesView.module.css';
import {useState} from 'react';

export default function MoviesView() {

  // assign movies data to a local variable
  const [movies, setMovies] = useState(MovieService.getMovies());

  const toggleLikeStatus = (movieId) => {
    setMovies((prevMovies) =>
      prevMovies.map((movie) =>
        movie.movieId === movieId
          ? { ...movie, userLiked: !movie.userLiked } // toggle status
          : movie
      )
    );
  };


  return (
    <>
      <header id="movie-list-header">
        <h2>Movies List</h2>
      </header>

      <div className={styles.movieContainer}>
        
            <table className={styles.tableFull}>
              <thead>
                <tr>
                  <th>Title</th>
                  <th>Release Date</th>
                  <th>Rating</th>
                  <th>Director</th>
                  <th>Liked Status</th>                  
                </tr>
              </thead>
              <tbody>
                {movies.map((movie) => (
                  <tr key={movie.movieId}>
                    <td className={styles.movieTitle}>{movie.title}</td>
                    <td>{movie.releaseDate}</td>
                    <td>{movie.rating}</td>
                    <td>{movie.director}</td>
                    <td>
                      <button className={styles.likeButton}
                      onClick={() => toggleLikeStatus(movie.movieId)}>
                      {movie.userLiked ? 'Like' : 'Unlike'}
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          
        

      </div>
    </>
  );
}

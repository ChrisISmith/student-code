import axios from 'axios';

/**
 * Get all books from the API
 * @returns {Promise} A promise that resolves with an array of book objects
 */
function getBooks() {
    return axios.get('https://teapi.netlify.app/api/books/')
        .then(response => response.data)
        .catch(error => {
            console.error('Error fetching books:', error);
            throw error;
        });
}

/**
 * Get a book by its ID
 * @param {number} id The ID of the book to retrieve
 * @returns {Promise} A promise that resolves with the book object
 */
function getBookById(id) {
    return axios.get(`https://teapi.netlify.app/api/books/${id}`)
        .then(response => response.data)
        .catch(error => {
            console.error('Error fetching movie:', error);
            throw error;
        });
}

/**
 * Get all movies from the API
 * @returns {Promise} A promise that resolves with an array of movie objects
 */
function getMovies() {
    return axios.get('https://teapi.netlify.app/api/movies')
    .then(response => response.data)
    .catch(error => {
        console.error('Error fetching books:', error);
        throw error;
    });
}

/**
 * Get a movie by its ID
 * @param {number} id The ID of the movie to retrieve
 * @returns {Promise} A promise that resolves with the movie object
 */
function getMovieById(id) {
    return axios.get(`https://teapi.netlify.app/api/movies/${id}`)
        .then(response => response.data)
        .catch(error => {
            console.error('Error fetching movie:', error);
            throw error;
        });
}


// do not modify the following line
export { getBooks, getBookById, getMovies, getMovieById };
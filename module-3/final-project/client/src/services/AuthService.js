import axios from 'axios';

export default {

  login(user) {
    console.log('hello?')
    return axios.post('/login', user)
  },

  register(user) {
    return axios.post('/register', user)
  }

}

import { BrowserRouter, Routes, Route } from 'react-router-dom';
import NavBar from './components/NavBar/NavBar';
import LoginView from './views/LoginView/LoginView';
import LogoutView from './views/LogoutView';
import RegisterView from './views/RegisterView/RegisterView';
import ProtectedRoute from './components/ProtectedRoute';

import Home from './views/Home';
import ProductDetail from './views/ProductDetail';
import AddProduct from './views/AddProduct';
import Shop from './views/Shop';

export default function App() {

  return (
    <div id="cart-app">
      <BrowserRouter>
        <NavBar />
        <main>
          <Routes>
            <Route path="/login" element={<LoginView />} />
            <Route path="/logout" element={<LogoutView />} />
            <Route path="/register" element={<RegisterView />} />

            <Route path="/" element={ <Home/> }/>
            <Route path="/product/:productId" element={ <ProtectedRoute><ProductDetail/></ProtectedRoute> }/>
            <Route path="/add" element={ <ProtectedRoute><AddProduct/></ProtectedRoute> }/>
            <Route path="/shop" element={ <ProtectedRoute><Shop/></ProtectedRoute> }/>
            

          </Routes>
        </main>
      </BrowserRouter>
    </div>
  );
}

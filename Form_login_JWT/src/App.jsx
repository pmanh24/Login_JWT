import LoginForm from "./Login";
import Profile from "./Profile";
import RegisterForm from "./Register";
import { Router, Routes, BrowserRouter ,Route} from "react-router-dom";
function App() {
  return (
    <BrowserRouter>
        <Routes>
          <Route path="/" element={<LoginForm />} />
          <Route path="/register" element={<RegisterForm />} />
          <Route path="/profile" element={<Profile />} />
        </Routes>
    </BrowserRouter>
  );
}

export default App;

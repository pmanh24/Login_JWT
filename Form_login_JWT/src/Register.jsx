import React, { useState, useEffect, useRef } from "react";
import "./Styles.css";
import axios from "./config/axiosJwt";
import { useNavigate } from "react-router-dom";

const RegisterForm = () => {
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");

  const navigate = useNavigate();


  const [errors, setErrors] = useState({
    username: "",
    email: "",
    password: "",
    confirmPassword: "",
  });

  const [showPassword, setShowPassword] = useState(false);
  const [isLoading, setIsLoading] = useState(false);
  const [isSuccess, setIsSuccess] = useState(false);

  const cardRef = useRef(null);

  /* ---------- EFFECT UI (GIỮ NGUYÊN) ---------- */
  useEffect(() => {
    const handleMouseMove = (e) => {
      if (!cardRef.current || isSuccess) return;

      const rect = cardRef.current.getBoundingClientRect();
      const x = e.clientX - rect.left;
      const y = e.clientY - rect.top;

      const centerX = rect.width / 2;
      const centerY = rect.height / 2;

      const angleX = (x - centerX) / centerX;
      const angleY = (y - centerY) / centerY;

      const shadowX = angleX * 30;
      const shadowY = angleY * 30;

      cardRef.current.style.boxShadow = `
        ${shadowX}px ${shadowY}px 60px #bec3cf,
        ${-shadowX}px ${-shadowY}px 60px #ffffff
      `;
    };

    document.addEventListener("mousemove", handleMouseMove);
    return () => document.removeEventListener("mousemove", handleMouseMove);
  }, [isSuccess]);

  /* ---------- VALIDATE ---------- */
  const validate = () => {
    let valid = true;
    const newErrors = {
      username: "",
      email: "",
      password: "",
      confirmPassword: "",
    };

    if (!username) {
      newErrors.username = "Username is required";
      valid = false;
    }

    if (!email) {
      newErrors.email = "Email is required";
      valid = false;
    }

    if (!password) {
      newErrors.password = "Password is required";
      valid = false;
    }

    if (password !== confirmPassword) {
      newErrors.confirmPassword = "Password does not match";
      valid = false;
    }

    setErrors(newErrors);
    return valid;
  };

  /* ---------- SUBMIT ---------- */
  const handleSubmit = async (e) => {
  e.preventDefault();
  if (!validate()) return;

  setIsLoading(true);

  try {
    await axios.post("/register", {
      username,
      email,
      password,
    });

    setIsSuccess(true);
    setTimeout(() => {
      navigate("/");
    }, 3000);

  } catch (err) {
    alert("Register failed");
    console.error(err);
  } finally {
    setIsLoading(false);
  }
};


  return (
    <div className="login-container">
      <div
        className={`login-card ${isSuccess ? "success-mode" : ""}`}
        ref={cardRef}
      >
        {!isSuccess ? (
          <>
            <div className="login-header">
              <div className="neu-icon">
                <div className="icon-inner">+</div>
              </div>
              <h2>Create account</h2>
              <p>Please fill in your information</p>
            </div>

            <form className="login-form" onSubmit={handleSubmit}>
              {/* USERNAME */}
              <div className={`form-group ${errors.username ? "error" : ""}`}>
                <div className="input-group neu-input">
                  <input
                    type="text"
                    value={username}
                    onChange={(e) => {
                      setUsername(e.target.value);
                      setErrors({ ...errors, username: "" });
                    }}
                    placeholder=" "
                  />
                  <label>Username</label>
                </div>
                {errors.username && (
                  <span className="error-message show">
                    {errors.username}
                  </span>
                )}
              </div>

              {/* EMAIL */}
              <div className={`form-group ${errors.email ? "error" : ""}`}>
                <div className="input-group neu-input">
                  <input
                    type="email"
                    value={email}
                    onChange={(e) => {
                      setEmail(e.target.value);
                      setErrors({ ...errors, email: "" });
                    }}
                    placeholder=" "
                  />
                  <label>Email</label>
                </div>
                {errors.email && (
                  <span className="error-message show">{errors.email}</span>
                )}
              </div>

              {/* PASSWORD */}
              <div className={`form-group ${errors.password ? "error" : ""}`}>
                <div className="input-group neu-input password-group">
                  <input
                    type={showPassword ? "text" : "password"}
                    value={password}
                    onChange={(e) => {
                      setPassword(e.target.value);
                      setErrors({ ...errors, password: "" });
                    }}
                    placeholder=" "
                  />
                  <label>Password</label>
                </div>
                {errors.password && (
                  <span className="error-message show">
                    {errors.password}
                  </span>
                )}
              </div>

              {/* CONFIRM PASSWORD */}
              <div
                className={`form-group ${
                  errors.confirmPassword ? "error" : ""
                }`}
              >
                <div className="input-group neu-input">
                  <input
                    type="password"
                    value={confirmPassword}
                    onChange={(e) => {
                      setConfirmPassword(e.target.value);
                      setErrors({ ...errors, confirmPassword: "" });
                    }}
                    placeholder=" "
                  />
                  <label>Confirm Password</label>
                </div>
                {errors.confirmPassword && (
                  <span className="error-message show">
                    {errors.confirmPassword}
                  </span>
                )}
              </div>

              <button
                type="submit"
                className={`neu-button login-btn ${isLoading ? "loading" : ""}`}
                disabled={isLoading}
              >
                {isLoading ? "Creating..." : "Register"}
              </button>
            </form>
          </>
        ) : (
          <div
            className="success-message show"
            style={{ textAlign: "center", padding: "40px 0" }}
          >
            <div className="success-icon neu-icon">✓</div>
            <h3>Register success</h3>
            <p>You can login now</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default RegisterForm;

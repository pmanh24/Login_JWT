import React, { useEffect, useRef, useState } from "react";
import "./Styles.css";
import axios from "./config/axiosJwt";

const Profile = () => {
  const [profile, setProfile] = useState(null);
  const [isLoading, setIsLoading] = useState(true);

  const cardRef = useRef(null);

  /* ---------- EFFECT UI (GIỮ NGUYÊN PHONG CÁCH) ---------- */
  useEffect(() => {
    const handleMouseMove = (e) => {
      if (!cardRef.current) return;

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
  }, []);


  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const res = await axios.get("/user/profile");
        console.log(res);
        
        setProfile(res.data);
      } catch (err) {
        console.error(err);
        alert("Cannot load profile");
      } finally {
        setIsLoading(false);
      }
    };

    fetchProfile();
  }, []);

  return (
    <div className="login-container">
      <div className="login-card" ref={cardRef}>
        <div className="login-header">
          <div className="neu-icon">
            <div className="icon-inner">
              <svg
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                strokeWidth="2"
              >
                <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2" />
                <circle cx="12" cy="7" r="4" />
              </svg>
            </div>
          </div>
          <h2>My Profile</h2>
          <p>Personal information</p>
        </div>

        {isLoading ? (
          <p style={{ textAlign: "center" }}>Loading...</p>
        ) : (
          <div className="login-form">
            <ProfileItem label="Username" value={profile.fullname} />
            <ProfileItem label="Email" value={profile.email} />
            <ProfileItem label="Role" value={profile.image} />
          </div>
        )}
      </div>
    </div>
  );
};

const ProfileItem = ({ label, value }) => (
  <div className="form-group">
    <div className="input-group neu-input">
      <input type="text" value={value || ""} disabled />
      <label>{label}</label>
    </div>
  </div>
);

export default Profile;

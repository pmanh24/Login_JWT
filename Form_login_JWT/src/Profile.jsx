import { Link } from "react-router-dom";
import axios from "./config/axiosJwt";

import { useState, useEffect } from "react";

export default function Profile() {
  const [isEditing, setIsEditing] = useState(false);

  const [profile, setProfile] = useState({
    fullname: "",
    email: "",
    image: "",
  });

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const res = await axios.get("/user/profile");
        console.log(res.data.email);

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

  const handleChange = (e) => {
    const { name, value } = e.target;
    setProfile((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSave = async () => {
  try {
    const payload = {
      fullname: profile.fullname,
      email: profile.email,
      image: profile.image,
    };

    const res = await axios.put("/user/profile/update", payload);

    setProfile(res.data); 
    setIsEditing(false);
    alert("Update profile success");
  } catch (err) {
    console.error(err);
    alert("Update failed");
  }
};

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-100 to-slate-200 flex items-center justify-center px-4">
      <div className="w-full max-w-lg bg-white rounded-2xl shadow-xl p-8">
        <div className="flex items-center gap-4 mb-8">
          <img
            src="https://i.pravatar.cc/150?img=12"
            alt="avatar"
            className="w-20 h-20 rounded-full shadow-md object-cover"
          />

          <div className="flex-1">
            <h2 className="text-xl font-semibold text-gray-800">
              {profile?.fullname}
            </h2>
            <p className="text-sm text-gray-500">{profile?.email}</p>
          </div>

          {!isEditing ? (
            <button
              onClick={() => setIsEditing(true)}
              className="px-4 py-2 text-sm rounded-lg bg-blue-600 text-white hover:bg-blue-700 transition"
            >
              Edit
            </button>
          ) : (
            <button
              onClick={handleSave}
              className="px-4 py-2 text-sm rounded-lg bg-green-600 text-white hover:bg-green-700 transition"
            >
              Save
            </button>
          )}
          <Link to={"/"}> <button className="px-2 py-1 text-sm rounded-lg bg-blue-600 text-white hover:bg-blue-500 transition"
           >Back to Login</button></Link>
        </div>

        <div className="space-y-5">
          <div>
            <label className="block text-xs font-medium text-gray-500 mb-1">
              FULL NAME
            </label>
            <input
              name="fullname"
              value={profile?.fullname}
              onChange={handleChange}
              disabled={!isEditing}
              className={inputStyle(isEditing)}
            />
          </div>

          <div>
            <label className="block text-xs font-medium text-gray-500 mb-1">
              EMAIL
            </label>
            <input
              name="email"
              value={profile?.email}
              onChange={handleChange}
              disabled={!isEditing}
              className={inputStyle(isEditing)}
            />
          </div>

          <div>
            <label className="block text-xs font-medium text-gray-500 mb-1">
              Link image avatar
            </label>
            <input
              name="image"
              value={profile?.image}
              onChange={handleChange}
              disabled={!isEditing}
              className={inputStyle(isEditing)}
            />
          </div>
        </div>
      </div>
    </div>
  );
}

const inputStyle = (isEditing) =>
  `
  w-full rounded-lg border px-3 py-2 text-sm
  ${
    isEditing
      ? "bg-white border-gray-300 focus:outline-none focus:ring-2 focus:ring-blue-500"
      : "bg-gray-100 border-gray-200 text-gray-600 cursor-not-allowed"
  }
  `;

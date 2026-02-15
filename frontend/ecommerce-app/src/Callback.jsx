import { useEffect } from "react";
import { userManager } from "./utils/authService";

export default function Callback() {
  useEffect(() => {
    userManager.signinRedirectCallback().then(() => {
      window.location.href = "/";
    });
  }, []);

  return <div>Signing you in...</div>;
}

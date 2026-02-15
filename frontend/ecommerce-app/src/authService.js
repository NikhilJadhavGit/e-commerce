import { UserManager } from "oidc-client-ts";
import { authConfig } from "./authConfig";

export const userManager = new UserManager(authConfig);

export const login = () => userManager.signinRedirect();
export const logout = () => userManager.signoutRedirect();
export const getUser = () => userManager.getUser();

export const authConfig = {
  authority: "http://localhost:8085/realms/ecommerce",

  client_id: "ecommerce-frontend",

  redirect_uri: "http://localhost:5173/callback",

  response_type: "code",

  scope: "openid profile email roles",

  automaticSilentRenew: true,
  loadUserInfo: true,
};

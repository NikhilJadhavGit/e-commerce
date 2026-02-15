const required = (value, name) => {
  if (!value) throw new Error(`${name} not configured`);
  return value;
};

export const authConfig = {
  authority: required(import.meta.env.VITE_AUTH_AUTHORITY, "AUTH_AUTHORITY"),
  client_id: required(import.meta.env.VITE_AUTH_CLIENT_ID, "AUTH_CLIENT_ID"),
  redirect_uri: required(import.meta.env.VITE_AUTH_REDIRECT_URI, "AUTH_REDIRECT_URI"),
  response_type: "code",
  scope: required(import.meta.env.VITE_AUTH_SCOPE, "AUTH_SCOPE"),
};
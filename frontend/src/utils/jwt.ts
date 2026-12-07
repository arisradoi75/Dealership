type JwtPayload = {
  role?: { authority: string }[];
};

export function isAdminToken(token: string): boolean {
  try {
    const payloadPart = token.split(".")[1];
    const base64 = payloadPart.replace(/-/g, "+").replace(/_/g, "/");
    const payload: JwtPayload = JSON.parse(atob(base64));

    return payload.role?.some((role) => role.authority === "ADMIN") ?? false;
  } catch {
    return false;
  }
}

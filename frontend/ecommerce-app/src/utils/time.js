import dayjs from "dayjs";
import relativeTime from "dayjs/plugin/relativeTime";
export function formatRelativeTime(timestamp) {
  const now = new Date();
  const created = new Date(timestamp);

  const diffMs = now - created;

  const minutes = Math.floor(diffMs / (1000 * 60));
  const hours = Math.floor(diffMs / (1000 * 60 * 60));
  const days = Math.floor(diffMs / (1000 * 60 * 60 * 24));

  if (minutes < 1) return "Placed just now";
  if (minutes < 60) return `Placed ${minutes} minute${minutes > 1 ? "s" : ""} ago`;
  if (hours < 24) return `Placed ${hours} hour${hours > 1 ? "s" : ""} ago`;
  if (days === 1) return "Placed yesterday";
  if (days < 7) return `Placed ${days} days ago`;

  return `Placed on ${created.toLocaleDateString()}`;
}

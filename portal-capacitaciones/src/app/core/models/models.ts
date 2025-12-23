export type Course = {
  id?: number;
  title: string;
  description?: string;
  module: string;
  badgeUrl?: string;
};

export type AuthResponse = {
  token: string;
  id: number; username: string;
  role: string
};

export type UserProgress = {
  id?: number;
  userId: number;
  courseId: number;
  status: string;
  completedDate?: string;
  courseTitle?: string;
  courseModule?: string;
  courseDescription?: string;
  badgeUrl?: string;
};

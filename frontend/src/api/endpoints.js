import api from "./axiosInstance";

export const authApi = {
  login: (email, password) => api.post("/auth/login", { email, password }),
  register: (payload) => api.post("/auth/register", payload),
  refresh: (refreshToken) => api.post("/auth/refresh", { refreshToken }),
};

export const adminApi = {
  listStudents: (page = 0, size = 10) => api.get(`/admin/students?page=${page}&size=${size}`),
  createStudent: (payload) => api.post("/admin/students", payload),
  updateStudent: (id, payload) => api.put(`/admin/students/${id}`, payload),
  deleteStudent: (id) => api.delete(`/admin/students/${id}`),

  listFaculty: () => api.get("/admin/faculty"),
  createFaculty: (payload) => api.post("/admin/faculty", payload),
  updateFaculty: (id, payload) => api.put(`/admin/faculty/${id}`, payload),
  deleteFaculty: (id) => api.delete(`/admin/faculty/${id}`),

  listDepartments: () => api.get("/admin/departments"),
  createDepartment: (payload) => api.post("/admin/departments", payload),
};

export const studentApi = {
  getMyProfile: () => api.get("/students/me"),
};

export const facultyApi = {
  getMyProfile: () => api.get("/faculty/me"),
};

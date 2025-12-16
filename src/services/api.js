import axios from 'axios';
import { Platform } from 'react-native';

// Use 10.0.2.2 for Android Emulator, localhost for iOS Simulator
// For physical device, use your machine's LAN IP (e.g., http://192.168.1.X:8080)
const BASE_URL = Platform.select({
    android: 'http://10.0.2.2:8080/api',
    ios: 'http://localhost:8080/api',
    default: 'http://localhost:8080/api',
});

const api = axios.create({
    baseURL: BASE_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

export const reportService = {
    // Submit a new report
    submitReport: async (reportData) => {
        try {
            const response = await api.post('/report/submit', reportData);
            return response.data;
        } catch (error) {
            console.error('Error submitting report:', error);
            throw error;
        }
    },

    // Get pending reports
    getPendingReports: async () => {
        try {
            const response = await api.get('/report/pending');
            return response.data;
        } catch (error) {
            console.error('Error fetching pending reports:', error);
            throw error;
        }
    },

    // Get report by ID
    getReportById: async (id) => {
        try {
            const response = await api.get(`/report/${id}`);
            return response.data;
        } catch (error) {
            console.error(`Error fetching report ${id}:`, error);
            throw error;
        }
    },

    // Update report status
    updateStatus: async (id, status) => {
        try {
            const response = await api.put(`/report/${id}/status`, null, {
                params: { status }
            });
            return response.data;
        } catch (error) {
            console.error(`Error updating status for report ${id}:`, error);
            throw error;
        }
    },

    // Delete report
    deleteReport: async (id) => {
        try {
            await api.delete(`/report/${id}`);
        } catch (error) {
            console.error(`Error deleting report ${id}:`, error);
            throw error;
        }
    }
};

export default api;

import React, { useState } from 'react';
import { View, Alert } from 'react-native';
import ReportForm from '../components/ReportForm';
import { reportService } from '../services/api';
import { globalStyles } from '../styles/globalStyles';

const CreateReportScreen = ({ navigation }) => {
    const [isSubmitting, setIsSubmitting] = useState(false);

    const handleSubmit = async (reportData) => {
        setIsSubmitting(true);
        try {
            await reportService.submitReport(reportData);
            Alert.alert(
                'Success',
                'Report submitted successfully!',
                [{ text: 'OK', onPress: () => navigation.goBack() }]
            );
        } catch (error) {
            Alert.alert('Error', 'Failed to submit report. Please try again.');
        } finally {
            setIsSubmitting(false);
        }
    };

    return (
        <View style={globalStyles.container}>
            <ReportForm onSubmit={handleSubmit} isSubmitting={isSubmitting} />
        </View>
    );
};

export default CreateReportScreen;

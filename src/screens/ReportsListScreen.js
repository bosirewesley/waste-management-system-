import React, { useState, useEffect, useCallback } from 'react';
import { View, FlatList, RefreshControl, Text, StyleSheet } from 'react-native';
import { useFocusEffect } from '@react-navigation/native';
import { reportService } from '../services/api';
import ReportCard from '../components/ReportCard';
import LoadingSpinner from '../components/LoadingSpinner';
import CustomMapView from '../components/MapView';
import { globalStyles, colors } from '../styles/globalStyles';

const ReportsListScreen = ({ navigation }) => {
    const [reports, setReports] = useState([]);
    const [loading, setLoading] = useState(true);
    const [refreshing, setRefreshing] = useState(false);

    const fetchReports = async () => {
        try {
            const data = await reportService.getPendingReports();
            setReports(data);
        } catch (error) {
            // Error handled in service
        } finally {
            setLoading(false);
            setRefreshing(false);
        }
    };

    useFocusEffect(
        useCallback(() => {
            fetchReports();
        }, [])
    );

    const onRefresh = () => {
        setRefreshing(true);
        fetchReports();
    };

    if (loading) {
        return <LoadingSpinner />;
    }

    return (
        <View style={globalStyles.container}>
            <FlatList
                data={reports}
                keyExtractor={(item) => item.id.toString()}
                renderItem={({ item }) => (
                    <ReportCard 
                        report={item} 
                        onPress={() => {
                            // Navigate to details if needed, or show alert
                            // navigation.navigate('ReportDetails', { reportId: item.id });
                        }} 
                    />
                )}
                ListHeaderComponent={
                    <>
                        <Text style={globalStyles.title}>Pending Reports</Text>
                        {reports.length > 0 && (
                            <CustomMapView 
                                reports={reports} 
                                onMarkerPress={(report) => {
                                    // Handle marker press
                                }}
                            />
                        )}
                    </>
                }
                ListEmptyComponent={
                    <View style={styles.emptyContainer}>
                        <Text style={styles.emptyText}>No pending reports found.</Text>
                    </View>
                }
                refreshControl={
                    <RefreshControl refreshing={refreshing} onRefresh={onRefresh} />
                }
            />
        </View>
    );
};

const styles = StyleSheet.create({
    emptyContainer: {
        padding: 20,
        alignItems: 'center',
    },
    emptyText: {
        color: colors.textLight,
        fontSize: 16,
    },
});

export default ReportsListScreen;

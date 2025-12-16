import React from 'react';
import { View, Text, TouchableOpacity, StyleSheet, ImageBackground } from 'react-native';
import { colors, globalStyles } from '../styles/globalStyles';
import { SafeAreaView } from 'react-native-safe-area-context';

const HomeScreen = ({ navigation }) => {
    return (
        <SafeAreaView style={styles.container}>
            <View style={styles.header}>
                <Text style={styles.title}>Waste Management</Text>
                <Text style={styles.subtitle}>Keep our community clean</Text>
            </View>

            <View style={styles.menuContainer}>
                <TouchableOpacity 
                    style={[styles.menuItem, { backgroundColor: colors.primary }]}
                    onPress={() => navigation.navigate('CreateReport')}
                >
                    <Text style={styles.menuText}>📸 Report Waste</Text>
                    <Text style={styles.menuSubtext}>Submit a new report</Text>
                </TouchableOpacity>

                <TouchableOpacity 
                    style={[styles.menuItem, { backgroundColor: colors.secondary }]}
                    onPress={() => navigation.navigate('ReportsList')}
                >
                    <Text style={styles.menuText}>📋 View Reports</Text>
                    <Text style={styles.menuSubtext}>See pending issues</Text>
                </TouchableOpacity>
            </View>
        </SafeAreaView>
    );
};

const styles = StyleSheet.create({
    container: {
        flex: 1,
        backgroundColor: colors.background,
        padding: 20,
    },
    header: {
        marginTop: 40,
        marginBottom: 60,
        alignItems: 'center',
    },
    title: {
        fontSize: 32,
        fontWeight: 'bold',
        color: colors.primary,
        marginBottom: 10,
    },
    subtitle: {
        fontSize: 18,
        color: colors.textLight,
    },
    menuContainer: {
        flex: 1,
        justifyContent: 'center',
    },
    menuItem: {
        padding: 30,
        borderRadius: 16,
        marginBottom: 20,
        alignItems: 'center',
        elevation: 4,
        shadowColor: '#000',
        shadowOffset: { width: 0, height: 2 },
        shadowOpacity: 0.2,
        shadowRadius: 4,
    },
    menuText: {
        fontSize: 24,
        fontWeight: 'bold',
        color: colors.white,
        marginBottom: 8,
    },
    menuSubtext: {
        fontSize: 16,
        color: 'rgba(255, 255, 255, 0.9)',
    },
});

export default HomeScreen;

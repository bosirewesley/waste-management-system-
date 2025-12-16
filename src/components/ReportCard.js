import React from 'react';
import { View, Text, Image, StyleSheet, TouchableOpacity } from 'react-native';
import { colors, globalStyles } from '../styles/globalStyles';

const ReportCard = ({ report, onPress }) => {
    return (
        <TouchableOpacity style={globalStyles.card} onPress={onPress}>
            {report.imageUrl ? (
                <Image 
                    source={{ uri: report.imageUrl }} 
                    style={styles.image} 
                    resizeMode="cover"
                />
            ) : (
                <View style={[styles.image, styles.placeholder]}>
                    <Text style={styles.placeholderText}>No Image</Text>
                </View>
            )}
            
            <View style={styles.content}>
                <View style={styles.header}>
                    <Text style={styles.status(report.status)}>{report.status || 'PENDING'}</Text>
                    <Text style={styles.date}>{new Date(report.createdAt || Date.now()).toLocaleDateString()}</Text>
                </View>
                
                <Text style={styles.description} numberOfLines={2}>
                    {report.description}
                </Text>
                
                <Text style={styles.address} numberOfLines={1}>
                    📍 {report.address || 'Unknown Location'}
                </Text>
            </View>
        </TouchableOpacity>
    );
};

const styles = StyleSheet.create({
    image: {
        width: '100%',
        height: 150,
        borderRadius: 8,
        marginBottom: 12,
    },
    placeholder: {
        backgroundColor: colors.border,
        justifyContent: 'center',
        alignItems: 'center',
    },
    placeholderText: {
        color: colors.textLight,
    },
    content: {
        flex: 1,
    },
    header: {
        flexDirection: 'row',
        justifyContent: 'space-between',
        marginBottom: 8,
    },
    status: (status) => ({
        color: status === 'RESOLVED' ? colors.primary : '#F57C00', // Orange for pending
        fontWeight: 'bold',
        fontSize: 12,
        textTransform: 'uppercase',
    }),
    date: {
        color: colors.textLight,
        fontSize: 12,
    },
    description: {
        fontSize: 16,
        fontWeight: '600',
        color: colors.text,
        marginBottom: 8,
    },
    address: {
        fontSize: 14,
        color: colors.textLight,
    },
});

export default ReportCard;

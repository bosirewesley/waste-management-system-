import React from 'react';
import { View, StyleSheet, Dimensions } from 'react-native';
import MapView, { Marker } from 'react-native-maps';

const CustomMapView = ({ reports, onMarkerPress }) => {
    // Default to Nairobi coordinates if no reports
    const initialRegion = {
        latitude: -1.2921,
        longitude: 36.8219,
        latitudeDelta: 0.0922,
        longitudeDelta: 0.0421,
    };

    return (
        <View style={styles.container}>
            <MapView
                style={styles.map}
                initialRegion={initialRegion}
                showsUserLocation={true}
            >
                {reports.map((report) => (
                    <Marker
                        key={report.id}
                        coordinate={{
                            latitude: report.latitude,
                            longitude: report.longitude,
                        }}
                        title={report.description}
                        description={report.address}
                        onCalloutPress={() => onMarkerPress(report)}
                    />
                ))}
            </MapView>
        </View>
    );
};

const styles = StyleSheet.create({
    container: {
        height: 300,
        width: '100%',
        borderRadius: 12,
        overflow: 'hidden',
        marginBottom: 16,
    },
    map: {
        width: '100%',
        height: '100%',
    },
});

export default CustomMapView;

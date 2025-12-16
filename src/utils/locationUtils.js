import * as Location from 'expo-location';

export const getCurrentLocation = async () => {
    try {
        let { status } = await Location.requestForegroundPermissionsAsync();
        if (status !== 'granted') {
            throw new Error('Permission to access location was denied');
        }

        let location = await Location.getCurrentPositionAsync({
            accuracy: Location.Accuracy.High,
        });

        return {
            latitude: location.coords.latitude,
            longitude: location.coords.longitude,
        };
    } catch (error) {
        console.error('Error getting location:', error);
        throw error;
    }
};

export const getAddressFromCoordinates = async (latitude, longitude) => {
    try {
        let response = await Location.reverseGeocodeAsync({
            latitude,
            longitude
        });

        if (response && response.length > 0) {
            const item = response[0];
            // Construct a readable address
            const addressParts = [
                item.street,
                item.city,
                item.region,
                item.country
            ].filter(Boolean);
            
            return addressParts.join(', ');
        }
        return 'Unknown Location';
    } catch (error) {
        console.error('Error reverse geocoding:', error);
        return 'Location unavailable';
    }
};

import React, { useState } from 'react';
import { View, TextInput, Text, TouchableOpacity, Image, ScrollView, StyleSheet, Alert } from 'react-native';
import { colors, globalStyles } from '../styles/globalStyles';
import { pickImageFromGallery, takePhoto } from '../utils/imageUtils';
import { getCurrentLocation, getAddressFromCoordinates } from '../utils/locationUtils';

const ReportForm = ({ onSubmit, isSubmitting }) => {
    const [description, setDescription] = useState('');
    const [userName, setUserName] = useState('');
    const [userEmail, setUserEmail] = useState('');
    const [userPhone, setUserPhone] = useState('');
    const [image, setImage] = useState(null);
    const [location, setLocation] = useState(null);
    const [address, setAddress] = useState('');
    const [loadingLocation, setLoadingLocation] = useState(false);

    const handleLocation = async () => {
        setLoadingLocation(true);
        try {
            const coords = await getCurrentLocation();
            setLocation(coords);
            const addr = await getAddressFromCoordinates(coords.latitude, coords.longitude);
            setAddress(addr);
        } catch (error) {
            Alert.alert('Error', 'Could not fetch location. Please enable permissions.');
        } finally {
            setLoadingLocation(false);
        }
    };

    const handleImagePick = async () => {
        Alert.alert(
            'Upload Photo',
            'Choose an option',
            [
                { text: 'Camera', onPress: async () => {
                    const result = await takePhoto();
                    if (result) setImage(result);
                }},
                { text: 'Gallery', onPress: async () => {
                    const result = await pickImageFromGallery();
                    if (result) setImage(result);
                }},
                { text: 'Cancel', style: 'cancel' }
            ]
        );
    };

    const handleSubmit = () => {
        if (!description || !image || !location || !userName || !userEmail) {
            Alert.alert('Missing Fields', 'Please fill all required fields and add a photo/location.');
            return;
        }

        const reportData = {
            description,
            imageUrl: image.uri, // In a real app, upload image first and get URL, or send base64
            latitude: location.latitude,
            longitude: location.longitude,
            address,
            userName,
            userEmail,
            userPhone,
            county: 'Nairobi', // Default or fetch from address
            ward: 'Westlands' // Default or fetch
        };

        onSubmit(reportData);
    };

    return (
        <ScrollView style={styles.container}>
            <Text style={globalStyles.subtitle}>Report Details</Text>
            
            <TextInput
                style={[globalStyles.input, styles.textArea]}
                placeholder="Describe the waste issue..."
                multiline
                numberOfLines={4}
                value={description}
                onChangeText={setDescription}
            />

            <Text style={globalStyles.subtitle}>Photo Evidence</Text>
            <TouchableOpacity style={styles.imageContainer} onPress={handleImagePick}>
                {image ? (
                    <Image source={{ uri: image.uri }} style={styles.previewImage} />
                ) : (
                    <View style={styles.placeholder}>
                        <Text style={styles.placeholderText}>Tap to add photo</Text>
                    </View>
                )}
            </TouchableOpacity>

            <Text style={globalStyles.subtitle}>Location</Text>
            <TouchableOpacity 
                style={[globalStyles.button, styles.locationButton]} 
                onPress={handleLocation}
                disabled={loadingLocation}
            >
                <Text style={globalStyles.buttonText}>
                    {loadingLocation ? 'Getting Location...' : '📍 Get Current Location'}
                </Text>
            </TouchableOpacity>
            {address ? <Text style={styles.locationText}>{address}</Text> : null}

            <Text style={globalStyles.subtitle}>Contact Info</Text>
            <TextInput
                style={globalStyles.input}
                placeholder="Your Name"
                value={userName}
                onChangeText={setUserName}
            />
            <TextInput
                style={globalStyles.input}
                placeholder="Email Address"
                keyboardType="email-address"
                autoCapitalize="none"
                value={userEmail}
                onChangeText={setUserEmail}
            />
            <TextInput
                style={globalStyles.input}
                placeholder="Phone Number (Optional)"
                keyboardType="phone-pad"
                value={userPhone}
                onChangeText={setUserPhone}
            />

            <TouchableOpacity 
                style={[globalStyles.button, isSubmitting && styles.disabledButton]} 
                onPress={handleSubmit}
                disabled={isSubmitting}
            >
                <Text style={globalStyles.buttonText}>
                    {isSubmitting ? 'Submitting...' : 'Submit Report'}
                </Text>
            </TouchableOpacity>
        </ScrollView>
    );
};

const styles = StyleSheet.create({
    container: {
        padding: 0,
    },
    textArea: {
        height: 100,
        textAlignVertical: 'top',
    },
    imageContainer: {
        height: 200,
        marginBottom: 16,
        borderRadius: 8,
        overflow: 'hidden',
        borderWidth: 1,
        borderColor: colors.border,
    },
    previewImage: {
        width: '100%',
        height: '100%',
    },
    placeholder: {
        flex: 1,
        backgroundColor: '#EEE',
        justifyContent: 'center',
        alignItems: 'center',
    },
    placeholderText: {
        color: colors.textLight,
    },
    locationButton: {
        backgroundColor: colors.secondary,
        marginBottom: 8,
    },
    locationText: {
        marginBottom: 16,
        color: colors.text,
        fontStyle: 'italic',
    },
    disabledButton: {
        opacity: 0.7,
    },
});

export default ReportForm;

import * as ImagePicker from 'expo-image-picker';

export const pickImageFromGallery = async () => {
    try {
        const result = await ImagePicker.launchImageLibraryAsync({
            mediaTypes: ImagePicker.MediaTypeOptions.Images,
            allowsEditing: true,
            aspect: [4, 3],
            quality: 0.5, // Compress image
            base64: true, // We might need base64 if backend expects it or we upload it
        });

        if (!result.canceled) {
            return result.assets[0];
        }
        return null;
    } catch (error) {
        console.error('Error picking image:', error);
        throw error;
    }
};

export const takePhoto = async () => {
    try {
        const result = await ImagePicker.launchCameraAsync({
            allowsEditing: true,
            aspect: [4, 3],
            quality: 0.5,
            base64: true,
        });

        if (!result.canceled) {
            return result.assets[0];
        }
        return null;
    } catch (error) {
        console.error('Error taking photo:', error);
        throw error;
    }
};

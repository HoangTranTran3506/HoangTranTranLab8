// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506;

import android.Manifest;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SettingsFragment extends Fragment {
    private ImageView imageView;
    private final ActivityResultLauncher<String> requestPermission =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    showToast(getString(R.string.permission_allowed_please_pick_random_image));
                    pickRandomImage();
                } else {
                    int apiLevel = Build.VERSION.SDK_INT;
                    String apiMessage = apiLevel >= 33 ? getString(R.string.api_33_or_higher) : getString(R.string.api_32_or_lower);
                    showToast(getString(R.string.permission_denied1) + apiMessage + getString(R.string.api_level) + apiLevel);

                    if (!shouldShowRequestPermissionRationale(getPermission())) {
                        showAppSettingsDialog();
                    }
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);
        Button button = view.findViewById(R.id.hoa_btnAccessPhotos);
        imageView = view.findViewById(R.id.hoa_imgDisplay);
        button.setOnClickListener(v -> checkPermission());
        return view;
    }

    private void checkPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), getPermission())
                == PackageManager.PERMISSION_GRANTED) {
            pickRandomImage();
        } else {
            requestPermission.launch(getPermission());
        }
    }

    private String getPermission() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ? Manifest.permission.READ_MEDIA_IMAGES : Manifest.permission.READ_EXTERNAL_STORAGE;
    }

    private void pickRandomImage() {
        ContentResolver contentResolver = requireContext().getContentResolver();
        Uri imageCollection = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        String[] projection = {MediaStore.Images.Media._ID};
        List<Uri> imageUris = new ArrayList<>();
        try (Cursor cursor = contentResolver.query(imageCollection, projection, null, null, null)) {
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    long id = cursor.getLong(cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID));
                    Uri uri = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, String.valueOf(id));
                    imageUris.add(uri);
                }
            }
        }

        if (!imageUris.isEmpty()) {
            Random random = new Random();
            Uri randomImageUri = imageUris.get(random.nextInt(imageUris.size()));
            imageView.setImageURI(randomImageUri);
        } else {
            showToast(getString(R.string.no_images_found));
        }
    }

    private void showToast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }

    private void showAppSettingsDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.permission_required)
                .setIcon(R.drawable.alert)
                .setMessage(R.string.this_app_need_permission)
                .setPositiveButton(R.string.open_settings, (dialog, which) -> {
                    Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    Uri uri = Uri.fromParts(getString(R.string.package1), requireContext().getPackageName(), null);
                    intent.setData(uri);
                    startActivity(intent);
                })
                .setNegativeButton(getString(R.string.cancel), null)
                .show();
    }
}

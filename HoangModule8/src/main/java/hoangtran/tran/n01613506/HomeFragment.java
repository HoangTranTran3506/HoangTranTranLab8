// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.google.android.material.snackbar.Snackbar;

public class HomeFragment extends Fragment {
    private int clickCount = 0;
    private int currentImageIndex = 0;
    private final int[] images = {R.drawable.cake,
            R.drawable.bee,
            R.drawable.kite,
            R.drawable.rainbow};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        ImageView imageView = view.findViewById(R.id.hoa_imageView);

        Button button = view.findViewById(R.id.hoa_button);
        button.setOnClickListener(v -> {
            clickCount++;
            currentImageIndex = (currentImageIndex + 1) % images.length;
            imageView.setImageResource(images[currentImageIndex]);
            Snackbar.make(view, getString(R.string.clicks) + clickCount, Snackbar.LENGTH_SHORT).show();
        });
        return view;
    }
}

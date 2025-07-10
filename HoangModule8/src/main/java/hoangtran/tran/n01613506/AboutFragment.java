// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
public class AboutFragment extends Fragment {
    private static int counter = 0;
    private TextView dataTextView;

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_about, container, false);
        dataTextView = view.findViewById(R.id.hoa_dataTextView);
        ToggleButton orientationToggle = view.findViewById(R.id.hoa_orientationToggle);

        counter++;
        showCounterToast();

        displaySharedPreferenceData();

        orientationToggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
            } else {
                getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR);
            }
        });

        return view;
    }
    private void showCounterToast() {
        Toast.makeText(requireContext(), getString(R.string.counter1) + counter + getString(R.string.name), Toast.LENGTH_SHORT).show();
    }

    private void displaySharedPreferenceData() {
        SharedPreferences sharedPreferences = requireContext().getSharedPreferences(getString(R.string.userdata), Context.MODE_PRIVATE);
        boolean checkboxChecked = sharedPreferences.getBoolean(getString(R.string.checkbox1), false);
        String email = sharedPreferences.getString(getString(R.string.email2), null);
        int id = sharedPreferences.getInt(getString(R.string.id2), -1);

        if (email != null && id != -1) {
            String data = getString(R.string.checkbox_checked) + checkboxChecked + getString(R.string.email3) + email + getString(R.string.id3) + id;
            dataTextView.setText(data);
        } else {
            dataTextView.setText(getString(R.string.no_data));
        }
    }

}

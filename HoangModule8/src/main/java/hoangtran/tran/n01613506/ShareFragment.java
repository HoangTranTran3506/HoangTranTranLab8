// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.snackbar.Snackbar;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShareFragment extends Fragment {
    private CheckBox checkBox;
    private EditText emailEditText;
    private EditText idEditText;
    private SharedPreferences sharedPreferences;

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_share, container, false);

        checkBox = view.findViewById(R.id.hoa_share_checkbox);
        emailEditText = view.findViewById(R.id.hoa_email_edittext);
        idEditText = view.findViewById(R.id.hoa_id_edittext);
        ImageButton shareButton = view.findViewById(R.id.hoa_share_button);

        sharedPreferences = requireContext().getSharedPreferences(getString(R.string.userdata), Context.MODE_PRIVATE);

        showAlertDialog();

        shareButton.setOnClickListener(v -> validateAndSaveData());

        return view;
    }

    private void showAlertDialog() {
        SimpleDateFormat sdf = new SimpleDateFormat(getString(R.string.hh_mm_ss_a), Locale.US);
        sdf.setTimeZone(java.util.TimeZone.getTimeZone(getString(R.string.gmt)));
        String currentTime = sdf.format(new Date());

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setIcon(R.drawable.ball)
                .setTitle(R.string.full_name)
                .setMessage(getString(R.string.current_date_and_time) + currentTime + getString(R.string.in_gmt))
                .setPositiveButton(R.string.ok, (d, which) -> d.dismiss())
                .setCancelable(false)
                .create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.parseColor(getString(R.string.light_green))));
        }
        dialog.show();
    }

    private void validateAndSaveData() {
        String email = emailEditText.getText().toString().trim();
        String id = idEditText.getText().toString().trim();
        boolean isChecked = checkBox.isChecked(); // This checks the checkbox state

        if (!isValidEmail(email)) {
            emailEditText.setError(getString(R.string.invalid_email_format));
            emailEditText.requestFocus();
            return;
        }

        if (id.length() < 6) {
            idEditText.setError(getString(R.string.enter_at_least_6_digits));
            idEditText.requestFocus();
            return;
        }

        saveData(checkBox.isChecked(), email, Integer.parseInt(id));
        clearFields();

        String snackbarMessage = getString(R.string.checkbox) + isChecked + getString(R.string.email1) + email + getString(R.string.id1) + id;
        Snackbar.make(requireView(), snackbarMessage, Snackbar.LENGTH_INDEFINITE)
                .setAction(R.string.dismiss, v -> {
                })
                .show();
    }

    private boolean isValidEmail(String email) {
        String regex = getString(R.string.a_za_z0_9_a_za_z0_9_com);
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private void saveData(boolean checked, String email, int id) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(getString(R.string.checkbox1), checked);
        editor.putString(getString(R.string.email2), email);
        editor.putInt(getString(R.string.id2), id);
        editor.apply();
    }

    private void clearFields() {
        checkBox.setChecked(false);
        emailEditText.getText().clear();
        idEditText.getText().clear();
    }


}

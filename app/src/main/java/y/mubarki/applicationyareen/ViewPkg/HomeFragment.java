package y.mubarki.applicationyareen.ViewPkg;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import y.mubarki.applicationyareen.R;

public class HomeFragment extends Fragment {

    private static final String ARG_USER_NAME = "userName";
    private TextView tvWelcomeUser;
    private Button btnAddNewTask2;

    public HomeFragment() {
        // Required empty public constructor
    }

    public static HomeFragment newInstance(String userName) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USER_NAME, userName);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvWelcomeUser = view.findViewById(R.id.tvWelcomeUser);
        btnAddNewTask2 = view.findViewById(R.id.btnAddNewTask2);

        if (getArguments() != null) {
            String userName = getArguments().getString(ARG_USER_NAME);
            if (userName != null && !userName.isEmpty() && tvWelcomeUser != null) {
                tvWelcomeUser.setText("مرحباً بك، " + userName + " ✨");
            }
        }

        if (btnAddNewTask2 != null) {
            btnAddNewTask2.setOnClickListener(v -> {
                Intent intent = new Intent(requireActivity(), YourTravelActivity.class);
                startActivity(intent);
            });
        }
    }
}

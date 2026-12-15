package net.kdt.pojavlaunch;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.movtery.zalithlauncher.R;
import com.movtery.zalithlauncher.event.single.LaunchGameEvent;
import com.movtery.zalithlauncher.feature.version.Version;
import com.movtery.zalithlauncher.feature.version.VersionsManager;
import com.movtery.zalithlauncher.feature.customprofilepath.ProfilePathHome;
import com.movtery.zalithlauncher.ui.fragment.ModsFragment;
import com.movtery.zalithlauncher.ui.fragment.VersionsListFragment;
import com.movtery.zalithlauncher.ui.fragment.BaseFragment;
import com.movtery.zalithlauncher.utils.ZHTools;

import org.greenrobot.eventbus.EventBus;

import java.io.File;

public class AnarchyProfileFragment extends BaseFragment {
    public static final String TAG = "LiteDirtAnarchyProfileFragment";
    private static final String PREFS = "litedirt_anarchy_profile";

    private EditText serverName;
    private EditText serverHost;
    private EditText serverPort;
    private TextView status;

    public AnarchyProfileFragment() {
        super(R.layout.fragment_anarchy);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        serverName = view.findViewById(R.id.anarchy_server_name);
        serverHost = view.findViewById(R.id.anarchy_server_host);
        serverPort = view.findViewById(R.id.anarchy_server_port);
        status = view.findViewById(R.id.anarchy_status);

        SharedPreferences preferences = requireContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        serverName.setText(preferences.getString("name", ""));
        serverHost.setText(preferences.getString("host", ""));
        serverPort.setText(preferences.getString("port", "25565"));

        view.findViewById(R.id.anarchy_save).setOnClickListener(v -> saveAddress());
        view.findViewById(R.id.anarchy_copy).setOnClickListener(v -> copyAddress());
        view.findViewById(R.id.anarchy_versions).setOnClickListener(v ->
                ZHTools.swapFragmentWithAnim(this, VersionsListFragment.class, VersionsListFragment.TAG, null));
        view.findViewById(R.id.anarchy_mods).setOnClickListener(v -> openProfileMods());
        view.findViewById(R.id.anarchy_play).setOnClickListener(v -> playProfile());
    }

    private void saveAddress() {
        String host = serverHost.getText().toString().trim();
        String portText = serverPort.getText().toString().trim();
        int port;
        try {
            port = Integer.parseInt(portText.isEmpty() ? "25565" : portText);
        } catch (NumberFormatException exception) {
            status.setText("Enter a valid server port from 1 to 65535.");
            return;
        }
        if (host.isEmpty() || host.length() > 253 || host.matches(".*\\s+.*") || port < 1 || port > 65535) {
            status.setText("Enter a server address and a valid port from 1 to 65535.");
            return;
        }

        requireContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString("name", serverName.getText().toString().trim())
                .putString("host", host)
                .putString("port", String.valueOf(port))
                .apply();
        serverHost.setText(host);
        serverPort.setText(String.valueOf(port));
        status.setText("Saved on this device. Copy it into Multiplayer when the game opens.");
    }

    private void copyAddress() {
        String host = serverHost.getText().toString().trim();
        String port = serverPort.getText().toString().trim();
        int portNumber;
        try {
            portNumber = Integer.parseInt(port.isEmpty() ? "25565" : port);
        } catch (NumberFormatException exception) {
            status.setText("Enter a valid server port from 1 to 65535.");
            return;
        }
        if (host.isEmpty() || host.length() > 253 || host.matches(".*\\s+.*") || portNumber < 1 || portNumber > 65535) {
            status.setText("Enter a valid server address and port before copying.");
            return;
        }
        String endpoint = portNumber == 25565 ? host : host + ":" + portNumber;
        ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(ClipData.newPlainText("Anarchy server address", endpoint));
        Toast.makeText(requireContext(), "Address copied. Add it in Multiplayer.", Toast.LENGTH_SHORT).show();
    }

    private void openProfileMods() {
        Version version = VersionsManager.INSTANCE.getCurrentVersion();
        File gameDirectory = version == null
                ? new File(ProfilePathHome.getGameHome())
                : version.getGameDir();
        File modsDirectory = new File(gameDirectory, "mods");
        if (!modsDirectory.isDirectory() && !modsDirectory.mkdirs()) {
            status.setText("Could not create the selected profile's mods folder.");
            return;
        }
        Bundle arguments = new Bundle();
        arguments.putString(ModsFragment.BUNDLE_ROOT_PATH, modsDirectory.getAbsolutePath());
        ZHTools.swapFragmentWithAnim(this, ModsFragment.class, ModsFragment.TAG, arguments);
    }

    private void playProfile() {
        if (VersionsManager.INSTANCE.getCurrentVersion() == null) {
            status.setText("Install or select a game version before launching this profile.");
            ZHTools.swapFragmentWithAnim(this, VersionsListFragment.class, VersionsListFragment.TAG, null);
            return;
        }
        EventBus.getDefault().post(new LaunchGameEvent());
    }
}

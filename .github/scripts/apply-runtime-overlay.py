#!/usr/bin/env python3

import re
import shutil
import sys
from pathlib import Path


def replace_once(text: str, old: str, new: str, description: str) -> str:
    count = text.count(old)
    if count != 1:
        raise SystemExit(f"Expected exactly one {description}, found {count}")
    return text.replace(old, new, 1)


def write_replacements(path: Path, replacements: list[tuple[str, str, str]]) -> None:
    text = path.read_text()
    for old, new, description in replacements:
        text = replace_once(text, old, new, description)
    path.write_text(text)


def main() -> None:
    if len(sys.argv) != 2:
        raise SystemExit("Usage: apply-runtime-overlay.py <zalith-source-directory>")

    source = Path(sys.argv[1]).resolve()
    module = source / "ZalithLauncher"
    layout = module / "src/main/res/layout/activity_launcher.xml"
    if not (module / "libs/ltw-release.aar").is_file():
        raise SystemExit("Mojo LTW AAR must be installed in ZalithLauncher/libs before applying the overlay")

    rail = """    <LinearLayout
        android:id="@+id/navigation_rail"
        android:layout_width="160dp"
        android:layout_height="match_parent"
        android:background="@drawable/litedirt_rail_glass"
        android:elevation="6dp"
        android:orientation="vertical"
        android:paddingHorizontal="10dp"
        android:paddingTop="16dp"
        android:paddingBottom="12dp">

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:gravity="center_vertical"
            android:paddingHorizontal="8dp"
            android:paddingBottom="18dp"
            android:text="LiteDirtLauncher"
            android:textColor="#FFFFFFFF"
            android:textSize="16sp"
            android:textStyle="bold" />

        <TextView
            android:id="@+id/nav_home"
            style="@style/LiteDirtNavigationItem"
            android:drawableStart="@drawable/litedirt_nav_home"
            android:text="@string/litedirt_nav_home" />

        <TextView
            android:id="@+id/nav_anarchy"
            style="@style/LiteDirtNavigationItem"
            android:drawableStart="@drawable/litedirt_nav_anarchy"
            android:text="@string/litedirt_nav_anarchy" />

        <TextView
            android:id="@+id/nav_versions"
            style="@style/LiteDirtNavigationItem"
            android:drawableStart="@drawable/litedirt_nav_versions"
            android:text="@string/litedirt_nav_versions" />

        <TextView
            android:id="@+id/nav_mods"
            style="@style/LiteDirtNavigationItem"
            android:drawableStart="@drawable/litedirt_nav_mods"
            android:text="@string/litedirt_nav_mods" />

        <TextView
            android:id="@+id/nav_accounts"
            style="@style/LiteDirtNavigationItem"
            android:drawableStart="@drawable/litedirt_nav_accounts"
            android:text="@string/litedirt_nav_accounts" />

        <TextView
            android:id="@+id/nav_settings"
            style="@style/LiteDirtNavigationItem"
            android:drawableStart="@drawable/litedirt_nav_settings"
            android:text="@string/litedirt_nav_settings" />

        <View
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:layout_weight="1" />

        <TextView
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:paddingHorizontal="8dp"
            android:text="Minecraft Java Edition"
            android:textColor="#FFACBAC8"
            android:textSize="10sp" />
    </LinearLayout>

"""
    write_replacements(
        layout,
        [
            (
                '    <androidx.constraintlayout.widget.ConstraintLayout\n'
                '        android:id="@+id/top_layout"\n'
                '        android:layout_width="match_parent"',
                rail
                + '    <androidx.constraintlayout.widget.ConstraintLayout\n'
                '        android:id="@+id/top_layout"\n'
                '        android:layout_width="0dp"',
                "launcher top bar",
            ),
            (
                '        android:background="@color/background_menu_top"',
                '        android:background="@drawable/litedirt_top_glass"',
                "custom top bar background",
            ),
            (
                '        app:layout_constraintTop_toTopOf="parent">\n\n'
                '        <com.movtery.zalithlauncher.ui.view.AnimTextView',
                '        app:layout_constraintStart_toEndOf="@id/navigation_rail"\n'
                '        app:layout_constraintEnd_toEndOf="parent"\n'
                '        app:layout_constraintTop_toTopOf="parent">\n\n'
                '        <com.movtery.zalithlauncher.ui.view.AnimTextView',
                "launcher top bar constraints",
            ),
            (
                '        android:id="@+id/container_fragment"\n'
                '        android:layout_width="match_parent"',
                '        android:id="@+id/container_fragment"\n'
                '        android:layout_width="0dp"',
                "main fragment container width",
            ),
            (
                '        app:layout_constraintEnd_toEndOf="parent"\n'
                '        app:layout_constraintTop_toBottomOf="@id/top_layout" />',
                '        app:layout_constraintStart_toEndOf="@id/navigation_rail"\n'
                '        app:layout_constraintEnd_toEndOf="parent"\n'
                '        app:layout_constraintTop_toBottomOf="@id/top_layout" />',
                "main fragment container constraints",
            ),
            (
                '        android:id="@+id/shadowView"\n'
                '        android:layout_width="match_parent"',
                '        android:id="@+id/shadowView"\n'
                '        android:layout_width="0dp"',
                "top shadow width",
            ),
            (
                '        android:background="@drawable/shadow_gradient_down"\n'
                '        app:layout_constraintTop_toBottomOf="@id/top_layout" />',
                '        android:background="@drawable/shadow_gradient_down"\n'
                '        app:layout_constraintStart_toEndOf="@id/navigation_rail"\n'
                '        app:layout_constraintEnd_toEndOf="parent"\n'
                '        app:layout_constraintTop_toBottomOf="@id/top_layout" />',
                "top shadow constraints",
            ),
            (
                '        android:id="@+id/progress_layout"\n'
                '        android:layout_width="match_parent"',
                '        android:id="@+id/progress_layout"\n'
                '        android:layout_width="0dp"',
                "progress bar width",
            ),
            (
                '        app:layout_constraintEnd_toEndOf="parent" />',
                '        app:layout_constraintStart_toEndOf="@id/navigation_rail"\n'
                '        app:layout_constraintEnd_toEndOf="parent" />',
                "progress bar constraints",
            ),
            (
                '        app:layout_constraintEnd_toEndOf="parent"\n'
                '        app:layout_constraintStart_toStartOf="parent" />\n\n'
                '    <com.kdt.mcgui.ProgressLayout',
                '        app:layout_constraintEnd_toEndOf="parent"\n'
                '        app:layout_constraintStart_toEndOf="@id/navigation_rail" />\n\n'
                '    <com.kdt.mcgui.ProgressLayout',
                "progress shadow constraints",
            ),
        ],
    )

    strings = module / "src/main/res/values/litedirt_navigation.xml"
    strings.write_text(
        """<resources>
    <string name="litedirt_nav_home">Home</string>
    <string name="litedirt_nav_anarchy">Anarchy</string>
    <string name="litedirt_nav_versions">Versions</string>
    <string name="litedirt_nav_mods">Mods &amp; Shaders</string>
    <string name="litedirt_nav_accounts">Accounts</string>
    <string name="litedirt_nav_settings">Settings</string>
    <string name="litedirt_mods_directory_error">Could not create mods folder: %1$s</string>
</resources>
"""
    )
    styles = module / "src/main/res/values/litedirt_navigation_styles.xml"
    styles.write_text(
        """<resources>
    <style name="LiteDirtNavigationItem">
        <item name="android:layout_width">match_parent</item>
        <item name="android:layout_height">wrap_content</item>
        <item name="android:layout_marginVertical">3dp</item>
        <item name="android:background">@drawable/litedirt_navigation_item</item>
        <item name="android:clickable">true</item>
        <item name="android:drawablePadding">10dp</item>
        <item name="android:drawableTint">#FFEAF3F4</item>
        <item name="android:focusable">true</item>
        <item name="android:gravity">center_vertical</item>
        <item name="android:minHeight">44dp</item>
        <item name="android:paddingHorizontal">10dp</item>
        <item name="android:paddingVertical">10dp</item>
        <item name="android:textColor">#FFD5E1E4</item>
        <item name="android:textSize">13sp</item>
    </style>
</resources>
"""
    )
    drawable = module / "src/main/res/drawable/litedirt_navigation_item.xml"
    drawable.write_text(
        """<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:state_selected="true">
        <shape android:shape="rectangle">
            <corners android:radius="12dp" />
            <solid android:color="#FF29434C" />
            <stroke android:width="1dp" android:color="#FF64C2B3" />
        </shape>
    </item>
    <item>
        <shape android:shape="rectangle">
            <corners android:radius="12dp" />
            <solid android:color="#00202B38" />
        </shape>
    </item>
</selector>
"""
    )

    repository = Path(__file__).resolve().parents[2]
    runtime_ui = repository / ".github/runtime-ui"
    resources = module / "src/main/res"
    shutil.copyfile(runtime_ui / "activity_launcher.xml", resources / "layout/activity_launcher.xml")
    shutil.copyfile(runtime_ui / "fragment_launcher.xml", resources / "layout/fragment_launcher.xml")
    shutil.copyfile(runtime_ui / "fragment_anarchy.xml", resources / "layout/fragment_anarchy.xml")
    for screen in ("versions_list", "mods", "account", "settings"):
        shutil.copyfile(
            runtime_ui / f"fragment_{screen}.xml",
            resources / f"layout/fragment_{screen}.xml",
        )
    shutil.copyfile(
        runtime_ui / "AnarchyProfileFragment.java",
        module / "src/main/java/net/kdt/pojavlaunch/AnarchyProfileFragment.java",
    )
    for asset in runtime_ui.glob("*.xml"):
        if asset.name.startswith("litedirt_") or asset.name == "background_card.xml":
            shutil.copyfile(asset, resources / "drawable" / asset.name)

    original_icon = repository / "app/src/main/res"
    for relative in (
        "drawable/litedirt_launcher_mark.xml",
        "mipmap-anydpi-v26/ic_launcher.xml",
        "mipmap-anydpi-v26/ic_launcher_round.xml",
        "values/colors.xml",
    ):
        destination = module / "src/main/res" / relative
        destination.parent.mkdir(parents=True, exist_ok=True)
        if relative == "values/colors.xml":
            color = (original_icon / relative).read_text()
            write_replacements(
                destination,
                [
                    (
                        "</resources>",
                        '    <color name="launcher_icon_background">#10151E</color>\n</resources>',
                        "launcher icon background color insertion",
                    ),
                ],
            ) if destination.exists() else destination.write_text(color)
            if destination.exists() and "launcher_icon_background" not in destination.read_text():
                destination.write_text(destination.read_text().replace("</resources>", '    <color name="launcher_icon_background">#10151E</color>\\n</resources>'))
        else:
            shutil.copyfile(original_icon / relative, destination)

    colors = resources / "values/colors.xml"
    color_overrides = {
        "black_or_white": "#FFEAF3F4",
        "background_app": "#FF101820",
        "background_overlay": "#E5202B38",
        "background_status_bar": "#FF101820",
        "background_menu_top": "#FF1E5962",
        "background_menu_element": "#FF24404A",
        "background_ripple_effect": "#FF64C2B3",
        "button_background": "#FF24404A",
        "button_background_selected": "#FF35616A",
        "dialog_background": "#FF1B2A33",
        "menu_bar": "#FF15232D",
        "menu_bar_text": "#FFEAF3F4",
        "menu_overlay": "#E5202B38",
        "menu_progress": "#FF64C2B3",
        "background_item": "#33202B38",
        "background_item_selected": "#665A9BB0",
        "background_item_disabled": "#339A5656",
        "background_sponsor_intermediate": "#665F503A",
        "background_sponsor_advanced": "#665F3936",
        "edit_box_fill": "#FF1A2932",
        "edit_box_fill_selected": "#FF253E47",
        "mod_category_fill": "#8064C2B3",
        "text_background_fill": "#33202B38",
        "settings_category": "#FF64C2B3",
        "icon_color": "#FFEAF3F4",
        "primary_text": "#FFEAF3F4",
        "launcher_icon_background": "#FF101820",
    }
    color_text = colors.read_text()
    for name, value in color_overrides.items():
        color_text, count = re.subn(
            rf'(<color name="{re.escape(name)}">)[^<]*(</color>)',
            rf"\g<1>{value}\g<2>",
            color_text,
            count=1,
        )
        if count != 1:
            raise SystemExit(f"Expected one color resource named {name}, found {count}")
    colors.write_text(color_text)

    manifest = module / "src/main/AndroidManifest.xml"
    write_replacements(
        manifest,
        [
            (
                '        <meta-data\n'
                '            android:name="android.max_aspect"',
                '        <meta-data android:name="zalithRendererPlugin" android:value="true" />\n'
                '        <meta-data android:name="renderer" android:value="opengles3_ltw:libltw.so:libEGL.so" />\n'
                '        <meta-data android:name="des" android:value="OpenLTW (Mojo)" />\n'
                '        <meta-data android:name="pojavEnv" android:value="LIBGL_ES=3:LIBGL_NOERROR=1" />\n'
                '        <meta-data\n'
                '            android:name="android.max_aspect"',
                "bundled Mojo LTW renderer metadata",
            ),
        ],
    )

    gradle_properties = module / "gradle.properties"
    write_replacements(
        gradle_properties,
        [
            ("launcher_name=ZalithLauncher", "launcher_name=LiteDirtLauncher", "launcher display name"),
            ("launcher_app_name=Zalith Launcher", "launcher_app_name=LiteDirtLauncher", "launcher app name"),
            ("launcher_version_code=141400", "launcher_version_code=141405", "launcher upgrade version code"),
            ("launcher_version_name=1.4.1.4", "launcher_version_name=1.0.4", "launcher release version"),
        ],
    )

    plugin_loader = module / "src/main/java/com/movtery/zalithlauncher/plugins/PluginLoader.kt"
    write_replacements(
        plugin_loader,
        [
            (
                "import com.movtery.zalithlauncher.utils.path.PathManager",
                "import net.kdt.pojavlaunch.utils.JREUtils\nimport com.movtery.zalithlauncher.utils.path.PathManager",
                "LTW GLES capability import",
            ),
            (
                "            RendererPluginManager.parseApkPlugin(context, applicationInfo)",
                "            if (applicationInfo.packageName != context.packageName || JREUtils.getDetectedVersion() >= 3) {\n"
                "                RendererPluginManager.parseApkPlugin(context, applicationInfo)\n"
                "            }",
                "only expose bundled LTW on GLES 3 devices",
            ),
        ],
    )

    activity = module / "src/main/java/net/kdt/pojavlaunch/LauncherActivity.java"
    write_replacements(
        activity,
        [
            (
                "import com.movtery.zalithlauncher.ui.fragment.DownloadFragment;",
                "import com.movtery.zalithlauncher.ui.fragment.DownloadFragment;\n"
                "import com.movtery.zalithlauncher.ui.fragment.ModsFragment;\n"
                "import com.movtery.zalithlauncher.ui.fragment.VersionsListFragment;\n"
                "import com.movtery.zalithlauncher.feature.customprofilepath.ProfilePathHome;",
                "runtime destination imports",
            ),
            (
                "                mSettingsButtonWrapper.setButtonType(ButtonType.SETTINGS);",
                "                mSettingsButtonWrapper.setButtonType(ButtonType.SETTINGS);\n"
                "                updateNavigationSelection(f);",
                "home navigation selection lifecycle hook",
            ),
            (
                "                mSettingsButtonWrapper.setButtonType(ButtonType.HOME);",
                "                mSettingsButtonWrapper.setButtonType(ButtonType.HOME);\n"
                "                updateNavigationSelection(f);",
                "navigation selection lifecycle hook",
            ),
            (
                "        mSettingsButtonWrapper = new SettingsButtonWrapper(binding.settingButton);",
                "        mSettingsButtonWrapper = new SettingsButtonWrapper(binding.settingButton);\n"
                "        binding.navHome.setOnClickListener(v -> navigateTo(MainMenuFragment.class, MainMenuFragment.TAG));\n"
                "        binding.navAnarchy.setOnClickListener(v -> navigateTo(AnarchyProfileFragment.class, AnarchyProfileFragment.TAG));\n"
                "        binding.navVersions.setOnClickListener(v -> navigateTo(VersionsListFragment.class, VersionsListFragment.TAG));\n"
                "        binding.navMods.setOnClickListener(v -> openMods());\n"
                "        binding.navAccounts.setOnClickListener(v -> navigateTo(AccountFragment.class, AccountFragment.TAG));\n"
                "        binding.navSettings.setOnClickListener(v -> navigateTo(SettingsFragment.class, SettingsFragment.TAG));\n"
                "        updateNavigationSelection(getCurrentFragment());",
                "persistent launcher navigation listeners",
            ),
            (
                "    private void processViews() {",
                "    private void openMods() {\n"
                "        Fragment current = getCurrentFragment();\n"
                "        if (current == null || current instanceof ModsFragment) return;\n"
                "        Version version = VersionsManager.INSTANCE.getCurrentVersion();\n"
                "        File gameDirectory = version == null ? new File(ProfilePathHome.Companion.getGameHome()) : version.getGameDir();\n"
                "        File modsDirectory = new File(gameDirectory, \"mods\");\n"
                "        if (!modsDirectory.isDirectory() && !modsDirectory.mkdirs()) {\n"
                "            Toast.makeText(this, getString(R.string.litedirt_mods_directory_error, modsDirectory.getAbsolutePath()), Toast.LENGTH_LONG).show();\n"
                "            return;\n"
                "        }\n"
                "        Bundle arguments = new Bundle();\n"
                "        arguments.putString(ModsFragment.BUNDLE_ROOT_PATH, modsDirectory.getAbsolutePath());\n"
                "        ZHTools.swapFragmentWithAnim(current, ModsFragment.class, ModsFragment.TAG, arguments);\n"
                "    }\n"
                "\n"
                "    private void navigateTo(Class<? extends Fragment> fragmentClass, String fragmentTag) {\n"
                "        Fragment current = getCurrentFragment();\n"
                "        if (current == null || fragmentClass.isInstance(current)) return;\n"
                "        if (fragmentClass == MainMenuFragment.class) {\n"
                "            Tools.backToMainMenu(this);\n"
                "        } else {\n"
                "            ZHTools.swapFragmentWithAnim(current, fragmentClass, fragmentTag, null);\n"
                "        }\n"
                "    }\n"
                "\n"
                "    private void updateNavigationSelection(Fragment fragment) {\n"
                "        if (binding == null || fragment == null) return;\n"
                "        binding.navHome.setSelected(fragment instanceof MainMenuFragment);\n"
                "        binding.navAnarchy.setSelected(fragment instanceof AnarchyProfileFragment);\n"
                "        binding.navVersions.setSelected(fragment instanceof VersionsListFragment);\n"
                "        binding.navMods.setSelected(fragment instanceof ModsFragment);\n"
                "        binding.navAccounts.setSelected(fragment instanceof AccountFragment);\n"
                "        binding.navSettings.setSelected(fragment instanceof SettingsFragment);\n"
                "    }\n"
                "\n"
                "    private void processViews() {",
                "runtime destination navigation methods",
            ),
        ],
    )

    main_menu = module / "src/main/java/net/kdt/pojavlaunch/fragments/MainMenuFragment.java"
    write_replacements(
        main_menu,
        [
            (
                "import com.movtery.zalithlauncher.InfoCenter;\n",
                "",
                "upstream About label import",
            ),
            (
                "import com.movtery.zalithlauncher.ui.fragment.AboutFragment;\n",
                "",
                "upstream About fragment import",
            ),
            (
                '        binding.aboutText.setText(InfoCenter.replaceName(requireActivity(), R.string.about_tab));\n'
                '        binding.aboutButton.setOnClickListener(v -> ZHTools.swapFragmentWithAnim(this, AboutFragment.class, AboutFragment.TAG, null));',
                '        binding.aboutText.setText("About LiteDirtLauncher");\n'
                '        binding.aboutButton.setOnClickListener(v -> new android.app.AlertDialog.Builder(requireContext())\n'
                '                .setTitle("About LiteDirtLauncher")\n'
                '                .setMessage("An independent Android launcher for Minecraft: Java Edition. This runtime incorporates GPL-3.0 and LGPL-3.0 open-source components. Source and license notices: github.com/litedirt67/litedirtlauncher67.")\n'
                '                .setPositiveButton(android.R.string.ok, null)\n'
                '                .show());',
                "independent LiteDirt About dialog",
            ),
        ],
    )


if __name__ == "__main__":
    main()

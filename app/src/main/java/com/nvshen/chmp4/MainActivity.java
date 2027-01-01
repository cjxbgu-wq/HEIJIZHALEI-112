package com.nvshen.chmp4;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Minimal, readable source reconstruction of the no-license virtual camera:
 * select a local video, let root stage/start the patched native CHMP4 chain,
 * and stop/clean it afterwards.  No network permission is requested.
 */
public final class MainActivity extends Activity {
    private static final int REQUEST_VIDEO = 4101;

    private final String[] filterLabels = {
            "无画面变换", "水平镜像", "垂直镜像", "旋转 90°", "旋转 270°", "旋转 180°"
    };
    private final String[] filterValues = {
            "none", ",hflip", ",vflip", ",transpose=1", ",transpose=2", ",hflip,vflip"
    };

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private RootShell rootShell;
    private File stageDirectory;
    private File videoFile;
    private boolean busy;

    private TextView statusView;
    private TextView videoView;
    private TextView logView;
    private EditText suPathView;
    private Button pickButton;
    private Button startButton;
    private Button stopButton;
    private Button detectButton;
    private Button savePathButton;
    private Spinner filterSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rootShell = new RootShell(this);
        stageDirectory = new File(getCacheDir(), "chmp4");
        videoFile = new File(stageDirectory, "input.mp4");

        setContentView(buildContent());
        suPathView.setText(RootShell.getManualPath(this));
        detectRoot();
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }

    private View buildContent() {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int padding = dp(18);
        content.setPadding(padding, padding, padding, padding);

        TextView title = new TextView(this);
        title.setText("离线虚拟相机");
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        content.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("精简源码版 · 仅使用本地视频 · 无卡密服务器 · 无网络权限");
        subtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        subtitle.setPadding(0, dp(4), 0, dp(12));
        content.addView(subtitle);

        statusView = new TextView(this);
        statusView.setText("就绪");
        statusView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        statusView.setPadding(0, dp(4), 0, dp(10));
        content.addView(statusView);

        content.addView(sectionLabel("Root / su 路径"));
        suPathView = new EditText(this);
        suPathView.setHint("留空自动检测；可填 su 文件或所在目录");
        suPathView.setSingleLine(true);
        suPathView.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        content.addView(suPathView, matchWrap());

        LinearLayout rootButtons = new LinearLayout(this);
        rootButtons.setOrientation(LinearLayout.HORIZONTAL);
        detectButton = makeButton("检测 Root", view -> detectRoot());
        savePathButton = makeButton("保存路径并重试", view -> saveManualPath());
        rootButtons.addView(detectButton, weightWrap());
        rootButtons.addView(savePathButton, weightWrap());
        content.addView(rootButtons, matchWrap());

        content.addView(sectionLabel("视频源"));
        videoView = new TextView(this);
        videoView.setText("尚未选择视频");
        videoView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        content.addView(videoView, matchWrap());
        pickButton = makeButton("选择本地视频", view -> openVideoPicker());
        content.addView(pickButton, matchWrap());

        content.addView(sectionLabel("画面变换"));
        filterSpinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, filterLabels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        filterSpinner.setAdapter(adapter);
        content.addView(filterSpinner, matchWrap());

        content.addView(sectionLabel("控制"));
        LinearLayout controlButtons = new LinearLayout(this);
        controlButtons.setOrientation(LinearLayout.HORIZONTAL);
        startButton = makeButton("启动虚拟相机", view -> startVirtualCamera());
        stopButton = makeButton("停止并清理", view -> stopAndClean());
        controlButtons.addView(startButton, weightWrap());
        controlButtons.addView(stopButton, weightWrap());
        content.addView(controlButtons, matchWrap());

        content.addView(sectionLabel("日志"));
        logView = new TextView(this);
        logView.setText("");
        logView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        logView.setTypeface(Typeface.MONOSPACE);
        logView.setTextIsSelectable(true);
        logView.setGravity(Gravity.START);
        logView.setPadding(dp(8), dp(8), dp(8), dp(8));
        logView.setMinLines(8);
        content.addView(logView, matchWrap());

        scrollView.addView(content, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final int basePadding = padding;
        content.setOnApplyWindowInsetsListener((view, insets) -> {
            view.setPadding(
                    basePadding,
                    basePadding + insets.getSystemWindowInsetTop(),
                    basePadding,
                    basePadding + insets.getSystemWindowInsetBottom());
            return insets;
        });
        return scrollView;
    }

    private TextView sectionLabel(String text) {
        TextView label = new TextView(this);
        label.setText(text);
        label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        label.setTypeface(Typeface.DEFAULT_BOLD);
        label.setPadding(0, dp(14), 0, dp(4));
        return label;
    }

    private Button makeButton(String label, View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setOnClickListener(listener);
        return button;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private LinearLayout.LayoutParams weightWrap() {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        params.setMargins(dp(2), dp(2), dp(2), dp(2));
        return params;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void setBusy(boolean value, String status) {
        busy = value;
        statusView.setText(status);
        pickButton.setEnabled(!value);
        startButton.setEnabled(!value);
        stopButton.setEnabled(!value);
        detectButton.setEnabled(!value);
        savePathButton.setEnabled(!value);
        suPathView.setEnabled(!value);
        filterSpinner.setEnabled(!value);
    }

    private void appendLog(String message) {
        logView.append(message + "\n");
        CharSequence current = logView.getText();
        if (current.length() > 48_000) {
            logView.setText(current.subSequence(current.length() - 40_000, current.length()));
        }
    }

    private void detectRoot() {
        if (busy) {
            return;
        }
        setBusy(true, "正在检测 Root；若出现授权窗口请在手机上允许（最多约 60 秒）");
        appendLog("开始检测 Root 可用路径...");
        executor.execute(() -> {
            String path = rootShell.findAndValidate();
            String errors = rootShell.lastErrors();
            mainHandler.post(() -> {
                setBusy(false, path != null ? "Root 可用：" + path : "未获得 Root，请授权或手动填写 su 路径");
                if (path != null) {
                    appendLog("Root 可用: " + path);
                } else {
                    appendLog("Root 检测失败:\n" + errors);
                }
            });
        });
    }

    private void saveManualPath() {
        if (busy) {
            return;
        }
        String value = suPathView.getText().toString().trim();
        RootShell.setManualPath(this, value);
        rootShell = new RootShell(this);
        appendLog(value.isEmpty() ? "已清空手动 su 路径，改为自动检测" : "已保存 su 路径: " + value);
        detectRoot();
    }

    private void openVideoPicker() {
        if (busy) {
            return;
        }
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("video/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try {
            startActivityForResult(intent, REQUEST_VIDEO);
        } catch (Exception e) {
            appendLog("无法打开文件选择器: " + e);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQUEST_VIDEO || resultCode != RESULT_OK) {
            return;
        }
        Uri uri = data == null ? null : data.getData();
        if (uri == null) {
            appendLog("没有选择视频");
            return;
        }
        setBusy(true, "正在把视频复制到应用缓存...");
        executor.execute(() -> {
            try {
                VcamController.copyUri(this, uri, videoFile);
                long mb = Math.max(1L, videoFile.length() / (1024L * 1024L));
                mainHandler.post(() -> {
                    setBusy(false, "视频已就绪");
                    videoView.setText("input.mp4  ·  " + mb + " MB");
                    appendLog("视频已复制到 " + videoFile.getAbsolutePath());
                });
            } catch (Exception e) {
                fail("复制视频失败", e);
            }
        });
    }

    private void startVirtualCamera() {
        if (busy) {
            return;
        }
        if (!videoFile.isFile() || videoFile.length() == 0L) {
            appendLog("请先选择本地视频");
            return;
        }
        String filter = filterValues[Math.max(0, filterSpinner.getSelectedItemPosition())];
        setBusy(true, "正在准备资产并启动...");
        executor.execute(() -> {
            try {
                VcamController.stage(this);
                String su = rootShell.ensureRoot();
                if (su == null) {
                    fail("启动失败：没有可用的 Root", null);
                    return;
                }
                String output = rootShell.run(
                        VcamController.startCommand(stageDirectory, videoFile, filter));
                mainHandler.post(() -> {
                    setBusy(false, "启动命令已经执行，请查看日志");
                    appendLog("---- vcam start ----\n" + output);
                });
            } catch (Exception e) {
                fail("启动失败", e);
            }
        });
    }

    private void stopAndClean() {
        if (busy) {
            return;
        }
        setBusy(true, "正在停止并清理 Root 侧文件...");
        executor.execute(() -> {
            try {
                if (!new File(stageDirectory, "vcam.sh").isFile()) {
                    VcamController.stage(this);
                }
                String su = rootShell.ensureRoot();
                if (su == null) {
                    fail("停止失败：没有可用的 Root", null);
                    return;
                }
                String output = rootShell.run(VcamController.stopCommand(stageDirectory));
                VcamController.deleteTree(stageDirectory);
                mainHandler.post(() -> {
                    setBusy(false, "已停止并清理");
                    videoView.setText("尚未选择视频");
                    appendLog("---- vcam stop ----\n" + output);
                    appendLog("已删除应用缓存中的资产与视频副本");
                });
            } catch (Exception e) {
                fail("停止/清理失败", e);
            }
        });
    }

    private void fail(String prefix, Exception error) {
        String detail = error == null ? "" : "\n" + error.getClass().getSimpleName() + ": " + error.getMessage();
        mainHandler.post(() -> {
            setBusy(false, prefix);
            if (error == null) {
                appendLog(prefix + "\n" + rootShell.lastErrors());
            } else {
                appendLog(prefix + detail);
                appendLog("Root 检测/调用信息:\n" + rootShell.lastErrors());
            }
        });
    }
}

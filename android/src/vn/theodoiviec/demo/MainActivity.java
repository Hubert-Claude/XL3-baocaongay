package vn.theodoiviec.demo;

import android.app.Activity;
import android.content.ClipData;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/** Vỏ WebView cho theo-doi-viec.html (đóng gói trong assets, chạy không cần mạng). */
public class MainActivity extends Activity {
    // Địa chỉ ảo cố định để IndexedDB có "origin" ổn định; không có yêu cầu nào ra mạng.
    private static final String HOST = "app.theodoiviec.invalid";
    private static final int PICK = 1;

    private WebView web;
    private ValueCallback<Uri[]> fileCallback;
    private Uri cameraUri;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(false);

        web.addJavascriptInterface(new Bridge(), "AndroidBridge");
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest req) {
                if (!HOST.equals(req.getUrl().getHost())) return null;
                try {
                    return new WebResourceResponse("text/html", "utf-8", getAssets().open("index.html"));
                } catch (IOException e) {
                    return null;
                }
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return !HOST.equals(Uri.parse(url).getHost()); // không rời khỏi app
            }
        });
        // WebChromeClient cũng bật hộp thoại confirm() mặc định
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> cb, FileChooserParams params) {
                return pickFiles(cb, params);
            }
        });
        web.loadUrl("https://" + HOST + "/index.html");
    }

    private boolean pickFiles(ValueCallback<Uri[]> cb, WebChromeClient.FileChooserParams params) {
        if (fileCallback != null) fileCallback.onReceiveValue(null);
        fileCallback = cb;
        cameraUri = null;

        StringBuilder accept = new StringBuilder();
        for (String a : params.getAcceptTypes()) accept.append(a);
        boolean images = accept.toString().startsWith("image");

        Intent get = new Intent(Intent.ACTION_GET_CONTENT);
        get.addCategory(Intent.CATEGORY_OPENABLE);
        get.setType(images ? "image/*" : "*/*");
        get.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, images);
        Intent chooser = Intent.createChooser(get, images ? "Thêm ảnh" : "Chọn file sao lưu");

        if (images) {
            try {
                ContentValues v = new ContentValues();
                v.put("_display_name", "TDV_" + System.currentTimeMillis() + ".jpg");
                v.put("mime_type", "image/jpeg");
                v.put("relative_path", "Pictures/TheoDoiViec");
                cameraUri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, v);
                Intent cam = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cam.putExtra(MediaStore.EXTRA_OUTPUT, cameraUri);
                cam.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
                cam.setClipData(ClipData.newRawUri("photo", cameraUri));
                chooser.putExtra(Intent.EXTRA_INITIAL_INTENTS, new Intent[] { cam });
            } catch (Exception e) {
                cameraUri = null;
            }
        }
        try {
            startActivityForResult(chooser, PICK);
        } catch (Exception e) {
            fileCallback = null;
            return false;
        }
        return true;
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        if (request != PICK || fileCallback == null) return;
        ArrayList<Uri> uris = new ArrayList<Uri>();
        if (result == RESULT_OK) {
            if (data != null && data.getClipData() != null && !isCamera(data)) {
                for (int i = 0; i < data.getClipData().getItemCount(); i++) {
                    uris.add(data.getClipData().getItemAt(i).getUri());
                }
            } else if (data != null && data.getData() != null) {
                uris.add(data.getData());
            } else if (cameraUri != null) {
                uris.add(cameraUri);
            }
        }
        // Bỏ bản ghi trống nếu không dùng đến camera
        if (cameraUri != null && !uris.contains(cameraUri) && isEmpty(cameraUri)) {
            getContentResolver().delete(cameraUri, null, null);
        }
        fileCallback.onReceiveValue(uris.isEmpty() ? null : uris.toArray(new Uri[0]));
        fileCallback = null;
    }

    private boolean isCamera(Intent data) {
        return cameraUri != null && cameraUri.equals(data.getClipData().getItemAt(0).getUri());
    }

    private boolean isEmpty(Uri uri) {
        try {
            InputStream in = getContentResolver().openInputStream(uri);
            try {
                return in.read() < 0;
            } finally {
                in.close();
            }
        } catch (Exception e) {
            return true;
        }
    }

    @Override
    public void onBackPressed() {
        web.evaluateJavascript("!!(window.appBack && window.appBack())", new ValueCallback<String>() {
            @Override
            public void onReceiveValue(String handled) {
                if (!"true".equals(handled)) finish();
            }
        });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }

    private class Bridge {
        /** Ảnh vào Pictures/TheoDoiViec (hiện trong Thư viện), file khác vào Download. */
        @JavascriptInterface
        public void saveFile(final String name, final String mime, final String base64) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    save(name, mime, base64);
                }
            });
        }

        @JavascriptInterface
        public void printPage(final String name) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    PrintManager pm = (PrintManager) getSystemService(Context.PRINT_SERVICE);
                    pm.print(name, web.createPrintDocumentAdapter(name),
                            new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).build());
                }
            });
        }
    }

    private void save(String name, String mime, String base64) {
        boolean image = mime.startsWith("image/");
        try {
            ContentValues v = new ContentValues();
            v.put("_display_name", name);
            v.put("mime_type", mime);
            v.put("relative_path", image ? "Pictures/TheoDoiViec" : "Download");
            Uri target = image ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI
                    : Uri.parse("content://media/external/downloads");
            Uri uri = getContentResolver().insert(target, v);
            OutputStream out = getContentResolver().openOutputStream(uri);
            try {
                out.write(Base64.decode(base64, Base64.DEFAULT));
            } finally {
                out.close();
            }
            toast(image ? "Đã lưu vào Thư viện (TheoDoiViec)" : "Đã lưu vào thư mục Download: " + name);
            if (image) {
                Intent send = new Intent(Intent.ACTION_SEND);
                send.setType(mime);
                send.putExtra(Intent.EXTRA_STREAM, uri);
                send.setClipData(ClipData.newRawUri(name, uri));
                send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivity(Intent.createChooser(send, "Gửi ảnh báo cáo"));
            }
        } catch (Exception e) {
            toast("Không lưu được file: " + e.getMessage());
        }
    }
}

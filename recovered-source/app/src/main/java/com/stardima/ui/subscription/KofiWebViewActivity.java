package com.stardima.ui.subscription;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.browser.customtabs.CustomTabsIntent;
import com.stardima.R;
import com.stardima.ui.BaseActivity;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: classes3.dex */
public class KofiWebViewActivity extends BaseActivity {
    private static final String DESKTOP_USER_AGENT = "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36";
    private FrameLayout popupContainer;
    private WebView popupWebView;
    private ProgressBar progressBar;
    private String urlToLoad;
    private WebView webView;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kofi_web_view);
        String stringExtra = getIntent().getStringExtra("URL");
        this.urlToLoad = stringExtra;
        if (stringExtra == null || stringExtra.isEmpty()) {
            Toast.makeText(this, "رابط غير صالح", 0).show();
            finish();
        } else {
            initViews();
            setupMainWebView();
            setupBackNavigation();
        }
    }

    private void initViews() {
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        this.webView = (WebView) findViewById(R.id.webview);
        this.popupContainer = (FrameLayout) findViewById(R.id.popup_container);
        ((ImageView) findViewById(R.id.btn_close)).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.KofiWebViewActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1664xee535c6b(view);
            }
        });
        ((ImageView) findViewById(R.id.btn_open_external)).setOnClickListener(new View.OnClickListener() { // from class: com.stardima.ui.subscription.KofiWebViewActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m1665xdffd028a(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$0$com-stardima-ui-subscription-KofiWebViewActivity, reason: not valid java name */
    /* synthetic */ void m1664xee535c6b(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initViews$1$com-stardima-ui-subscription-KofiWebViewActivity, reason: not valid java name */
    /* synthetic */ void m1665xdffd028a(View view) {
        openInCustomTabs(this.webView.getUrl() != null ? this.webView.getUrl() : this.urlToLoad);
    }

    private void setupMainWebView() {
        configureWebSettings(this.webView.getSettings());
        this.webView.getSettings().setUserAgentString(DESKTOP_USER_AGENT);
        this.webView.setWebChromeClient(new CustomWebChromeClient());
        this.webView.setWebViewClient(new CustomWebViewClient());
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.webView, true);
        this.webView.loadUrl(this.urlToLoad);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configureWebSettings(WebSettings settings) {
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
    }

    private class CustomWebChromeClient extends WebChromeClient {
        private CustomWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            if (newProgress == 100) {
                KofiWebViewActivity.this.progressBar.setVisibility(8);
            } else {
                KofiWebViewActivity.this.progressBar.setVisibility(0);
                KofiWebViewActivity.this.progressBar.setProgress(newProgress);
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            KofiWebViewActivity.this.popupWebView = new WebView(KofiWebViewActivity.this);
            KofiWebViewActivity kofiWebViewActivity = KofiWebViewActivity.this;
            kofiWebViewActivity.configureWebSettings(kofiWebViewActivity.popupWebView.getSettings());
            KofiWebViewActivity.this.popupWebView.getSettings().setUserAgentString(KofiWebViewActivity.DESKTOP_USER_AGENT);
            KofiWebViewActivity.this.popupWebView.setWebViewClient(new CustomWebViewClient());
            KofiWebViewActivity.this.popupWebView.setWebChromeClient(new WebChromeClient() { // from class: com.stardima.ui.subscription.KofiWebViewActivity.CustomWebChromeClient.1
                @Override // android.webkit.WebChromeClient
                public void onCloseWindow(WebView window) {
                    KofiWebViewActivity.this.dismissPopup();
                }
            });
            KofiWebViewActivity.this.popupContainer.removeAllViews();
            KofiWebViewActivity.this.popupContainer.addView(KofiWebViewActivity.this.popupWebView);
            KofiWebViewActivity.this.popupContainer.setVisibility(0);
            ((WebView.WebViewTransport) resultMsg.obj).setWebView(KofiWebViewActivity.this.popupWebView);
            resultMsg.sendToTarget();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView window) {
            KofiWebViewActivity.this.dismissPopup();
            super.onCloseWindow(window);
        }
    }

    private class CustomWebViewClient extends WebViewClient {
        private CustomWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            KofiWebViewActivity.this.progressBar.setVisibility(0);
            KofiWebViewActivity.this.progressBar.setProgress(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            KofiWebViewActivity.this.progressBar.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            return handleUrl(view, request.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return handleUrl(view, url);
        }

        private boolean handleUrl(WebView view, String url) {
            if (url.startsWith("http://") || url.startsWith("https://")) {
                return false;
            }
            if (url.startsWith("intent://")) {
                try {
                    Intent uri = Intent.parseUri(url, 1);
                    if (uri != null) {
                        view.getContext().startActivity(uri);
                    }
                } catch (ActivityNotFoundException | URISyntaxException unused) {
                }
                return true;
            }
            try {
                KofiWebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            } catch (Exception unused2) {
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissPopup() {
        WebView webView = this.popupWebView;
        if (webView != null) {
            webView.destroy();
            this.popupWebView = null;
        }
        this.popupContainer.removeAllViews();
        this.popupContainer.setVisibility(8);
    }

    private void openInCustomTabs(String url) {
        try {
            try {
                new CustomTabsIntent.Builder().build().launchUrl(this, Uri.parse(url));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        }
    }

    private void setupBackNavigation() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) { // from class: com.stardima.ui.subscription.KofiWebViewActivity.1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (KofiWebViewActivity.this.popupContainer.getVisibility() == 0) {
                    if (KofiWebViewActivity.this.popupWebView != null && KofiWebViewActivity.this.popupWebView.canGoBack()) {
                        KofiWebViewActivity.this.popupWebView.goBack();
                        return;
                    } else {
                        KofiWebViewActivity.this.dismissPopup();
                        return;
                    }
                }
                if (KofiWebViewActivity.this.webView.canGoBack()) {
                    KofiWebViewActivity.this.webView.goBack();
                } else {
                    setEnabled(false);
                    KofiWebViewActivity.this.getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.destroy();
        }
        WebView webView2 = this.popupWebView;
        if (webView2 != null) {
            webView2.destroy();
        }
        super.onDestroy();
    }
}

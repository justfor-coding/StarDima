package com.stardima.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import com.startapp.simple.bloomfilter.codec.IOUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes3.dex */
public class Utils {
    public static boolean CADN = false;
    public static int et = 0;
    private static LoadImageFromURL l = null;
    public static String w = "";

    public static int DpToPx(int dp, Context context) {
        return Math.round(dp * context.getResources().getDisplayMetrics().density);
    }

    public static void deleteRecursive(File fileOrDirectory) {
        if (fileOrDirectory.isDirectory()) {
            for (File file : fileOrDirectory.listFiles()) {
                deleteRecursive(file);
            }
        }
        fileOrDirectory.delete();
    }

    public static int PxToDp(int px, Context context) {
        return Math.round(px / context.getResources().getDisplayMetrics().density);
    }

    public static int calculateNoOfColumns(float columnWidthDp, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) (((double) ((displayMetrics.widthPixels / displayMetrics.density) / columnWidthDp)) + 0.5d);
    }

    public static String limitString(String s, int length) {
        return s.length() > length ? s.substring(0, length) + "..." : s;
    }

    public static String SpeedCal(float speed) {
        String str;
        String str2;
        if (speed < 0.0f) {
            str = "";
            str2 = "";
        } else if (speed < 1024.0f) {
            str = String.format("%.1f", Float.valueOf(speed));
            str2 = "B/s";
        } else if (speed < 1048576.0f) {
            str = String.format("%.1f", Float.valueOf(speed / 1024.0f));
            str2 = "KB/s";
        } else {
            str = String.format("%.1f", Float.valueOf((speed / 1024.0f) / 1024.0f));
            str2 = "MB/s";
        }
        return str + " " + str2;
    }

    public static String FileToString(String file, Context context) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.openFileInput(file)));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line).append(IOUtils.LINE_SEPARATOR_UNIX);
                } else {
                    return sb.toString();
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void WriteInFile(String file, String text, Context context) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                try {
                    try {
                        fileOutputStreamOpenFileOutput = context.openFileOutput(file, 0);
                        fileOutputStreamOpenFileOutput.write(text.getBytes());
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                        fileOutputStreamOpenFileOutput.close();
                    }
                } catch (FileNotFoundException e2) {
                    e2.printStackTrace();
                    fileOutputStreamOpenFileOutput.close();
                }
            } catch (Throwable th) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    public static void LoadImage(String url, ImageView im, View progress) {
        LoadImageFromURL loadImageFromURL = new LoadImageFromURL(im, progress);
        l = loadImageFromURL;
        loadImageFromURL.execute(url);
    }

    public static String shrink(String c) {
        if (c.contains("?utm_source=ig_web_copy_link")) {
            return c.replace("?utm_source=ig_web_copy_link", "");
        }
        if (c.contains("?utm_source=ig_web_button_share_sheet")) {
            return c.replace("?utm_source=ig_web_button_share_sheet", "");
        }
        if (c.contains("?utm_medium=share_sheet")) {
            return c.replace("?utm_medium=share_sheet", "");
        }
        return c.contains("?utm_medium=copy_link") ? c.replace("?utm_medium=copy_link", "") : c;
    }

    public static String simplify(String c) {
        if (c.contains("?utm_source=ig_web_copy_link")) {
            c = c.replace("?utm_source=ig_web_copy_link", "");
        } else if (c.contains("?utm_source=ig_web_button_share_sheet")) {
            c = c.replace("?utm_source=ig_web_button_share_sheet", "");
        } else if (c.contains("?utm_medium=share_sheet")) {
            c = c.replace("?utm_medium=share_sheet", "");
        } else if (c.contains("?utm_medium=copy_link")) {
            c = c.replace("?utm_medium=copy_link", "");
        }
        return c.replaceAll("/", "").replaceAll("https:www.instagram.comtv", "");
    }

    private static class LoadImageFromURL extends AsyncTask<String, Void, Bitmap> {
        private ImageView im;
        private View progress;

        public LoadImageFromURL(ImageView im, View progress) {
            this.im = im;
            this.progress = progress;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Bitmap doInBackground(String... strings) {
            String str = strings[0];
            try {
                if (isCancelled()) {
                    return null;
                }
                return BitmapFactory.decodeStream(new URL(str).openStream());
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            if (bitmap != null) {
                this.im.setImageBitmap(bitmap);
                this.progress.setVisibility(8);
            }
        }
    }

    public static void Cancel() {
        LoadImageFromURL loadImageFromURL = l;
        if (loadImageFromURL != null) {
            loadImageFromURL.cancel(true);
        }
    }

    public static void FixColumnsWidth(GridView gridView, int width, Context context) {
        int iCalculateNoOfColumns = calculateNoOfColumns(width, context);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        gridView.setColumnWidth((int) ((displayMetrics.widthPixels / displayMetrics.density) / iCalculateNoOfColumns));
        gridView.setNumColumns(iCalculateNoOfColumns);
    }

    public static float convertDpToPixel(float dp, Context context) {
        return dp * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static float convertPixelsToDp(float px, Context context) {
        return px / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static double getAvg(float story, float caracter, float mottionsdes, float musicSeek, boolean isMovie) {
        if (isMovie) {
            return Double.parseDouble(new DecimalFormat("0.00").format(((story + caracter) + musicSeek) / 3.0f));
        }
        return Double.parseDouble(new DecimalFormat("0.00").format((((story + caracter) + mottionsdes) + musicSeek) / 4.0f));
    }
}

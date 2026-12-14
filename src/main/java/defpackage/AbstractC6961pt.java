package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import com.getmaya.android.R;
import java.io.File;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: pt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6961pt {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final Handler c = new Handler(Looper.getMainLooper());

    public static void a(C6693ot c6693ot) {
        CopyOnWriteArrayList copyOnWriteArrayList = a;
        copyOnWriteArrayList.add(c6693ot);
        while (copyOnWriteArrayList.size() > 10) {
            copyOnWriteArrayList.remove(0);
        }
    }

    public static void b(Context context, C6693ot c6693ot, boolean z) {
        c6693ot.c = Boolean.valueOf(z);
        File file = AbstractC3806e6.a;
        AbstractC6079mb1.k("WEB download saved=", z);
        d(z ? R.string.toolsui_browser_download_done : R.string.toolsui_browser_download_failed, context, c6693ot.a);
    }

    public static boolean c(Context context, String str, String str2, byte[] bArr) {
        String str3;
        try {
            if (!(Build.VERSION.SDK_INT >= 29)) {
                File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (externalFilesDir == null) {
                    return false;
                }
                externalFilesDir.mkdirs();
                File file = new File(externalFilesDir, str);
                int i = 1;
                while (file.exists()) {
                    String strN0 = AbstractC5868ln2.n0(str, '.', str);
                    String strJ0 = AbstractC5868ln2.j0(str, '.', "");
                    if (strJ0.length() == 0) {
                        str3 = "";
                    } else {
                        str3 = "." + strJ0;
                    }
                    i++;
                    file = new File(externalFilesDir, strN0 + " (" + i + ")" + ((Object) str3));
                }
                AbstractC3946ed0.p(file, bArr);
                return true;
            }
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/");
            contentValues.put("is_pending", (Integer) 1);
            Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                return false;
            }
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                contentResolver.delete(uriInsert, null, null);
                return false;
            }
            try {
                outputStreamOpenOutputStream.write(bArr);
                AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                contentValues.clear();
                contentValues.put("is_pending", (Integer) 0);
                contentResolver.update(uriInsert, contentValues, null, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(outputStreamOpenOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("WEB download write failed: ".concat(e.getClass().getSimpleName()));
            return false;
        }
    }

    public static void d(int i, Context context, String str) {
        c.post(new RunnableC6157mt(context, i, str, 0));
    }
}

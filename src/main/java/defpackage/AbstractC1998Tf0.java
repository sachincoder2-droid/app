package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: Tf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1998Tf0 {
    public static final Uri a = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;

    public static File a(String str) {
        return new File(Environment.getExternalStorageDirectory(), AbstractC5868ln2.v0(str, '/'));
    }

    public static ArrayList b(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        RA0 ra0 = Build.VERSION.SDK_INT >= 29 ? new RA0("relative_path = ?", new String[]{str}, false, 8) : new RA0("_data LIKE ?", new String[]{AbstractC3708dj.j(a(str).getAbsolutePath(), "/%")}, false, 8);
        try {
            Cursor cursorQuery = context.getContentResolver().query(a, new String[]{"_id"}, (String) ra0.P, (String[]) ra0.Q, "date_added DESC");
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(Long.valueOf(cursorQuery.getLong(0)));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                AbstractC8254uh3.a(cursorQuery, null);
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }
}

package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: Ad1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0016Ad1 {
    public static final String e = AbstractC3708dj.j(Environment.DIRECTORY_DOWNLOADS, "/Maya");
    public final ContentResolver a;
    public HashSet c;
    public final Uri b = MediaStore.Downloads.getContentUri("external_primary");
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();

    public C0016Ad1(Context context) {
        this.a = context.getApplicationContext().getContentResolver();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087 A[PHI: r0
  0x0087: PHI (r0v38 java.lang.String) = (r0v20 java.lang.String), (r0v21 java.lang.String) binds: [B:26:0x0085, B:29:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    public final QJ a(long j, String str, String str2) throws Exception {
        Object nu1;
        Object nu2;
        String strE;
        String str3;
        HashSet hashSet;
        Uri uriInsert;
        ContentResolver contentResolver = this.a;
        try {
            nu1 = Long.valueOf(new StatFs(Environment.getExternalStorageDirectory().getPath()).getAvailableBytes());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = Long.MAX_VALUE;
        }
        if (((Number) nu1).longValue() < j + 52428800) {
            throw new C1544Ov2("no room");
        }
        String lowerCase = AbstractC5868ln2.X(".", (String) AbstractC0817Hv2.g(str).P).toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            strE = null;
        } else {
            try {
                nu2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            String str4 = (String) nu2;
            if (str4 != null) {
                strE = AbstractC0817Hv2.e(str4);
                if (!(!strE.equals("application/octet-stream"))) {
                    strE = null;
                }
            } else {
                strE = null;
            }
        }
        if (strE == null) {
            strE = AbstractC0817Hv2.e(str2);
            str3 = AbstractC0817Hv2.d(null, strE) ? "application/octet-stream" : strE;
        }
        HashSet hashSet2 = this.c;
        String str5 = e;
        if (hashSet2 != null) {
            hashSet = hashSet2;
        } else {
            hashSet = new HashSet();
            try {
                Cursor cursorQuery = this.a.query(this.b, new String[]{"_display_name"}, "relative_path = ?", new String[]{str5 + "/"}, null);
                if (cursorQuery != null) {
                    try {
                        int columnIndex = cursorQuery.getColumnIndex("_display_name");
                        while (columnIndex >= 0 && cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(columnIndex);
                            if (string != null) {
                                hashSet.add(string.toLowerCase(Locale.ROOT));
                            }
                        }
                        AbstractC8254uh3.a(cursorQuery, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC8254uh3.a(cursorQuery, th3);
                            throw th4;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            this.c = hashSet;
        }
        Exception e2 = null;
        for (int i = 0; i < 3; i++) {
            String strI = AbstractC0817Hv2.i(str, hashSet);
            hashSet.add(strI.toLowerCase(Locale.ROOT));
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", strI);
            contentValues.put("mime_type", str3);
            contentValues.put("relative_path", str5);
            contentValues.put("is_pending", (Integer) 1);
            try {
                uriInsert = contentResolver.insert(this.b, contentValues);
            } catch (Exception e3) {
                e2 = e3;
                uriInsert = null;
            }
            if (uriInsert != null) {
                try {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert, "w");
                    if (outputStreamOpenOutputStream != null) {
                        return new QJ(this, uriInsert, outputStreamOpenOutputStream, str3, strI);
                    }
                    throw new IOException("no output stream");
                } catch (Exception e4) {
                    try {
                        contentResolver.delete(uriInsert, null, null);
                    } catch (Throwable unused2) {
                    }
                    if (Z03.g(e4)) {
                        throw new C1544Ov2("no room");
                    }
                    throw e4;
                }
            }
        }
        throw new IOException("insert refused", e2);
    }
}

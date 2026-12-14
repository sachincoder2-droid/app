package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Locale;

/* JADX INFO: renamed from: w13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8606w13 {
    public static final C2659Zo1 a = new C2659Zo1("CONDITION_FALSE", 7);
    public static C6986pz0 b;

    public static int a(String str) {
        if (str.length() == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == ' ') {
                i++;
            }
        }
        return i + 1;
    }

    public static String b(String str) {
        String lowerCase = AbstractC6392nk2.i(str).toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder(lowerCase.length());
        int length = lowerCase.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || Character.getType(cCharAt) == 6 || Character.getType(cCharAt) == 8) {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(cCharAt);
                z = false;
            } else {
                z = true;
            }
        }
        return sb.toString();
    }

    public static String c(Context context, Uri uri, String str) throws Throwable {
        Cursor cursorQuery;
        Throwable th;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) {
                        try {
                            cursorQuery.close();
                        } catch (RuntimeException e) {
                            throw e;
                        } catch (Exception unused) {
                        }
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    try {
                        cursorQuery.close();
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                    return string;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
                e.toString();
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (RuntimeException e4) {
                        throw e4;
                    } catch (Exception unused3) {
                    }
                }
                return null;
            }
        } catch (Exception e5) {
            e = e5;
            cursorQuery = null;
        } catch (Throwable th3) {
            cursorQuery = null;
            th = th3;
        }
        th = th2;
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused4) {
            }
        }
        throw th;
    }

    public static boolean d(String str, String str2) {
        String strB = b(str);
        return strB.length() > 0 && strB.equals(b(str2));
    }
}

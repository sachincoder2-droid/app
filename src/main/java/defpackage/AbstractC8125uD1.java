package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: uD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8125uD1 {
    public static final C2544Yl2 a = U63.a(null);
    public static final C2544Yl2 b = U63.a(null);

    public static void a(Context context, String str) {
        C2544Yl2 c2544Yl2 = a;
        c2544Yl2.getClass();
        c2544Yl2.j(null, str);
        b.i(null);
        context.getApplicationContext().getSharedPreferences("maya_face_photos", 0).edit().putString("person", str).remove("album").apply();
    }

    public static void b(Context context, String str, String str2) {
        C2544Yl2 c2544Yl2 = a;
        c2544Yl2.getClass();
        c2544Yl2.j(null, str);
        C2544Yl2 c2544Yl3 = b;
        c2544Yl3.getClass();
        c2544Yl3.j(null, str2);
        context.getApplicationContext().getSharedPreferences("maya_face_photos", 0).edit().putString("person", str).putString("album", str2).apply();
    }
}

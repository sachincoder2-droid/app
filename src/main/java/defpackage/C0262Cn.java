package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Cn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0262Cn {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap.KeySetView b = ConcurrentHashMap.newKeySet();
    public static final C3208br2 c = new C3208br2(C2921an.S);

    public static final C6613ob a(File file) {
        Object nu1;
        if (!file.isFile() || file.length() < 64) {
            return null;
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath());
            nu1 = bitmapDecodeFile != null ? new C6613ob(bitmapDecodeFile) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (C6613ob) (nu1 instanceof NU1 ? null : nu1);
    }
}

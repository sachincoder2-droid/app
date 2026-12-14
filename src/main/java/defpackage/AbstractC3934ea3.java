package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import java.util.ArrayList;

/* JADX INFO: renamed from: ea3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3934ea3 {
    public static final Bitmap a(C6613ob c6613ob) {
        if (c6613ob instanceof C6613ob) {
            return c6613ob.a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static void b(InterfaceC2990b30 interfaceC2990b30, AbstractC2959aw1 abstractC2959aw1, long j) {
        InterfaceC0620Fy1 interfaceC0620Fy1;
        C6892pd0 c6892pd0 = C6892pd0.a;
        if (abstractC2959aw1 instanceof C2583Yv1) {
            C6298nP1 c6298nP1 = ((C2583Yv1) abstractC2959aw1).a;
            interfaceC2990b30.g0(j, R73.a(c6298nP1.a, c6298nP1.b), AbstractC4986iW.a(c6298nP1.g(), c6298nP1.d()), 1.0f, c6892pd0, null, 3);
            return;
        }
        if (abstractC2959aw1 instanceof C2687Zv1) {
            C2687Zv1 c2687Zv1 = (C2687Zv1) abstractC2959aw1;
            interfaceC0620Fy1 = c2687Zv1.b;
            if (interfaceC0620Fy1 == null) {
                PW1 pw1 = c2687Zv1.a;
                float fB = LU.b(pw1.h);
                interfaceC2990b30.N(j, R73.a(pw1.a, pw1.b), AbstractC4986iW.a(pw1.b(), pw1.a()), AbstractC6923pj1.a(fB, fB), c6892pd0, 1.0f, null, 3);
                return;
            }
        } else {
            if (!(abstractC2959aw1 instanceof C2479Xv1)) {
                throw new C6288nN();
            }
            interfaceC0620Fy1 = ((C2479Xv1) abstractC2959aw1).a;
        }
        interfaceC2990b30.i0(interfaceC0620Fy1, j, 1.0f, c6892pd0, null, 3);
    }

    public static ArrayList c(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "date_added", "date_modified"}, null, null, "date_added DESC");
            if (cursorQuery != null) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("date_added");
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("date_modified");
                    while (cursorQuery.moveToNext() && arrayList.size() < i) {
                        long j = cursorQuery.getLong(columnIndexOrThrow);
                        arrayList.add(new C3174bj0(j, ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getLong(columnIndexOrThrow3)));
                    }
                    AbstractC8254uh3.a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static void d(C6775pA2 c6775pA2, C0729Gz2 c0729Gz2, GA2 ga2, InterfaceC7876tI0 interfaceC7876tI0, AA2 aa2, boolean z, InterfaceC2247Vp1 interfaceC2247Vp1) {
        C6298nP1 c6298nP1B;
        if (z) {
            int iD = interfaceC2247Vp1.d(SA2.d(c6775pA2.b));
            if (iD < ga2.a.a.O.length()) {
                c6298nP1B = ga2.b(iD);
            } else {
                c6298nP1B = iD != 0 ? ga2.b(iD - 1) : new C6298nP1(0.0f, 0.0f, 1.0f, (int) (AbstractC1456Nz2.a(c0729Gz2.b, c0729Gz2.g, c0729Gz2.h, AbstractC1456Nz2.a, 1) & 4294967295L));
            }
            long jT = interfaceC7876tI0.T(R73.a(c6298nP1B.a, c6298nP1B.b));
            C6298nP1 c6298nP1B2 = Mf3.b(R73.a(C1935Sp1.e(jT), C1935Sp1.f(jT)), AbstractC4986iW.a(c6298nP1B.g(), c6298nP1B.d()));
            if (AbstractC2894ag3.b((AA2) aa2.a.b.get(), aa2)) {
                aa2.b.h(c6298nP1B2);
            }
        }
    }

    public static final Bitmap.Config e(int i) {
        if (C8581vw0.a(i, 0)) {
            return Bitmap.Config.ARGB_8888;
        }
        if (C8581vw0.a(i, 1)) {
            return Bitmap.Config.ALPHA_8;
        }
        if (C8581vw0.a(i, 2)) {
            return Bitmap.Config.RGB_565;
        }
        if (C8581vw0.a(i, 3)) {
            return Bitmap.Config.RGBA_F16;
        }
        return C8581vw0.a(i, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }
}

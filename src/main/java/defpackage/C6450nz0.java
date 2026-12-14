package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: nz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6450nz0 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final C6182mz0 j;
    public boolean k;

    public C6450nz0(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        String str2 = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? C8427vM.h : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        this.a = str2;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j2;
        this.g = i3;
        this.h = z;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        C6182mz0 c6182mz0 = new C6182mz0(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = c6182mz0;
        arrayList.add(c6182mz0);
    }

    public static void a(C6450nz0 c6450nz0, List list, String str, AbstractC8032tt abstractC8032tt, float f, AbstractC8032tt abstractC8032tt2, float f2, float f3, int i, int i2, float f4, int i3) {
        int i4;
        int i5;
        if ((i3 & 2) != 0) {
            int i6 = ZJ2.a;
        }
        String str2 = (i3 & 4) != 0 ? "" : str;
        float f5 = (i3 & 16) != 0 ? 1.0f : f;
        AbstractC8032tt abstractC8032tt3 = (i3 & 32) != 0 ? null : abstractC8032tt2;
        float f6 = (i3 & 64) != 0 ? 1.0f : f2;
        float f7 = (i3 & 128) != 0 ? 0.0f : f3;
        if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            int i7 = ZJ2.a;
            i4 = 0;
        } else {
            i4 = i;
        }
        if ((i3 & 512) != 0) {
            int i8 = ZJ2.a;
            i5 = 0;
        } else {
            i5 = i2;
        }
        float f8 = (i3 & 1024) != 0 ? 4.0f : f4;
        c6450nz0.c();
        ((C6182mz0) AbstractC1329Mu.d(c6450nz0.i, 1)).j.add(new C3602dK2(str2, list, 0, abstractC8032tt, f5, abstractC8032tt3, f6, f7, i4, i5, f8, 0.0f, 1.0f, 0.0f));
    }

    public final C6986pz0 b() {
        c();
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                C6182mz0 c6182mz0 = this.j;
                C6986pz0 c6986pz0 = new C6986pz0(this.a, this.b, this.c, this.d, this.e, new YJ2(c6182mz0.a, c6182mz0.b, c6182mz0.c, c6182mz0.d, c6182mz0.e, c6182mz0.f, c6182mz0.g, c6182mz0.h, c6182mz0.i, c6182mz0.j), this.f, this.g, this.h);
                this.k = true;
                return c6986pz0;
            }
            c();
            C6182mz0 c6182mz1 = (C6182mz0) arrayList.remove(arrayList.size() - 1);
            ((C6182mz0) AbstractC1329Mu.d(arrayList, 1)).j.add(new YJ2(c6182mz1.a, c6182mz1.b, c6182mz1.c, c6182mz1.d, c6182mz1.e, c6182mz1.f, c6182mz1.g, c6182mz1.h, c6182mz1.i, c6182mz1.j));
        }
    }

    public final void c() {
        if (!this.k) {
            return;
        }
        Cf3.d("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    }
}

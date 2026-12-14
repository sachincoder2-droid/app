package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WG2 {
    public static VG2 a(Object obj) {
        AbstractC0979Jk0 abstractC0979Jk0 = (AbstractC0979Jk0) obj;
        VG2 vg2 = abstractC0979Jk0.unknownFields;
        if (vg2 != VG2.f) {
            return vg2;
        }
        VG2 vg3 = new VG2(0, new int[8], new Object[8], true);
        abstractC0979Jk0.unknownFields = vg3;
        return vg3;
    }

    public static void b(Object obj) {
        ((AbstractC0979Jk0) obj).unknownFields.e = false;
    }

    public static boolean c(Object obj, C1961Sw c1961Sw) throws C9196yD0 {
        int i = c1961Sw.b;
        int i2 = i >>> 3;
        int i3 = i & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) c1961Sw.e;
        if (i3 == 0) {
            c1961Sw.F(0);
            ((VG2) obj).c(i2 << 3, Long.valueOf(abstractC5212jM.r()));
            return true;
        }
        if (i3 == 1) {
            c1961Sw.F(1);
            ((VG2) obj).c((i2 << 3) | 1, Long.valueOf(abstractC5212jM.o()));
            return true;
        }
        if (i3 == 2) {
            ((VG2) obj).c((i2 << 3) | 2, c1961Sw.n());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw C9196yD0.b();
            }
            c1961Sw.F(5);
            ((VG2) obj).c((i2 << 3) | 5, Integer.valueOf(abstractC5212jM.n()));
            return true;
        }
        VG2 vg2 = new VG2(0, new int[8], new Object[8], true);
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (c1961Sw.d() != Integer.MAX_VALUE && c(vg2, c1961Sw)) {
        }
        if (i5 != c1961Sw.b) {
            throw new C9196yD0("Protocol message end-group tag did not match expected tag.");
        }
        vg2.e = false;
        ((VG2) obj).c(i4 | 3, vg2);
        return true;
    }
}

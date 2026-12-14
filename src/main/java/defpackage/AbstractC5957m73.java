package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: m73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5957m73 {
    public static final C2659Zo1 a = new C2659Zo1("NO_THREAD_ELEMENTS", 7);
    public static C6986pz0 b;

    public static final int a(float f) {
        return ((int) (f >= 0.0f ? Math.ceil(f) : Math.floor(f))) * (-1);
    }

    public static final void b(PU pu, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof C7314rB2)) {
            AbstractC9355yo2.m(pu.C(null, C3924eY1.s0));
            throw null;
        }
        C7314rB2 c7314rB2 = (C7314rB2) obj;
        InterfaceC6243nB2[] interfaceC6243nB2Arr = c7314rB2.b;
        int length = interfaceC6243nB2Arr.length - 1;
        if (length < 0) {
            return;
        }
        InterfaceC6243nB2 interfaceC6243nB2 = interfaceC6243nB2Arr[length];
        Object obj2 = c7314rB2.a[length];
        throw null;
    }

    public static final long c(String str, long j, long j2, long j3) {
        String property;
        int i = AbstractC8563vr2.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lK = AbstractC7743sn2.k(property);
        if (lK == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lK.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sbM = AbstractC0094Ax.m("System property '", str, "' should be in range ", j2);
        PU1.h(sbM, "..", j3, ", but is '");
        sbM.append(jLongValue);
        sbM.append('\'');
        throw new IllegalStateException(sbM.toString().toString());
    }

    public static int d(int i, int i2, int i3, int i4, String str) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Reader.READ_DONE;
        }
        return (int) c(str, i, i2, i3);
    }

    public static final Object e(PU pu, Object obj) {
        if (obj == null) {
            obj = pu.C(0, C3924eY1.r0);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return pu.C(new C7314rB2(((Number) obj).intValue(), pu), C3924eY1.t0);
        }
        AbstractC9355yo2.m(obj);
        throw null;
    }
}

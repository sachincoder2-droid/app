package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: yc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9298yc0 {
    public static final /* synthetic */ int c = 0;
    public final C3681dd2 a = new C3681dd2(16);
    public boolean b;

    static {
        new C9298yc0(0);
    }

    public C9298yc0() {
    }

    public static void b(C5748lM c5748lM, KV2 kv2, int i, Object obj) throws IOException {
        if (kv2 == KV2.R) {
            c5748lM.a0(i, 3);
            ((AbstractC4580h0) obj).c(c5748lM);
            c5748lM.a0(i, 4);
            return;
        }
        c5748lM.a0(i, kv2.P);
        switch (kv2.ordinal()) {
            case 0:
                c5748lM.T(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c5748lM.R(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c5748lM.e0(((Long) obj).longValue());
                break;
            case 3:
                c5748lM.e0(((Long) obj).longValue());
                break;
            case 4:
                c5748lM.V(((Integer) obj).intValue());
                break;
            case 5:
                c5748lM.T(((Long) obj).longValue());
                break;
            case 6:
                c5748lM.R(((Integer) obj).intValue());
                break;
            case 7:
                c5748lM.K(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C1745Qu)) {
                    c5748lM.Z((String) obj);
                } else {
                    c5748lM.P((C1745Qu) obj);
                }
                break;
            case 9:
                ((AbstractC4580h0) obj).c(c5748lM);
                break;
            case 10:
                c5748lM.X((AbstractC4580h0) obj);
                break;
            case 11:
                if (!(obj instanceof C1745Qu)) {
                    byte[] bArr = (byte[]) obj;
                    c5748lM.N(bArr.length, bArr);
                } else {
                    c5748lM.P((C1745Qu) obj);
                }
                break;
            case 12:
                c5748lM.c0(((Integer) obj).intValue());
                break;
            case TYPE_UINT32_VALUE:
                c5748lM.V(((Integer) obj).intValue());
                break;
            case TYPE_ENUM_VALUE:
                c5748lM.R(((Integer) obj).intValue());
                break;
            case TYPE_SFIXED32_VALUE:
                c5748lM.T(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c5748lM.c0((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case TYPE_SINT32_VALUE:
                long jLongValue = ((Long) obj).longValue();
                c5748lM.e0((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        C3681dd2 c3681dd2;
        if (this.b) {
            return;
        }
        int i = 0;
        while (true) {
            c3681dd2 = this.a;
            if (i >= c3681dd2.P.size()) {
                break;
            }
            Map.Entry entryC = c3681dd2.c(i);
            if (entryC.getValue() instanceof AbstractC0979Jk0) {
                AbstractC0979Jk0 abstractC0979Jk0 = (AbstractC0979Jk0) entryC.getValue();
                abstractC0979Jk0.getClass();
                AM1 am1 = AM1.c;
                am1.getClass();
                am1.a(abstractC0979Jk0.getClass()).makeImmutable(abstractC0979Jk0);
                abstractC0979Jk0.k();
            }
            i++;
        }
        if (!c3681dd2.R) {
            if (c3681dd2.P.size() > 0) {
                AbstractC9355yo2.m(c3681dd2.c(0).getKey());
                throw null;
            }
            Iterator it = c3681dd2.d().iterator();
            if (it.hasNext()) {
                AbstractC9355yo2.m(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        if (!c3681dd2.R) {
            c3681dd2.Q = c3681dd2.Q.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c3681dd2.Q);
            c3681dd2.T = c3681dd2.T.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c3681dd2.T);
            c3681dd2.R = true;
        }
        this.b = true;
    }

    public final Object clone() {
        C9298yc0 c9298yc0 = new C9298yc0();
        C3681dd2 c3681dd2 = this.a;
        if (c3681dd2.P.size() > 0) {
            Map.Entry entryC = c3681dd2.c(0);
            AbstractC9355yo2.m(entryC.getKey());
            entryC.getValue();
            throw null;
        }
        Iterator it = c3681dd2.d().iterator();
        if (!it.hasNext()) {
            return c9298yc0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        AbstractC9355yo2.m(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9298yc0) {
            return this.a.equals(((C9298yc0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C9298yc0(int i) {
        a();
        a();
    }
}

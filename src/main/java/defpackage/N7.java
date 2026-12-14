package defpackage;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class N7 implements InterfaceC2585Yw, InterfaceC5909ly {
    public final Object O;
    public long P;
    public final Object Q;

    public /* synthetic */ N7(Object obj, long j, Object obj2) {
        this.Q = obj;
        this.O = obj2;
        this.P = j;
    }

    public synchronized String b(String str, String str2) {
        long jLongValue = ((Number) ((InterfaceC0035Ai0) this.Q).a()).longValue();
        C2502Yb0 c2502Yb0 = (C2502Yb0) ((HashMap) this.O).get(str);
        if (c2502Yb0 != null) {
            long j = c2502Yb0.a;
            if (jLongValue >= j && jLongValue - j < this.P) {
                c2502Yb0.b++;
                return null;
            }
        }
        int i = c2502Yb0 != null ? c2502Yb0.b : 0;
        HashMap map = (HashMap) this.O;
        C2502Yb0 c2502Yb1 = new C2502Yb0();
        c2502Yb1.a = jLongValue;
        c2502Yb1.b = 0;
        map.put(str, c2502Yb1);
        if (i > 0) {
            str2 = str2 + " (+" + i + " more)";
        }
        return str2;
    }

    @Override // defpackage.InterfaceC5909ly
    public C2464Xr2 c() {
        return (C2464Xr2) this.O;
    }

    @Override // defpackage.InterfaceC5909ly
    public long d() {
        InterfaceC5909ly interfaceC5909ly = (InterfaceC5909ly) this.Q;
        if (interfaceC5909ly != null) {
            return interfaceC5909ly.d();
        }
        long j = this.P;
        if (j != -1) {
            return j;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // defpackage.InterfaceC2585Yw
    public void f(IOException iOException) {
        ((InterfaceC0139Bi0) this.Q).k(AbstractC1329Mu.j(new StringBuilder("AGENTIC warm failed host="), (String) this.O, " (", iOException.getClass().getSimpleName(), ") - not a fault"));
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5105iy g() {
        InterfaceC5909ly interfaceC5909ly = (InterfaceC5909ly) this.Q;
        return interfaceC5909ly != null ? interfaceC5909ly.g() : EnumC5105iy.O;
    }

    @Override // defpackage.InterfaceC2585Yw
    public void i(GU1 gu1) {
        gu1.close();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.P;
        StringBuilder sb = new StringBuilder("AGENTIC warm host=");
        sb.append((String) this.O);
        sb.append(" ms=");
        sb.append(jCurrentTimeMillis);
        sb.append(" http=");
        ((InterfaceC0139Bi0) this.Q).k(AbstractC3708dj.l(sb, gu1.R, " keyless"));
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5641ky j() {
        InterfaceC5909ly interfaceC5909ly = (InterfaceC5909ly) this.Q;
        return interfaceC5909ly != null ? interfaceC5909ly.j() : EnumC5641ky.O;
    }

    @Override // defpackage.InterfaceC5909ly
    public int l() {
        InterfaceC5909ly interfaceC5909ly = (InterfaceC5909ly) this.Q;
        if (interfaceC5909ly != null) {
            return interfaceC5909ly.l();
        }
        return 1;
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5373jy r() {
        InterfaceC5909ly interfaceC5909ly = (InterfaceC5909ly) this.Q;
        return interfaceC5909ly != null ? interfaceC5909ly.r() : EnumC5373jy.O;
    }

    public N7(int i) {
        switch (i) {
            case 5:
                this.Q = new D50();
                this.O = new D50();
                break;
            default:
                this.P = 40L;
                int iD = EnumC8377v92.q0.d();
                long[] jArr = new long[iD];
                for (int i2 = 0; i2 < iD; i2++) {
                    jArr[i2] = -4611686018427387904L;
                }
                this.Q = jArr;
                this.O = new float[EnumC8377v92.q0.d()];
                break;
        }
    }

    public N7(long j) {
        C2398Xb0 c2398Xb0 = C2398Xb0.W;
        this.P = j;
        this.Q = c2398Xb0;
        this.O = new HashMap();
    }

    public N7(String str, LinkedHashSet linkedHashSet, long j) {
        this.O = str;
        this.Q = linkedHashSet;
        this.P = j;
    }
}

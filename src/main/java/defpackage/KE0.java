package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class KE0 extends HE0 {
    public static final JE0 h0 = new JE0();
    public static final Object i0 = new Object();
    public Object[] d0;
    public int e0;
    public String[] f0;
    public int[] g0;

    public final void A0(Object obj) {
        int i = this.e0;
        Object[] objArr = this.d0;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.d0 = Arrays.copyOf(objArr, i2);
            this.g0 = Arrays.copyOf(this.g0, i2);
            this.f0 = (String[]) Arrays.copyOf(this.f0, i2);
        }
        Object[] objArr2 = this.d0;
        int i3 = this.e0;
        this.e0 = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // defpackage.HE0
    public final String F() {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.e0;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.d0;
            Object obj = objArr[i];
            if (obj instanceof C8664wE0) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    sb.append('[');
                    sb.append(this.g0[i]);
                    sb.append(']');
                }
            } else if ((obj instanceof EE0) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.f0[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    @Override // defpackage.HE0
    public final boolean H() {
        IE0 ie0S0 = s0();
        return (ie0S0 == IE0.R || ie0S0 == IE0.P) ? false : true;
    }

    @Override // defpackage.HE0
    public final boolean Q() {
        w0(IE0.V);
        boolean zE = ((GE0) z0()).e();
        int i = this.e0;
        if (i > 0) {
            int[] iArr = this.g0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zE;
    }

    @Override // defpackage.HE0
    public final int U() {
        IE0 ie0S0 = s0();
        IE0 ie0 = IE0.U;
        if (ie0S0 != ie0 && ie0S0 != IE0.T) {
            throw new IllegalStateException("Expected " + ie0 + " but was " + ie0S0 + x0());
        }
        GE0 ge0 = (GE0) y0();
        int iIntValue = ge0.O instanceof Number ? ge0.k().intValue() : Integer.parseInt(ge0.l());
        z0();
        int i = this.e0;
        if (i > 0) {
            int[] iArr = this.g0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iIntValue;
    }

    @Override // defpackage.HE0
    public final String V() {
        w0(IE0.S);
        Map.Entry entry = (Map.Entry) ((Iterator) y0()).next();
        String str = (String) entry.getKey();
        this.f0[this.e0 - 1] = str;
        A0(entry.getValue());
        return str;
    }

    @Override // defpackage.HE0
    public final void c() {
        w0(IE0.O);
        A0(((C8664wE0) y0()).O.iterator());
        this.g0[this.e0 - 1] = 0;
    }

    @Override // defpackage.HE0
    public final void c0() {
        w0(IE0.W);
        z0();
        int i = this.e0;
        if (i > 0) {
            int[] iArr = this.g0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.HE0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d0 = new Object[]{i0};
        this.e0 = 1;
    }

    @Override // defpackage.HE0
    public final void d() {
        w0(IE0.Q);
        A0(((WN0) ((EE0) y0()).O.entrySet()).iterator());
    }

    @Override // defpackage.HE0
    public final String g0() {
        IE0 ie0S0 = s0();
        IE0 ie0 = IE0.T;
        if (ie0S0 != ie0 && ie0S0 != IE0.U) {
            throw new IllegalStateException("Expected " + ie0 + " but was " + ie0S0 + x0());
        }
        String strL = ((GE0) z0()).l();
        int i = this.e0;
        if (i > 0) {
            int[] iArr = this.g0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strL;
    }

    @Override // defpackage.HE0
    public final IE0 s0() {
        if (this.e0 == 0) {
            return IE0.X;
        }
        Object objY0 = y0();
        if (objY0 instanceof Iterator) {
            boolean z = this.d0[this.e0 - 2] instanceof EE0;
            Iterator it = (Iterator) objY0;
            if (!it.hasNext()) {
                return z ? IE0.R : IE0.P;
            }
            if (z) {
                return IE0.S;
            }
            A0(it.next());
            return s0();
        }
        if (objY0 instanceof EE0) {
            return IE0.Q;
        }
        if (objY0 instanceof C8664wE0) {
            return IE0.O;
        }
        if (!(objY0 instanceof GE0)) {
            if (objY0 instanceof DE0) {
                return IE0.W;
            }
            if (objY0 == i0) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        Serializable serializable = ((GE0) objY0).O;
        if (serializable instanceof String) {
            return IE0.T;
        }
        if (serializable instanceof Boolean) {
            return IE0.V;
        }
        if (serializable instanceof Number) {
            return IE0.U;
        }
        throw new AssertionError();
    }

    @Override // defpackage.HE0
    public final String toString() {
        return KE0.class.getSimpleName() + x0();
    }

    @Override // defpackage.HE0
    public final void w() {
        w0(IE0.P);
        z0();
        z0();
        int i = this.e0;
        if (i > 0) {
            int[] iArr = this.g0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final void w0(IE0 ie0) {
        if (s0() == ie0) {
            return;
        }
        throw new IllegalStateException("Expected " + ie0 + " but was " + s0() + x0());
    }

    public final String x0() {
        return " at path " + F();
    }

    @Override // defpackage.HE0
    public final void y() {
        w0(IE0.R);
        z0();
        z0();
        int i = this.e0;
        if (i > 0) {
            int[] iArr = this.g0;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public final Object y0() {
        return this.d0[this.e0 - 1];
    }

    public final Object z0() {
        Object[] objArr = this.d0;
        int i = this.e0 - 1;
        this.e0 = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }
}

package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class A01 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public A01(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
    }

    public final LinkedHashMap a(int i) {
        ZB0 zb0 = new ZB0(1, AbstractC9316yf3.i(i, 1, 8), 1);
        int iF = PU0.f(AbstractC7088qM.r(zb0, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        Iterator it = zb0.iterator();
        while (((YB0) it).Q) {
            Object next = ((TB0) it).next();
            linkedHashMap.put(next, b(((Number) next).intValue()) ? "on" : "off");
        }
        return linkedHashMap;
    }

    public final boolean b(int i) {
        return 1 <= i && i < 9 && ((this.a >> (i - 1)) & 1) == 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A01)) {
            return false;
        }
        A01 a01 = (A01) obj;
        return this.a == a01.a && this.b == a01.b && this.c == a01.c && this.d == a01.d && this.e == a01.e && this.f == a01.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(mask=");
        sb.append(this.a);
        sb.append(", unlocked=");
        sb.append(this.b);
        sb.append(", passwordDefault=");
        sb.append(this.c);
        sb.append(", pairingOpen=");
        sb.append(this.d);
        sb.append(", busy=");
        sb.append(this.e);
        sb.append(", lockedOut=");
        return PU1.e(sb, this.f, ")");
    }
}

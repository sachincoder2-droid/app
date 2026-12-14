package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class B80 {
    public static final B80 b = new B80(new PE2(null, null, null, null, false, null, 63));
    public static final B80 c = new B80(new PE2(null, null, null, null, true, null, 47));
    public final PE2 a;

    public B80(PE2 pe2) {
        this.a = pe2;
    }

    public final B80 a(B80 b80) {
        PE2 pe2 = b80.a;
        C2294Wb0 c2294Wb0 = pe2.a;
        PE2 pe3 = this.a;
        if (c2294Wb0 == null) {
            c2294Wb0 = pe3.a;
        }
        C2294Wb0 c2294Wb1 = c2294Wb0;
        C0013Ac2 c0013Ac2 = pe2.b;
        if (c0013Ac2 == null) {
            c0013Ac2 = pe3.b;
        }
        C0013Ac2 c0013Ac3 = c0013Ac2;
        C8123uD c8123uD = pe2.c;
        if (c8123uD == null) {
            c8123uD = pe3.c;
        }
        C8123uD c8123uD2 = c8123uD;
        C5530kY1 c5530kY1 = pe2.d;
        if (c5530kY1 == null) {
            c5530kY1 = pe3.d;
        }
        C5530kY1 c5530kY2 = c5530kY1;
        boolean z = pe2.e || pe3.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap(pe3.f);
        linkedHashMap.putAll(pe2.f);
        return new B80(new PE2(c2294Wb1, c0013Ac3, c8123uD2, c5530kY2, z, linkedHashMap));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof B80) && AbstractC2894ag3.b(((B80) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        PE2 pe2 = this.a;
        C2294Wb0 c2294Wb0 = pe2.a;
        sb.append(c2294Wb0 != null ? c2294Wb0.toString() : null);
        sb.append(",\nSlide - ");
        C0013Ac2 c0013Ac2 = pe2.b;
        sb.append(c0013Ac2 != null ? c0013Ac2.toString() : null);
        sb.append(",\nShrink - ");
        C8123uD c8123uD = pe2.c;
        sb.append(c8123uD != null ? c8123uD.toString() : null);
        sb.append(",\nScale - ");
        C5530kY1 c5530kY1 = pe2.d;
        sb.append(c5530kY1 != null ? c5530kY1.toString() : null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(pe2.e);
        return sb.toString();
    }
}

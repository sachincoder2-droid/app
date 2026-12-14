package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PE2 {
    public final C2294Wb0 a;
    public final C0013Ac2 b;
    public final C8123uD c;
    public final C5530kY1 d;
    public final boolean e;
    public final Map f;

    public PE2(C2294Wb0 c2294Wb0, C0013Ac2 c0013Ac2, C8123uD c8123uD, C5530kY1 c5530kY1, boolean z, Map map) {
        this.a = c2294Wb0;
        this.b = c0013Ac2;
        this.c = c8123uD;
        this.d = c5530kY1;
        this.e = z;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PE2)) {
            return false;
        }
        PE2 pe2 = (PE2) obj;
        return AbstractC2894ag3.b(this.a, pe2.a) && AbstractC2894ag3.b(this.b, pe2.b) && AbstractC2894ag3.b(this.c, pe2.c) && AbstractC2894ag3.b(this.d, pe2.d) && this.e == pe2.e && AbstractC2894ag3.b(this.f, pe2.f);
    }

    public final int hashCode() {
        C2294Wb0 c2294Wb0 = this.a;
        int iHashCode = (c2294Wb0 == null ? 0 : c2294Wb0.hashCode()) * 31;
        C0013Ac2 c0013Ac2 = this.b;
        int iHashCode2 = (iHashCode + (c0013Ac2 == null ? 0 : c0013Ac2.hashCode())) * 31;
        C8123uD c8123uD = this.c;
        int iHashCode3 = (iHashCode2 + (c8123uD == null ? 0 : c8123uD.hashCode())) * 31;
        C5530kY1 c5530kY1 = this.d;
        return this.f.hashCode() + AbstractC7055qD2.i((iHashCode3 + (c5530kY1 != null ? c5530kY1.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", hold=" + this.e + ", effectsMap=" + this.f + ')';
    }

    public /* synthetic */ PE2(C2294Wb0 c2294Wb0, C0013Ac2 c0013Ac2, C8123uD c8123uD, C5530kY1 c5530kY1, boolean z, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : c2294Wb0, (i & 2) != 0 ? null : c0013Ac2, (i & 4) != 0 ? null : c8123uD, (i & 8) == 0 ? c5530kY1 : null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? R50.O : linkedHashMap);
    }
}

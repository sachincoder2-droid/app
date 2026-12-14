package defpackage;

import androidx.compose.foundation.layout.a;

/* JADX INFO: renamed from: Fw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0612Fw1 {
    public final long a;
    public final InterfaceC1967Sx1 b;

    public C0612Fw1() {
        long jD = Qh3.d(4284900966L);
        C2175Ux1 c2175Ux1B = a.b(0.0f, 0.0f, 3);
        this.a = jD;
        this.b = c2175Ux1B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0612Fw1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C0612Fw1 c0612Fw1 = (C0612Fw1) obj;
        return C8427vM.c(this.a, c0612Fw1.a) && AbstractC2894ag3.b(this.b, c0612Fw1.b);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC2951au1.h(this.a, ", drawPadding=", sb);
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}

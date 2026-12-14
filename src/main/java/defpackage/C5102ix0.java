package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: ix0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5102ix0 extends AbstractC5370jx0 {
    public final byte[] a;
    public final C2296Wb2 b;
    public final String c;

    public C5102ix0(byte[] bArr, C2296Wb2 c2296Wb2, String str) {
        this.a = bArr;
        this.b = c2296Wb2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5102ix0)) {
            return false;
        }
        C5102ix0 c5102ix0 = (C5102ix0) obj;
        return AbstractC2894ag3.b(this.a, c5102ix0.a) && AbstractC2894ag3.b(this.b, c5102ix0.b) && AbstractC2894ag3.b(this.c, c5102ix0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Arrays.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbB = AbstractC2868ab2.b("Ok(bytes=", Arrays.toString(this.a), ", size=");
        sbB.append(this.b);
        sbB.append(", provider=");
        return NK.h(sbB, this.c, ")");
    }
}

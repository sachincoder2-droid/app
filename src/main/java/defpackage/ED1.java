package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ED1 {
    public final int a;
    public final byte[] b;
    public final int c;
    public final byte[] d;
    public final CD1 e;
    public final int f;

    public ED1(int i, byte[] bArr, int i2, byte[] bArr2, CD1 cd1, int i3) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = bArr2;
        this.e = cd1;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ED1)) {
            return false;
        }
        ED1 ed1 = (ED1) obj;
        return this.a == ed1.a && AbstractC2894ag3.b(this.b, ed1.b) && this.c == ed1.c && AbstractC2894ag3.b(this.d, ed1.d) && this.e == ed1.e && this.f == ed1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ((this.e.hashCode() + ((Arrays.hashCode(this.d) + AbstractC0707Gu0.q(this.c, (Arrays.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.b);
        String string2 = Arrays.toString(this.d);
        StringBuilder sb = new StringBuilder("Record(version=");
        AbstractC0094Ax.s(this.a, ", salt=", string, ", iterations=", sb);
        AbstractC0094Ax.s(this.c, ", verifier=", string2, ", kind=", sb);
        sb.append(this.e);
        sb.append(", length=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}

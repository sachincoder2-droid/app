package defpackage;

import java.io.File;

/* JADX INFO: renamed from: cV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3375cV {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final File f;
    public final String g;

    public C3375cV(int i, int i2, int i3, int i4, int i5, File file, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = file;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3375cV)) {
            return false;
        }
        C3375cV c3375cV = (C3375cV) obj;
        return this.a == c3375cV.a && this.b == c3375cV.b && this.c == c3375cV.c && this.d == c3375cV.d && this.e == c3375cV.e && AbstractC2894ag3.b(this.f, c3375cV.f) && AbstractC2894ag3.b(this.g, c3375cV.g);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
        File file = this.f;
        int iHashCode = (iQ + (file == null ? 0 : file.hashCode())) * 31;
        String str = this.g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(files=");
        sb.append(this.a);
        sb.append(", segments=");
        sb.append(this.b);
        sb.append(", forwarded=");
        sb.append(this.c);
        sb.append(", abstained=");
        sb.append(this.d);
        sb.append(", suppressed=");
        sb.append(this.e);
        sb.append(", csv=");
        sb.append(this.f);
        sb.append(", error=");
        return NK.h(sb, this.g, ")");
    }
}

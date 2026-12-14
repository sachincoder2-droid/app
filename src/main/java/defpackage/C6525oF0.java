package defpackage;

/* JADX INFO: renamed from: oF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6525oF0 {
    public final EnumC6257nF0 a;
    public final int b;
    public final String c;

    public C6525oF0(EnumC6257nF0 enumC6257nF0, int i, String str) {
        this.a = enumC6257nF0;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6525oF0)) {
            return false;
        }
        C6525oF0 c6525oF0 = (C6525oF0) obj;
        return this.a == c6525oF0.a && this.b == c6525oF0.b && AbstractC2894ag3.b(this.c, c6525oF0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(key=");
        sb.append(this.a);
        sb.append(", times=");
        sb.append(this.b);
        sb.append(", said=");
        return NK.h(sb, this.c, ")");
    }
}

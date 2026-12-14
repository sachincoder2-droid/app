package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LE {
    public final int a;
    public final EnumC4245fj1 b;
    public final int c;
    public final String d;
    public final String e;

    public LE(int i, EnumC4245fj1 enumC4245fj1, int i2, String str, String str2) {
        this.a = i;
        this.b = enumC4245fj1;
        this.c = i2;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LE)) {
            return false;
        }
        LE le = (LE) obj;
        return this.a == le.a && this.b == le.b && this.c == le.c && AbstractC2894ag3.b(this.d, le.d) && AbstractC2894ag3.b(this.e, le.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoachNote(ply=");
        sb.append(this.a);
        sb.append(", cls=");
        sb.append(this.b);
        sb.append(", lossCp=");
        sb.append(this.c);
        sb.append(", better=");
        sb.append(this.d);
        sb.append(", betterUci=");
        return NK.h(sb, this.e, ")");
    }
}

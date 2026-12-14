package defpackage;

/* JADX INFO: renamed from: In0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0887In0 {
    public final EnumC0783Hn0 a;
    public final String b;

    public C0887In0(EnumC0783Hn0 enumC0783Hn0, String str) {
        this.a = enumC0783Hn0;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0887In0)) {
            return false;
        }
        C0887In0 c0887In0 = (C0887In0) obj;
        return this.a == c0887In0.a && AbstractC2894ag3.b(this.b, c0887In0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Note(kind=");
        sb.append(this.a);
        sb.append(", tieWith=");
        return NK.h(sb, this.b, ")");
    }
}

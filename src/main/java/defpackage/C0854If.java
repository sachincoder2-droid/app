package defpackage;

/* JADX INFO: renamed from: If, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0854If {
    public final String a;
    public final String b;

    public C0854If(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0854If)) {
            return false;
        }
        C0854If c0854If = (C0854If) obj;
        return AbstractC2894ag3.b(this.a, c0854If.a) && AbstractC2894ag3.b(this.b, c0854If.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppEntry(pkg=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}

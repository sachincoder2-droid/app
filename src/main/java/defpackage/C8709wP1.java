package defpackage;

/* JADX INFO: renamed from: wP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8709wP1 {
    public final String a;
    public final String b;

    public C8709wP1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8709wP1)) {
            return false;
        }
        C8709wP1 c8709wP1 = (C8709wP1) obj;
        return AbstractC2894ag3.b(this.a, c8709wP1.a) && AbstractC2894ag3.b(this.b, c8709wP1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareTarget(className=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}

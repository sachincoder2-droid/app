package defpackage;

/* JADX INFO: renamed from: nH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6264nH extends AbstractC6379nh3 {
    public final String a;
    public final String b;

    public C6264nH(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6264nH)) {
            return false;
        }
        C6264nH c6264nH = (C6264nH) obj;
        return AbstractC2894ag3.b(this.a, c6264nH.a) && AbstractC2894ag3.b(this.b, c6264nH.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Backed(why=");
        sb.append(this.a);
        sb.append(", tool=");
        return NK.h(sb, this.b, ")");
    }
}

package defpackage;

/* JADX INFO: renamed from: zn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9617zn0 extends AbstractC0055An0 {
    public final String a;
    public final String b;

    public C9617zn0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9617zn0)) {
            return false;
        }
        C9617zn0 c9617zn0 = (C9617zn0) obj;
        return AbstractC2894ag3.b(this.a, c9617zn0.a) && AbstractC2894ag3.b(this.b, c9617zn0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Twin(twinName=");
        sb.append(this.a);
        sb.append(", twinRole=");
        return NK.h(sb, this.b, ")");
    }
}

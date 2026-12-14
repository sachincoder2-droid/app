package defpackage;

/* JADX INFO: renamed from: Nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1373Nf extends AbstractC1789Rf {
    public final String a;
    public final String b;

    public C1373Nf(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1373Nf)) {
            return false;
        }
        C1373Nf c1373Nf = (C1373Nf) obj;
        return AbstractC2894ag3.b(this.a, c1373Nf.a) && AbstractC2894ag3.b(this.b, c1373Nf.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NoShare(app=");
        sb.append(this.a);
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }
}

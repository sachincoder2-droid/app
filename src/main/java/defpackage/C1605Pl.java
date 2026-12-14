package defpackage;

/* JADX INFO: renamed from: Pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1605Pl {
    public final C3987em a;
    public final int b;

    public C1605Pl(C3987em c3987em, int i) {
        if (c3987em == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = c3987em;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1605Pl)) {
            return false;
        }
        C1605Pl c1605Pl = (C1605Pl) obj;
        return this.a.equals(c1605Pl.a) && this.b == c1605Pl.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{packet=");
        sb.append(this.a);
        sb.append(", jpegQuality=");
        return AbstractC3708dj.l(sb, this.b, "}");
    }
}

package defpackage;

/* JADX INFO: renamed from: Az2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0105Az2 {
    public final C0950Jd a;
    public C0950Jd b;
    public boolean c = false;
    public C8530vj1 d = null;

    public C0105Az2(C0950Jd c0950Jd, C0950Jd c0950Jd2) {
        this.a = c0950Jd;
        this.b = c0950Jd2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0105Az2)) {
            return false;
        }
        C0105Az2 c0105Az2 = (C0105Az2) obj;
        return AbstractC2894ag3.b(this.a, c0105Az2.a) && AbstractC2894ag3.b(this.b, c0105Az2.b) && this.c == c0105Az2.c && AbstractC2894ag3.b(this.d, c0105Az2.d);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        C8530vj1 c8530vj1 = this.d;
        return i + (c8530vj1 == null ? 0 : c8530vj1.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
    }
}

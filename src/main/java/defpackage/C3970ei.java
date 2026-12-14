package defpackage;

/* JADX INFO: renamed from: ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3970ei {
    public final String a;
    public final String b;
    public final C6613ob c;

    public C3970ei(String str, String str2, C6613ob c6613ob) {
        this.a = str;
        this.b = str2;
        this.c = c6613ob;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3970ei)) {
            return false;
        }
        C3970ei c3970ei = (C3970ei) obj;
        return AbstractC2894ag3.b(this.a, c3970ei.a) && AbstractC2894ag3.b(this.b, c3970ei.b) && AbstractC2894ag3.b(this.c, c3970ei.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
        C6613ob c6613ob = this.c;
        return iD + (c6613ob == null ? 0 : c6613ob.hashCode());
    }

    public final String toString() {
        return "AppRow(pkg=" + this.a + ", label=" + this.b + ", icon=" + this.c + ")";
    }
}

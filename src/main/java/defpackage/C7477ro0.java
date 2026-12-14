package defpackage;

/* JADX INFO: renamed from: ro0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7477ro0 {
    public final String a;
    public final C8427vM b;

    public C7477ro0(String str, C8427vM c8427vM) {
        this.a = str;
        this.b = c8427vM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7477ro0)) {
            return false;
        }
        C7477ro0 c7477ro0 = (C7477ro0) obj;
        return AbstractC2894ag3.b(this.a, c7477ro0.a) && AbstractC2894ag3.b(this.b, c7477ro0.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C8427vM c8427vM = this.b;
        return iHashCode + (c8427vM == null ? 0 : Long.hashCode(c8427vM.a));
    }

    public final String toString() {
        return "GzChoice(label=" + this.a + ", dot=" + this.b + ")";
    }
}

package defpackage;

/* JADX INFO: renamed from: py2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6984py2 extends J93 {
    public final String a;
    public final Integer b;

    public C6984py2(String str, Integer num) {
        this.a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6984py2)) {
            return false;
        }
        C6984py2 c6984py2 = (C6984py2) obj;
        return AbstractC2894ag3.b(this.a, c6984py2.a) && AbstractC2894ag3.b(this.b, c6984py2.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Unclear(lastLine=" + this.a + ", exitCode=" + this.b + ")";
    }
}

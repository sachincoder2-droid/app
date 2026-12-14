package defpackage;

/* JADX INFO: renamed from: jc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5279jc0 {
    public final String a;
    public final int b;

    public C5279jc0(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5279jc0)) {
            return false;
        }
        C5279jc0 c5279jc0 = (C5279jc0) obj;
        return AbstractC2894ag3.b(this.a, c5279jc0.a) && this.b == c5279jc0.b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Choice(title=" + this.a + ", from=" + NK.o(this.b) + ")";
    }
}

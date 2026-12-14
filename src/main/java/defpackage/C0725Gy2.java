package defpackage;

/* JADX INFO: renamed from: Gy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0725Gy2 extends L93 {
    public final AbstractC0517Ey2 b;

    public C0725Gy2(AbstractC0517Ey2 abstractC0517Ey2) {
        this.b = abstractC0517Ey2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0725Gy2) && AbstractC2894ag3.b(this.b, ((C0725Gy2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Gate(outcome=" + this.b + ")";
    }
}

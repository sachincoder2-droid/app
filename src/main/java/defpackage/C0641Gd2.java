package defpackage;

/* JADX INFO: renamed from: Gd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0641Gd2 implements InterfaceC0745Hd2 {
    public final C5286jd2 a;
    public final C5020id2 b;

    public C0641Gd2(C5286jd2 c5286jd2, C5020id2 c5020id2) {
        this.a = c5286jd2;
        this.b = c5020id2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0641Gd2)) {
            return false;
        }
        C0641Gd2 c0641Gd2 = (C0641Gd2) obj;
        return AbstractC2894ag3.b(this.a, c0641Gd2.a) && AbstractC2894ag3.b(this.b, c0641Gd2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "One(device=" + this.a + ", channel=" + this.b + ")";
    }
}

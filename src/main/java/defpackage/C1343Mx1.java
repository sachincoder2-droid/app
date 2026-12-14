package defpackage;

/* JADX INFO: renamed from: Mx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1343Mx1 implements InterfaceC1551Ox1 {
    public final C6835pP2 a;

    public C1343Mx1(C6835pP2 c6835pP2) {
        this.a = c6835pP2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1343Mx1) && AbstractC2894ag3.b(this.a, ((C1343Mx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Own(shape=" + this.a + ")";
    }
}

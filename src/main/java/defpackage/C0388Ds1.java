package defpackage;

/* JADX INFO: renamed from: Ds1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0388Ds1 implements InterfaceC0492Es1 {
    public final C7325rE1 a;

    public C0388Ds1(C7325rE1 c7325rE1) {
        this.a = c7325rE1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0388Ds1) && AbstractC2894ag3.b(this.a, ((C0388Ds1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Whole(bundle=" + this.a + ")";
    }
}

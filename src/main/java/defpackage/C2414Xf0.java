package defpackage;

/* JADX INFO: renamed from: Xf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2414Xf0 implements InterfaceC2622Zf0 {
    public final C2206Vf0 a;

    public C2414Xf0(C2206Vf0 c2206Vf0) {
        this.a = c2206Vf0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2414Xf0) && AbstractC2894ag3.b(this.a, ((C2414Xf0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "One(folder=" + this.a + ")";
    }
}

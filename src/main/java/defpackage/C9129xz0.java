package defpackage;

/* JADX INFO: renamed from: xz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9129xz0 implements InterfaceC9665zz0 {
    public final C0794Hq a;

    public C9129xz0(C0794Hq c0794Hq) {
        this.a = c0794Hq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9129xz0) && AbstractC2894ag3.b(this.a, ((C9129xz0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Live(editor=" + this.a + ")";
    }
}

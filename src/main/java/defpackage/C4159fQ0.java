package defpackage;

/* JADX INFO: renamed from: fQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4159fQ0 implements InterfaceC5765lQ0 {
    public final C1058Ke a;

    public C4159fQ0(C1058Ke c1058Ke) {
        this.a = c1058Ke;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4159fQ0) && AbstractC2894ag3.b(this.a, ((C4159fQ0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotShown(archive=" + this.a + ")";
    }
}

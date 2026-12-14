package defpackage;

/* JADX INFO: renamed from: Yv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2583Yv1 extends AbstractC2959aw1 {
    public final C6298nP1 a;

    public C2583Yv1(C6298nP1 c6298nP1) {
        this.a = c6298nP1;
    }

    @Override // defpackage.AbstractC2959aw1
    public final C6298nP1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2583Yv1) {
            return AbstractC2894ag3.b(this.a, ((C2583Yv1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

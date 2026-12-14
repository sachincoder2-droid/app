package defpackage;

/* JADX INFO: renamed from: aS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2829aS0 {
    public final GT0 a;
    public final C6313nT0 b;

    public /* synthetic */ C2829aS0() {
        this(new GT0(0, 0), null);
    }

    public static C2829aS0 a(C2829aS0 c2829aS0, C6313nT0 c6313nT0) {
        GT0 gt0 = c2829aS0.a;
        c2829aS0.getClass();
        return new C2829aS0(gt0, c6313nT0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2829aS0)) {
            return false;
        }
        C2829aS0 c2829aS0 = (C2829aS0) obj;
        return AbstractC2894ag3.b(this.a, c2829aS0.a) && AbstractC2894ag3.b(this.b, c2829aS0.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C6313nT0 c6313nT0 = this.b;
        return iHashCode + (c6313nT0 == null ? 0 : c6313nT0.hashCode());
    }

    public final String toString() {
        return "LudoData(stats=" + this.a + ", current=" + this.b + ")";
    }

    public C2829aS0(GT0 gt0, C6313nT0 c6313nT0) {
        this.a = gt0;
        this.b = c6313nT0;
    }
}

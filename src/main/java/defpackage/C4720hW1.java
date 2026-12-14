package defpackage;

/* JADX INFO: renamed from: hW1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4720hW1 implements InterfaceC3292cA0 {
    public final boolean a;
    public final float b;
    public final long c;

    public C4720hW1(float f, long j, boolean z) {
        this.a = z;
        this.b = f;
        this.c = j;
    }

    @Override // defpackage.InterfaceC3292cA0
    public final InterfaceC4458gY b(C1703Qj1 c1703Qj1) {
        C7939tY c7939tY = new C7939tY(this, 1);
        return new C8475vY(c1703Qj1, this.a, this.b, c7939tY);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4720hW1)) {
            return false;
        }
        C4720hW1 c4720hW1 = (C4720hW1) obj;
        if (this.a == c4720hW1.a && K10.a(this.b, c4720hW1.b) && AbstractC2894ag3.b(null, null)) {
            return C8427vM.c(this.c, c4720hW1.c);
        }
        return false;
    }

    public final int hashCode() {
        int iG = AbstractC1258Mc0.g(this.b, Boolean.hashCode(this.a) * 31, 961);
        int i = C8427vM.i;
        return Long.hashCode(this.c) + iG;
    }
}

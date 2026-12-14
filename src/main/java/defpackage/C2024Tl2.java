package defpackage;

/* JADX INFO: renamed from: Tl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2024Tl2 implements InterfaceC5005ia2 {
    public final long O;
    public final long P;

    public C2024Tl2(long j, long j2) {
        this.O = j;
        this.P = j2;
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC2951au1.f(j, "stopTimeout(", " ms) cannot be negative").toString());
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(AbstractC2951au1.f(j2, "replayExpiration(", " ms) cannot be negative").toString());
        }
    }

    @Override // defpackage.InterfaceC5005ia2
    public final InterfaceC9308ye0 b(C6676oo2 c6676oo2) {
        C1816Rl2 c1816Rl2 = new C1816Rl2(this, null);
        int i = AbstractC1786Re0.a;
        return AbstractC7301r83.c(new C1163Le0(new ID(c1816Rl2, c6676oo2, O50.O, -2, 1), new C1920Sl2(2, null), 1));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2024Tl2) {
            C2024Tl2 c2024Tl2 = (C2024Tl2) obj;
            if (this.O == c2024Tl2.O && this.P == c2024Tl2.P) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.P) + (Long.hashCode(this.O) * 31);
    }

    public final String toString() {
        C3348cO0 c3348cO0 = new C3348cO0(2);
        long j = this.O;
        if (j > 0) {
            c3348cO0.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.P;
        if (j2 < Long.MAX_VALUE) {
            c3348cO0.add("replayExpiration=" + j2 + "ms");
        }
        return AbstractC6079mb1.g(new StringBuilder("SharingStarted.WhileSubscribed("), AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO0), null, null, null, null, 63), ')');
    }
}

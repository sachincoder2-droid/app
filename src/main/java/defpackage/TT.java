package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TT implements JJ1 {
    public final long a;

    public TT(long j) {
        this.a = j;
    }

    @Override // defpackage.JJ1
    public final long a(C2765aC0 c2765aC0, long j, EnumC8144uI0 enumC8144uI0, long j2) {
        int i = c2765aC0.a;
        long j3 = this.a;
        return Kf3.a(WW.e(i + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), enumC8144uI0 == EnumC8144uI0.O), WW.e(c2765aC0.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true));
    }
}

package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: fe0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4219fe0 extends AbstractC6108mh0 {
    public final long P;
    public final boolean Q;
    public long R;

    public C4219fe0(InterfaceC6656oj2 interfaceC6656oj2, long j, boolean z) {
        super(interfaceC6656oj2);
        this.P = j;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        long j2 = this.R;
        long j3 = this.P;
        if (j2 > j3) {
            j = 0;
        } else if (this.Q) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long jX = this.O.X(c0702Gt, j);
        if (jX != -1) {
            this.R += jX;
        }
        long j5 = this.R;
        if ((j5 >= j3 || jX != -1) && j5 <= j3) {
            return jX;
        }
        if (jX > 0 && j5 > j3) {
            long j6 = c0702Gt.P - (j5 - j3);
            C0702Gt c0702Gt2 = new C0702Gt();
            c0702Gt2.S(c0702Gt);
            c0702Gt.j(c0702Gt2, j6);
            c0702Gt2.c();
        }
        StringBuilder sbA = AbstractC2868ab2.a(j3, "expected ", " bytes but got ");
        sbA.append(this.R);
        throw new IOException(sbA.toString());
    }
}

package defpackage;

import android.media.AudioRecord;
import android.os.SystemClock;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: renamed from: cl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3451cl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC4414gN S;
    public final /* synthetic */ AudioRecord T;
    public final /* synthetic */ byte[] U;
    public final /* synthetic */ C4522gl2 V;
    public final /* synthetic */ C5671l40 W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3451cl2(C4682hN c4682hN, AudioRecord audioRecord, byte[] bArr, C4522gl2 c4522gl2, C5671l40 c5671l40, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c4682hN;
        this.T = audioRecord;
        this.U = bArr;
        this.V = c4522gl2;
        this.W = c5671l40;
        this.X = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3451cl2 c3451cl2 = (C3451cl2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3451cl2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3451cl2((C4682hN) this.S, this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        while (!((C5181jE0) this.S).h0() && AbstractC7981tg3.l(this.P)) {
            AudioRecord audioRecord = this.T;
            byte[] bArr = this.U;
            int i = audioRecord.read(bArr, 0, bArr.length);
            if (i <= 0) {
                break;
            }
            byte[] bArrCopyOf = Arrays.copyOf(this.U, i);
            InterfaceC8130uE2 interfaceC8130uE2 = this.V.b;
            if (interfaceC8130uE2 == null || !interfaceC8130uE2.a()) {
                C5671l40 c5671l40 = this.W;
                c5671l40.getClass();
                if (bArrCopyOf.length != 0) {
                    C8791wi c8791wi = c5671l40.c;
                    c8791wi.h(bArrCopyOf);
                    c5671l40.b += bArrCopyOf.length;
                    while (c5671l40.b > 128000 && c8791wi.Q > 1) {
                        byte[] bArr2 = (byte[]) c8791wi.o();
                        c5671l40.b -= bArr2.length;
                        c5671l40.a += (long) bArr2.length;
                    }
                }
            } else {
                if (!this.W.c.isEmpty()) {
                    C5671l40 c5671l41 = this.W;
                    int i2 = c5671l41.b;
                    long j = c5671l41.a;
                    while (true) {
                        C8791wi c8791wi2 = c5671l41.c;
                        if (!(!c8791wi2.isEmpty())) {
                            break;
                        }
                        interfaceC8130uE2.b((byte[]) c8791wi2.o());
                    }
                    c5671l41.b = 0;
                    File file = AbstractC3806e6.a;
                    long j2 = 32000;
                    long j3 = (((long) i2) * 1000) / j2;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - this.X;
                    String strF = j > 0 ? AbstractC2951au1.f((j * 1000) / j2, ", ", " ms too old and dropped") : "";
                    StringBuilder sbA = AbstractC2868ab2.a(j3, "EARS caught up — ", " ms kept from before the transcriber was ready (");
                    sbA.append(jElapsedRealtime);
                    sbA.append(" ms after open");
                    sbA.append(strF);
                    AbstractC0094Ax.y(sbA, ")");
                }
                interfaceC8130uE2.b(bArrCopyOf);
            }
        }
        return UG2.a;
    }
}

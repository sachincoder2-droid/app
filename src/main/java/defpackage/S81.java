package defpackage;

import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class S81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ short[] U;
    public final /* synthetic */ String V;
    public final /* synthetic */ MayaForegroundService W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S81(short[] sArr, String str, MayaForegroundService mayaForegroundService, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = sArr;
        this.V = str;
        this.W = mayaForegroundService;
        this.X = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((S81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        S81 s81 = new S81(this.U, this.V, this.W, this.X, interfaceC4174fU);
        s81.T = obj;
        return s81;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        boolean z;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int length = this.U.length;
            float[] fArr = new float[length];
            for (int i2 = 0; i2 < length; i2++) {
                fArr[i2] = this.U[i2] / 32768.0f;
            }
            try {
                nu1 = C2912ak2.d.k(this.W.getApplicationContext()).b(fArr);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            float[] fArr2 = (float[]) nu1;
            if (fArr2 == null) {
                return ug2;
            }
            float length2 = fArr2.length / 16000.0f;
            if (length2 < 0.5f) {
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.v("WAKE verify: speech=", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length2)}, 1)), "s — too short, allowed");
                return ug2;
            }
            try {
                nu2 = C9238yN2.B(fArr2, true);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            C7898tN2 c7898tN2 = (C7898tN2) nu2;
            if (c7898tN2 == null) {
                return ug2;
            }
            String str = this.V;
            String str2 = c7898tN2.b;
            int i3 = c7898tN2.h;
            boolean zA = c7898tN2.a();
            if (!str.equals("everyone") && length2 >= 0.5f) {
                int iC = AbstractC0094Ax.C(i3);
                if (iC == 0 || iC == 1) {
                    if (!zA) {
                        C9238yN2 c9238yN2 = C9238yN2.a;
                        z = C9238yN2.q(str).equals("boss") ? str2.equals("boss") : true ? false : true;
                    }
                } else if (iC != 2) {
                    if (iC != 3 && iC != 4) {
                        throw new C6288nN();
                    }
                }
            }
            File file2 = AbstractC3806e6.a;
            int i4 = c7898tN2.h;
            String str3 = c7898tN2.b;
            String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{new Float(c7898tN2.c)}, 1));
            String str5 = String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length2)}, 1));
            String str6 = this.V;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            String str7 = z ? "-> REJECTED" : "-> allowed";
            StringBuilder sb = new StringBuilder("WAKE verify: conf=");
            sb.append(AbstractC7055qD2.v(i4));
            sb.append(" role=");
            sb.append(str3);
            sb.append(" score=");
            AbstractC0707Gu0.p(sb, str4, " speech=", str5, "s mode=");
            sb.append(str6);
            sb.append(" ms=");
            sb.append(jElapsedRealtime2);
            AbstractC0094Ax.z(sb, " ", str7);
            if (z && this.W.H4 == this.X && !this.W.e0) {
                C6946pp0 c6946pp0 = AbstractC8996xU0.a;
                R81 r81 = new R81(this.X, null, this.W);
                this.S = 1;
                if (AbstractC5030if3.h(c6946pp0, r81, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}

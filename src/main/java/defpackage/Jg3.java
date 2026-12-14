package defpackage;

import android.os.SystemClock;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.Locale;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public abstract class Jg3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    public static final void a(C6986pz0 c6986pz0, String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1035765589);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1206Lp c1206Lp = C8289uq0.b0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 88);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            Ze3.a(interfaceC0035Ai0, interfaceC3170bi1L, false, Ye3.d(j, C4506gi.c().p, c7639sQ), null, ZF2.m(1664272488, c7639sQ, new C5786lV1(0, c6986pz0, str)), c7639sQ, ((i2 >> 9) & 14) | 196656, 20);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 8));
            ZA2 za2L = C6536oI.L();
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ, (i2 >> 3) & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new TD(c6986pz0, str, j, interfaceC0035Ai0, i, 1);
        }
    }

    public static final void b(CR0 cr0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(368191679);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(cr0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 144;
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
            QW1 qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
            C4506gi.a.a();
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(3, cr0.a, a.b(interfaceC3170bi1A, C4506gi.c().h, AbstractC5416k63.a), qw1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            if (cr0.c == null) {
                c7639sQ.b0(2135224034);
                AbstractC5030if3.a(AbstractC9291ya3.d(R.drawable.maya_logo, c7639sQ), null, AbstractC7183qh3.a(d.l(c2527Yh1, f), qw1), null, C6044mT.a, 0.0f, null, c7639sQ, 24632, 104);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(2135493145);
                AbstractC3760dw0.a(cr0.c, null, d.l(c2527Yh1, 72), cr0.a, c7639sQ, 432, 0);
                c7639sQ.r(false);
            }
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(cr0, i, 19);
        }
    }

    public static final void c(C6986pz0 c6986pz0, String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        long j2;
        c7639sQ.d0(-1821682727);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1206Lp c1206Lp = C8289uq0.b0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 64);
            if (z) {
                C4506gi.a.a();
                j = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().i;
            }
            if (z) {
                C4506gi.a.a();
                j2 = C4506gi.c().f;
            } else {
                C4506gi.a.a();
                j2 = C4506gi.c().p;
            }
            Ze3.a(interfaceC0035Ai0, interfaceC3170bi1L, false, Ye3.d(j, j2, c7639sQ), null, ZF2.m(-1562061972, c7639sQ, new C5786lV1(1, c6986pz0, str)), c7639sQ, ((i2 >> 9) & 14) | 196656, 20);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i2 >> 3) & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8((Object) c6986pz0, (Object) str, z, (InterfaceC0347Di0) interfaceC0035Ai0, i, 9);
        }
    }

    public static final void d(long j, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1857610126);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1354916749);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = S03.e(SystemClock.elapsedRealtime());
                c7639sQ.l0(objQ);
            }
            C8590vy1 c8590vy1 = (C8590vy1) objQ;
            c7639sQ.r(false);
            Long lValueOf = Long.valueOf(j);
            c7639sQ.b0(1354919784);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C6322nV1(c8590vy1, null);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, lValueOf);
            long jC = AbstractC9316yf3.c((c8590vy1.h() - j) / 1000, 0L);
            long j2 = 60;
            String str = String.format(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jC / j2), Long.valueOf(jC % j2)}, 2));
            ZA2 za2Q = C6536oI.Q();
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2Q, c7639sQ, 0, 0, 65530);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new WD(j, i, 6);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x0248  */
    /* JADX WARN: Code duplicated, block: B:116:0x024f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0253  */
    /* JADX WARN: Code duplicated, block: B:120:0x0268  */
    /* JADX WARN: Code duplicated, block: B:123:0x0279  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:130:0x0309  */
    /* JADX WARN: Code duplicated, block: B:131:0x0311  */
    /* JADX WARN: Code duplicated, block: B:133:0x0315  */
    /* JADX WARN: Code duplicated, block: B:134:0x0318  */
    /* JADX WARN: Code duplicated, block: B:138:0x036e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0370  */
    /* JADX WARN: Code duplicated, block: B:141:0x037b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0381  */
    /* JADX WARN: Code duplicated, block: B:144:0x0389  */
    /* JADX WARN: Code duplicated, block: B:145:0x0391  */
    /* JADX WARN: Code duplicated, block: B:146:0x0399  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:156:0x0422  */
    /* JADX WARN: Code duplicated, block: B:158:0x0479  */
    /* JADX WARN: Code duplicated, block: B:160:0x0482  */
    /* JADX WARN: Code duplicated, block: B:161:0x0494  */
    /* JADX WARN: Code duplicated, block: B:163:0x0498  */
    /* JADX WARN: Code duplicated, block: B:166:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:169:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:173:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:174:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:177:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:178:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:181:0x04db  */
    /* JADX WARN: Code duplicated, block: B:183:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:184:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:186:0x0527  */
    /* JADX WARN: Code duplicated, block: B:188:0x052b  */
    /* JADX WARN: Code duplicated, block: B:190:0x054d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0554  */
    /* JADX WARN: Code duplicated, block: B:193:0x055a  */
    /* JADX WARN: Code duplicated, block: B:196:0x056b  */
    /* JADX WARN: Code duplicated, block: B:200:0x057f  */
    /* JADX WARN: Code duplicated, block: B:204:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:209:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:213:0x0606  */
    /* JADX WARN: Code duplicated, block: B:216:0x060f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0613  */
    /* JADX WARN: Code duplicated, block: B:219:0x061b  */
    /* JADX WARN: Code duplicated, block: B:220:0x061f  */
    /* JADX WARN: Code duplicated, block: B:222:0x0668  */
    /* JADX WARN: Code duplicated, block: B:224:0x066c  */
    /* JADX WARN: Code duplicated, block: B:227:0x068c  */
    /* JADX WARN: Code duplicated, block: B:229:0x069f  */
    /* JADX WARN: Code duplicated, block: B:231:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:233:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:234:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:237:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:241:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:244:0x0739  */
    /* JADX WARN: Code duplicated, block: B:246:0x073d  */
    /* JADX WARN: Code duplicated, block: B:248:0x074b  */
    /* JADX WARN: Code duplicated, block: B:250:0x0771  */
    /* JADX WARN: Code duplicated, block: B:252:0x0776  */
    /* JADX WARN: Code duplicated, block: B:254:0x0794  */
    /* JADX WARN: Code duplicated, block: B:256:0x079b  */
    /* JADX WARN: Code duplicated, block: B:257:0x079f  */
    /* JADX WARN: Code duplicated, block: B:260:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:262:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:264:0x0801  */
    /* JADX WARN: Code duplicated, block: B:266:0x0805  */
    /* JADX WARN: Code duplicated, block: B:268:0x080a  */
    /* JADX WARN: Code duplicated, block: B:270:0x082a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0831  */
    /* JADX WARN: Code duplicated, block: B:273:0x0835  */
    /* JADX WARN: Code duplicated, block: B:276:0x0842  */
    /* JADX WARN: Code duplicated, block: B:278:0x0850  */
    /* JADX WARN: Code duplicated, block: B:281:0x0863  */
    /* JADX WARN: Code duplicated, block: B:283:0x087e  */
    /* JADX WARN: Code duplicated, block: B:285:0x0885  */
    /* JADX WARN: Code duplicated, block: B:286:0x0889  */
    /* JADX WARN: Code duplicated, block: B:289:0x0896  */
    /* JADX WARN: Code duplicated, block: B:291:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:294:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:295:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:297:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:298:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:300:0x0902  */
    /* JADX WARN: Code duplicated, block: B:302:0x0906  */
    /* JADX WARN: Code duplicated, block: B:304:0x093b  */
    /* JADX WARN: Code duplicated, block: B:306:0x093f  */
    /* JADX WARN: Code duplicated, block: B:312:0x097a  */
    /* JADX WARN: Code duplicated, block: B:314:0x0986  */
    public static final void e(AbstractC9537zV1 abstractC9537zV1, boolean z, boolean z2, C4984iV1 c4984iV1, C5250jV1 c5250jV1, C5250jV1 c5250jV2, InterfaceC0035Ai0 interfaceC0035Ai0, C5250jV1 c5250jV3, C4984iV1 c4984iV2, C7639sQ c7639sQ, int i) {
        C7393rV1 c7393rV1;
        CR0 cr0;
        CR0 cr1;
        C2527Yh1 c2527Yh1;
        float f;
        C1206Lp c1206Lp;
        C6536oI c6536oI;
        MM mmA;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        InterfaceC5041ii interfaceC5041ii;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        MP mp5;
        MP mp6;
        float f2;
        CV1 cv1;
        CV1 cv2;
        String strI;
        String strJ;
        GV1 gv1;
        int i3;
        Integer numValueOf;
        boolean z3;
        C6536oI c6536oI2;
        InterfaceC5041ii interfaceC5041ii2;
        C4643hD0 c4643hD1;
        C1206Lp c1206Lp2;
        MP mp7;
        MP mp8;
        boolean z4;
        MM mmA2;
        int i4;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C4643hD0 c4643hD2;
        C4643hD0 c4643hD3;
        String str;
        int iHashCode;
        int i5;
        int i6;
        C1309Mp c1309Mp;
        MP mp9;
        InterfaceC5041ii interfaceC5041ii3;
        C4643hD0 c4643hD4;
        MP mp10;
        boolean z5;
        int i7;
        boolean z6;
        MM mmA3;
        int i8;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        int i9;
        C2527Yh1 c2527Yh2;
        int i10;
        int i11;
        boolean z7;
        boolean z8;
        C3118bX1 c3118bX1B;
        int i12;
        AB1 ab1N4;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        C6986pz0 c6986pz0W;
        int i13;
        C3118bX1 c3118bX1B2;
        int i14;
        AB1 ab1N5;
        InterfaceC3170bi1 interfaceC3170bi1C5;
        C3118bX1 c3118bX1B3;
        int i15;
        AB1 ab1N6;
        InterfaceC3170bi1 interfaceC3170bi1C6;
        c7639sQ.d0(-895224055);
        int i16 = (i & 14) == 0 ? (c7639sQ.g(abstractC9537zV1) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i16 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i16 |= c7639sQ.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i16 |= c7639sQ.i(c4984iV1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i16 |= c7639sQ.i(c5250jV1) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i16 |= c7639sQ.i(c5250jV2) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i16 |= c7639sQ.i(interfaceC0035Ai0) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i16 |= c7639sQ.i(c5250jV3) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i16 |= c7639sQ.i(c4984iV2) ? 67108864 : 33554432;
        }
        if ((191739611 & i16) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z9 = abstractC9537zV1 instanceof C9269yV1;
            if (z9) {
                c7393rV1 = ((C9269yV1) abstractC9537zV1).b;
            } else if (abstractC9537zV1 instanceof C7929tV1) {
                c7393rV1 = ((C7929tV1) abstractC9537zV1).b;
            } else if (abstractC9537zV1 instanceof C8733wV1) {
                c7393rV1 = ((C8733wV1) abstractC9537zV1).b;
            } else if (abstractC9537zV1 instanceof C8197uV1) {
                c7393rV1 = ((C8197uV1) abstractC9537zV1).b;
            } else if (abstractC9537zV1 instanceof C8465vV1) {
                c7393rV1 = ((C8465vV1) abstractC9537zV1).b;
            } else {
                if (!AbstractC2894ag3.b(abstractC9537zV1, C9001xV1.a)) {
                    throw new C6288nN();
                }
                c7393rV1 = C7393rV1.c;
            }
            CV1 cv3 = c7393rV1.a;
            c7639sQ.b0(1629943973);
            int iOrdinal = cv3.ordinal();
            if (iOrdinal == 0) {
                C5442kC1 c5442kC1D = AbstractC4743hb3.d(EnumC4104fC1.MAYA);
                cr0 = new CR0(c5442kC1D.a, c5442kC1D.a(), null);
            } else if (iOrdinal == 1) {
                C5442kC1 c5442kC1D2 = AbstractC4743hb3.d(EnumC4104fC1.FRIDAY);
                cr0 = new CR0(c5442kC1D2.a, c5442kC1D2.a(), c5442kC1D2.f);
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    C5442kC1 c5442kC1D3 = AbstractC4743hb3.d(EnumC4104fC1.VENOM);
                    cr0 = new CR0(c5442kC1D3.a, c5442kC1D3.a(), c5442kC1D3.f);
                } else if (iOrdinal == 4) {
                    c7393rV1 = c7393rV1;
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    long j = C4506gi.c().o;
                    c4506gi.a();
                    C8427vM c8427vM = new C8427vM(C4506gi.c().f);
                    c4506gi.a();
                    cr1 = new CR0(j, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().f)), 0.0f, 0.0f, 14), AbstractC6726p03.j());
                } else {
                    if (iOrdinal != 5) {
                        throw new C6288nN();
                    }
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    long j2 = C4506gi.c().k;
                    c4506gi2.a();
                    c7393rV1 = c7393rV1;
                    C8427vM c8427vM2 = new C8427vM(C4506gi.c().f);
                    c4506gi2.a();
                    cr1 = new CR0(j2, C0675Gm0.d0(AbstractC6820pM.i(c8427vM2, new C8427vM(C4506gi.c().f)), 0.0f, 0.0f, 14), null);
                }
                c7639sQ.r(false);
                c2527Yh1 = C2527Yh1.b;
                f = 24;
                InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(Dg3.n(a.a(d.c, (AbstractC9449z92) cr1.b, null, 6)), f);
                c1206Lp = C8289uq0.b0;
                c6536oI = AbstractC8255ui.c;
                mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                i2 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                interfaceC5041ii = c7639sQ.a;
                if (interfaceC5041ii instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, mmA);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    mp4 = mp2;
                } else {
                    mp4 = mp2;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    }
                    mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                    C7393rV1 c7393rV2 = c7393rV1;
                    mp6 = mp4;
                    DA2.b(PU1.d(c2527Yh1, 48, c7639sQ, R.string.system_ring_caller, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 0, 0, 65530);
                    f2 = 8;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                    cv1 = CV1.R;
                    cv2 = c7393rV2.a;
                    if (cv2 == cv1) {
                        strJ = PU1.c(c7639sQ, 1281353022, R.string.system_ring_incoming, c7639sQ, false);
                    } else {
                        c7639sQ.b0(1281355061);
                        c7639sQ.b0(-2080365975);
                        if (cv2 == CV1.Q) {
                            strI = AbstractC5952m63.i(R.string.system_ring_persona_maya, c7639sQ);
                        } else if (cv2 == CV1.R) {
                            strI = "";
                        } else {
                            strI = cv2.P;
                        }
                        c7639sQ.r(false);
                        strJ = AbstractC5952m63.j(R.string.system_ring_from, new Object[]{strI}, c7639sQ);
                        c7639sQ.r(false);
                    }
                    DA2.b(strJ, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                    gv1 = c7393rV2.b;
                    if (gv1 == null) {
                        i3 = -1;
                    } else {
                        i3 = AbstractC6590oV1.a[gv1.ordinal()];
                    }
                    switch (i3) {
                        case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                            numValueOf = null;
                            break;
                        case 0:
                        default:
                            throw new C6288nN();
                        case 1:
                            numValueOf = Integer.valueOf(R.string.system_ring_kind_news);
                            break;
                        case 2:
                            numValueOf = Integer.valueOf(R.string.system_ring_kind_question);
                            break;
                        case 3:
                            numValueOf = Integer.valueOf(R.string.system_ring_kind_reminder);
                            break;
                        case 4:
                            numValueOf = Integer.valueOf(R.string.system_ring_kind_job_done);
                            break;
                        case 5:
                            numValueOf = Integer.valueOf(R.string.system_ring_kind_call_back);
                            break;
                        case 6:
                            numValueOf = Integer.valueOf(R.string.system_ring_kind_customer);
                            break;
                    }
                    c7639sQ.b0(1281361798);
                    if (numValueOf != null) {
                        DA2.b(PU1.d(c2527Yh1, 4, c7639sQ, numValueOf.intValue(), c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    }
                    c7639sQ.r(false);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 40));
                    b(cr1, c7639sQ, 0);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                    z3 = abstractC9537zV1 instanceof C7929tV1;
                    if (z3) {
                        c7639sQ.b0(1067847139);
                        DA2.b(AbstractC5952m63.i(R.string.system_ring_connecting, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else if (abstractC9537zV1 instanceof C8733wV1) {
                        c7639sQ.b0(1281377380);
                        d(((C8733wV1) abstractC9537zV1).c, c7639sQ, 0);
                        c7639sQ.r(false);
                    } else {
                        if (abstractC9537zV1 instanceof C8197uV1) {
                            c7639sQ.b0(1068053103);
                            switch (((C8197uV1) abstractC9537zV1).c) {
                                case "peer_silent":
                                case "relay_lost":
                                    i6 = R.string.system_ring_ended_lost;
                                    break;
                                case "error":
                                    i6 = R.string.system_ring_ended_error;
                                    break;
                                case "declined":
                                    i6 = R.string.system_ring_ended_declined;
                                    break;
                                case "gsm_call":
                                    i6 = R.string.system_ring_ended_gsm;
                                    break;
                                default:
                                    i6 = R.string.system_ring_ended;
                                    break;
                            }
                            DA2.b(AbstractC5952m63.i(i6, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                            c7639sQ.r(false);
                        } else if (abstractC9537zV1 instanceof C8465vV1) {
                            c7639sQ.b0(1281384070);
                            mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                            i4 = c7639sQ.P;
                            ab1N2 = c7639sQ.n();
                            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                            if (interfaceC5041ii instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c4643hD2 = c4643hD0;
                                c7639sQ.m(c4643hD2);
                            } else {
                                c4643hD2 = c4643hD0;
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, mmA2);
                            Ve3.g(c7639sQ, mp6, ab1N2);
                            if (c7639sQ.O) {
                                c4643hD3 = c4643hD2;
                            } else {
                                c4643hD3 = c4643hD2;
                                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                                }
                                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                                mp7 = mp6;
                                interfaceC5041ii2 = interfaceC5041ii;
                                mp8 = mp5;
                                c6536oI2 = c6536oI;
                                c4643hD1 = c4643hD3;
                                c1206Lp2 = c1206Lp;
                                DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                                str = ((C8465vV1) abstractC9537zV1).c;
                                iHashCode = str.hashCode();
                                if (iHashCode != -1183699191) {
                                    if (iHashCode != 108103) {
                                        if (iHashCode != 451121863 && str.equals("mic_permission")) {
                                            i5 = R.string.system_ring_failed_mic_permission;
                                        } else {
                                            i5 = R.string.system_ring_failed_relay;
                                        }
                                    } else if (str.equals("mic")) {
                                        i5 = R.string.system_ring_failed_mic;
                                    } else {
                                        i5 = R.string.system_ring_failed_relay;
                                    }
                                } else if (str.equals("invite")) {
                                    i5 = R.string.system_ring_failed_invite;
                                } else {
                                    i5 = R.string.system_ring_failed_relay;
                                }
                                DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                                z4 = true;
                                c7639sQ.r(true);
                                c7639sQ.r(false);
                            }
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                            mp7 = mp6;
                            interfaceC5041ii2 = interfaceC5041ii;
                            mp8 = mp5;
                            c6536oI2 = c6536oI;
                            c4643hD1 = c4643hD3;
                            c1206Lp2 = c1206Lp;
                            DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                            str = ((C8465vV1) abstractC9537zV1).c;
                            iHashCode = str.hashCode();
                            if (iHashCode != -1183699191) {
                                if (iHashCode != 108103) {
                                    if (iHashCode != 451121863) {
                                        i5 = R.string.system_ring_failed_relay;
                                    } else {
                                        i5 = R.string.system_ring_failed_mic_permission;
                                    }
                                } else if (str.equals("mic")) {
                                    i5 = R.string.system_ring_failed_relay;
                                } else {
                                    i5 = R.string.system_ring_failed_mic;
                                }
                            } else if (str.equals("invite")) {
                                i5 = R.string.system_ring_failed_invite;
                            } else {
                                i5 = R.string.system_ring_failed_relay;
                            }
                            DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                            z4 = true;
                            c7639sQ.r(true);
                            c7639sQ.r(false);
                        } else {
                            c6536oI2 = c6536oI;
                            interfaceC5041ii2 = interfaceC5041ii;
                            c4643hD1 = c4643hD0;
                            c1206Lp2 = c1206Lp;
                            mp7 = mp6;
                            mp8 = mp5;
                            z4 = true;
                            c7639sQ.b0(1281398293);
                            c7639sQ.r(false);
                        }
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                        c1309Mp = C8289uq0.X;
                        if (z9) {
                            c7639sQ.b0(1281402171);
                            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                            c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                            i15 = c7639sQ.P;
                            ab1N6 = c7639sQ.n();
                            interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                            if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD1);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, c3118bX1B3);
                            Ve3.g(c7639sQ, mp7, ab1N6);
                            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i15))) {
                                AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                            }
                            Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                            boolean z10 = z4;
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                            a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                            c7639sQ.r(z10);
                            c7639sQ.r(false);
                            z6 = z10;
                        } else {
                            mp9 = mp7;
                            interfaceC5041ii3 = interfaceC5041ii2;
                            c4643hD4 = c4643hD1;
                            mp10 = mp8;
                            if (z3) {
                                c7639sQ.b0(1281413904);
                                z5 = true;
                                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                                c7639sQ.r(false);
                            } else {
                                z5 = true;
                                if (abstractC9537zV1 instanceof C8465vV1) {
                                    c7639sQ.b0(1281418451);
                                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                                    c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                    i14 = c7639sQ.P;
                                    ab1N5 = c7639sQ.n();
                                    interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
                                    if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD4);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    Ve3.g(c7639sQ, mp, c3118bX1B2);
                                    Ve3.g(c7639sQ, mp9, ab1N5);
                                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i14))) {
                                        AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                                    }
                                    Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                                    a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                                    a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                                    c7639sQ.r(true);
                                    c7639sQ.r(false);
                                } else if (abstractC9537zV1 instanceof C8733wV1) {
                                    c7639sQ.b0(1281430541);
                                    mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                                    i8 = c7639sQ.P;
                                    ab1N3 = c7639sQ.n();
                                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                                    i9 = i16;
                                    if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD4);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    Ve3.g(c7639sQ, mp, mmA3);
                                    Ve3.g(c7639sQ, mp9, ab1N3);
                                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                                        AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                                    }
                                    Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                                    c7639sQ.b0(307821921);
                                    if (((C8733wV1) abstractC9537zV1).d) {
                                        c2527Yh2 = c2527Yh1;
                                        i10 = i9;
                                        i11 = 32;
                                        z7 = false;
                                        z8 = true;
                                    } else {
                                        InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                        i12 = c7639sQ.P;
                                        ab1N4 = c7639sQ.n();
                                        interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
                                        if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                            AbstractC2904ai3.m();
                                            throw null;
                                        }
                                        c7639sQ.f0();
                                        if (c7639sQ.O) {
                                            c7639sQ.m(c4643hD4);
                                        } else {
                                            c7639sQ.o0();
                                        }
                                        Ve3.g(c7639sQ, mp, c3118bX1B);
                                        Ve3.g(c7639sQ, mp9, ab1N4);
                                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                                            AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                        }
                                        Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                                        if (z2) {
                                            c6986pz0W = AbstractC6726p03.X();
                                        } else {
                                            c6986pz0W = AbstractC6726p03.W();
                                        }
                                        if (z2) {
                                            i13 = R.string.system_ring_unmute;
                                        } else {
                                            i13 = R.string.system_ring_mute;
                                        }
                                        i10 = i9;
                                        z8 = true;
                                        c2527Yh2 = c2527Yh1;
                                        z7 = false;
                                        i11 = 32;
                                        c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                                        c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                                        c7639sQ.r(true);
                                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                                    }
                                    c7639sQ.r(z7);
                                    i7 = i11;
                                    c2527Yh1 = c2527Yh2;
                                    z6 = z8;
                                    a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                                    c7639sQ.r(z6);
                                    c7639sQ.r(z7);
                                } else {
                                    i7 = 32;
                                    z6 = true;
                                    c7639sQ.b0(1281456885);
                                    c7639sQ.r(false);
                                }
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                                c7639sQ.r(z6);
                            }
                            z6 = z5;
                        }
                        i7 = 32;
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                        c7639sQ.r(z6);
                    }
                    c6536oI2 = c6536oI;
                    interfaceC5041ii2 = interfaceC5041ii;
                    c4643hD1 = c4643hD0;
                    c1206Lp2 = c1206Lp;
                    mp7 = mp6;
                    mp8 = mp5;
                    z4 = true;
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                    c1309Mp = C8289uq0.X;
                    if (z9) {
                        c7639sQ.b0(1281402171);
                        InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh1, 1.0f);
                        c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                        i15 = c7639sQ.P;
                        ab1N6 = c7639sQ.n();
                        interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D4);
                        if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD1);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B3);
                        Ve3.g(c7639sQ, mp7, ab1N6);
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                        } else {
                            AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                        }
                        Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                        boolean z11 = z4;
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                        a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                        c7639sQ.r(z11);
                        c7639sQ.r(false);
                        z6 = z11;
                    } else {
                        mp9 = mp7;
                        interfaceC5041ii3 = interfaceC5041ii2;
                        c4643hD4 = c4643hD1;
                        mp10 = mp8;
                        if (z3) {
                            c7639sQ.b0(1281413904);
                            z5 = true;
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                            c7639sQ.r(false);
                        } else {
                            z5 = true;
                            if (abstractC9537zV1 instanceof C8465vV1) {
                                c7639sQ.b0(1281418451);
                                InterfaceC3170bi1 interfaceC3170bi1D5 = d.d(c2527Yh1, 1.0f);
                                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                i14 = c7639sQ.P;
                                ab1N5 = c7639sQ.n();
                                interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D5);
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, c3118bX1B2);
                                Ve3.g(c7639sQ, mp9, ab1N5);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                                } else {
                                    AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                                a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                                c7639sQ.r(true);
                                c7639sQ.r(false);
                            } else if (abstractC9537zV1 instanceof C8733wV1) {
                                c7639sQ.b0(1281430541);
                                mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                                i8 = c7639sQ.P;
                                ab1N3 = c7639sQ.n();
                                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                                i9 = i16;
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, mmA3);
                                Ve3.g(c7639sQ, mp9, ab1N3);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                                } else {
                                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                                c7639sQ.b0(307821921);
                                if (((C8733wV1) abstractC9537zV1).d) {
                                    InterfaceC3170bi1 interfaceC3170bi1D6 = d.d(c2527Yh1, 1.0f);
                                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                    i12 = c7639sQ.P;
                                    ab1N4 = c7639sQ.n();
                                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D6);
                                    if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD4);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    Ve3.g(c7639sQ, mp, c3118bX1B);
                                    Ve3.g(c7639sQ, mp9, ab1N4);
                                    if (c7639sQ.O) {
                                        AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                    } else {
                                        AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                    }
                                    Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                                    if (z2) {
                                        c6986pz0W = AbstractC6726p03.X();
                                    } else {
                                        c6986pz0W = AbstractC6726p03.W();
                                    }
                                    if (z2) {
                                        i13 = R.string.system_ring_unmute;
                                    } else {
                                        i13 = R.string.system_ring_mute;
                                    }
                                    i10 = i9;
                                    z8 = true;
                                    c2527Yh2 = c2527Yh1;
                                    z7 = false;
                                    i11 = 32;
                                    c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                                    c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                                    c7639sQ.r(true);
                                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                                } else {
                                    c2527Yh2 = c2527Yh1;
                                    i10 = i9;
                                    i11 = 32;
                                    z7 = false;
                                    z8 = true;
                                }
                                c7639sQ.r(z7);
                                i7 = i11;
                                c2527Yh1 = c2527Yh2;
                                z6 = z8;
                                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                                c7639sQ.r(z6);
                                c7639sQ.r(z7);
                            } else {
                                i7 = 32;
                                z6 = true;
                                c7639sQ.b0(1281456885);
                                c7639sQ.r(false);
                            }
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                            c7639sQ.r(z6);
                        }
                        z6 = z5;
                    }
                    i7 = 32;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                    c7639sQ.r(z6);
                }
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                C7393rV1 c7393rV3 = c7393rV1;
                mp6 = mp4;
                DA2.b(PU1.d(c2527Yh1, 48, c7639sQ, R.string.system_ring_caller, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 0, 0, 65530);
                f2 = 8;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                cv1 = CV1.R;
                cv2 = c7393rV3.a;
                if (cv2 == cv1) {
                    strJ = PU1.c(c7639sQ, 1281353022, R.string.system_ring_incoming, c7639sQ, false);
                } else {
                    c7639sQ.b0(1281355061);
                    c7639sQ.b0(-2080365975);
                    if (cv2 == CV1.Q) {
                        strI = AbstractC5952m63.i(R.string.system_ring_persona_maya, c7639sQ);
                    } else if (cv2 == CV1.R) {
                        strI = "";
                    } else {
                        strI = cv2.P;
                    }
                    c7639sQ.r(false);
                    strJ = AbstractC5952m63.j(R.string.system_ring_from, new Object[]{strI}, c7639sQ);
                    c7639sQ.r(false);
                }
                DA2.b(strJ, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                gv1 = c7393rV3.b;
                if (gv1 == null) {
                    i3 = -1;
                } else {
                    i3 = AbstractC6590oV1.a[gv1.ordinal()];
                }
                switch (i3) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                        numValueOf = null;
                        break;
                    case 0:
                    default:
                        throw new C6288nN();
                    case 1:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_news);
                        break;
                    case 2:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_question);
                        break;
                    case 3:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_reminder);
                        break;
                    case 4:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_job_done);
                        break;
                    case 5:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_call_back);
                        break;
                    case 6:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_customer);
                        break;
                }
                c7639sQ.b0(1281361798);
                if (numValueOf != null) {
                    DA2.b(PU1.d(c2527Yh1, 4, c7639sQ, numValueOf.intValue(), c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 40));
                b(cr1, c7639sQ, 0);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                z3 = abstractC9537zV1 instanceof C7929tV1;
                if (z3) {
                    c7639sQ.b0(1067847139);
                    DA2.b(AbstractC5952m63.i(R.string.system_ring_connecting, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                    c7639sQ.r(false);
                } else if (abstractC9537zV1 instanceof C8733wV1) {
                    c7639sQ.b0(1281377380);
                    d(((C8733wV1) abstractC9537zV1).c, c7639sQ, 0);
                    c7639sQ.r(false);
                } else {
                    if (abstractC9537zV1 instanceof C8197uV1) {
                        c7639sQ.b0(1068053103);
                        switch (((C8197uV1) abstractC9537zV1).c) {
                            case -1309332014:
                                if (r9.equals("peer_silent")) {
                                    i6 = R.string.system_ring_ended_lost;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case -103321582:
                                if (r9.equals("relay_lost")) {
                                    i6 = R.string.system_ring_ended_lost;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case 96784904:
                                if (r9.equals("error")) {
                                    i6 = R.string.system_ring_ended_error;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case 568196142:
                                if (r9.equals("declined")) {
                                    i6 = R.string.system_ring_ended_declined;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case 1315904220:
                                if (r9.equals("gsm_call")) {
                                    i6 = R.string.system_ring_ended_gsm;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            default:
                                i6 = R.string.system_ring_ended;
                                break;
                        }
                        DA2.b(AbstractC5952m63.i(i6, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else if (abstractC9537zV1 instanceof C8465vV1) {
                        c7639sQ.b0(1281384070);
                        mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                        i4 = c7639sQ.P;
                        ab1N2 = c7639sQ.n();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (interfaceC5041ii instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c4643hD2 = c4643hD0;
                            c7639sQ.m(c4643hD2);
                        } else {
                            c4643hD2 = c4643hD0;
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, mmA2);
                        Ve3.g(c7639sQ, mp6, ab1N2);
                        if (c7639sQ.O) {
                            c4643hD3 = c4643hD2;
                            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                            }
                            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                            mp7 = mp6;
                            interfaceC5041ii2 = interfaceC5041ii;
                            mp8 = mp5;
                            c6536oI2 = c6536oI;
                            c4643hD1 = c4643hD3;
                            c1206Lp2 = c1206Lp;
                            DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                            str = ((C8465vV1) abstractC9537zV1).c;
                            iHashCode = str.hashCode();
                            if (iHashCode != -1183699191) {
                                if (iHashCode != 108103) {
                                    if (iHashCode != 451121863) {
                                        i5 = R.string.system_ring_failed_relay;
                                    } else {
                                        i5 = R.string.system_ring_failed_mic_permission;
                                    }
                                } else if (str.equals("mic")) {
                                    i5 = R.string.system_ring_failed_relay;
                                } else {
                                    i5 = R.string.system_ring_failed_mic;
                                }
                            } else if (str.equals("invite")) {
                                i5 = R.string.system_ring_failed_invite;
                            } else {
                                i5 = R.string.system_ring_failed_relay;
                            }
                            DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                            z4 = true;
                            c7639sQ.r(true);
                            c7639sQ.r(false);
                        } else {
                            c4643hD3 = c4643hD2;
                        }
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                        mp7 = mp6;
                        interfaceC5041ii2 = interfaceC5041ii;
                        mp8 = mp5;
                        c6536oI2 = c6536oI;
                        c4643hD1 = c4643hD3;
                        c1206Lp2 = c1206Lp;
                        DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                        str = ((C8465vV1) abstractC9537zV1).c;
                        iHashCode = str.hashCode();
                        if (iHashCode != -1183699191) {
                            if (iHashCode != 108103) {
                                if (iHashCode != 451121863) {
                                    i5 = R.string.system_ring_failed_relay;
                                } else {
                                    i5 = R.string.system_ring_failed_mic_permission;
                                }
                            } else if (str.equals("mic")) {
                                i5 = R.string.system_ring_failed_relay;
                            } else {
                                i5 = R.string.system_ring_failed_mic;
                            }
                        } else if (str.equals("invite")) {
                            i5 = R.string.system_ring_failed_invite;
                        } else {
                            i5 = R.string.system_ring_failed_relay;
                        }
                        DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                        z4 = true;
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    } else {
                        c6536oI2 = c6536oI;
                        interfaceC5041ii2 = interfaceC5041ii;
                        c4643hD1 = c4643hD0;
                        c1206Lp2 = c1206Lp;
                        mp7 = mp6;
                        mp8 = mp5;
                        z4 = true;
                        c7639sQ.b0(1281398293);
                        c7639sQ.r(false);
                    }
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                    c1309Mp = C8289uq0.X;
                    if (z9) {
                        c7639sQ.b0(1281402171);
                        InterfaceC3170bi1 interfaceC3170bi1D7 = d.d(c2527Yh1, 1.0f);
                        c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                        i15 = c7639sQ.P;
                        ab1N6 = c7639sQ.n();
                        interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D7);
                        if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD1);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B3);
                        Ve3.g(c7639sQ, mp7, ab1N6);
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                        } else {
                            AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                        }
                        Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                        boolean z12 = z4;
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                        a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                        c7639sQ.r(z12);
                        c7639sQ.r(false);
                        z6 = z12;
                    } else {
                        mp9 = mp7;
                        interfaceC5041ii3 = interfaceC5041ii2;
                        c4643hD4 = c4643hD1;
                        mp10 = mp8;
                        if (z3) {
                            c7639sQ.b0(1281413904);
                            z5 = true;
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                            c7639sQ.r(false);
                        } else {
                            z5 = true;
                            if (abstractC9537zV1 instanceof C8465vV1) {
                                c7639sQ.b0(1281418451);
                                InterfaceC3170bi1 interfaceC3170bi1D8 = d.d(c2527Yh1, 1.0f);
                                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                i14 = c7639sQ.P;
                                ab1N5 = c7639sQ.n();
                                interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D8);
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, c3118bX1B2);
                                Ve3.g(c7639sQ, mp9, ab1N5);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                                } else {
                                    AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                                a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                                c7639sQ.r(true);
                                c7639sQ.r(false);
                            } else if (abstractC9537zV1 instanceof C8733wV1) {
                                c7639sQ.b0(1281430541);
                                mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                                i8 = c7639sQ.P;
                                ab1N3 = c7639sQ.n();
                                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                                i9 = i16;
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, mmA3);
                                Ve3.g(c7639sQ, mp9, ab1N3);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                                } else {
                                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                                c7639sQ.b0(307821921);
                                if (((C8733wV1) abstractC9537zV1).d) {
                                    InterfaceC3170bi1 interfaceC3170bi1D9 = d.d(c2527Yh1, 1.0f);
                                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                    i12 = c7639sQ.P;
                                    ab1N4 = c7639sQ.n();
                                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D9);
                                    if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD4);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    Ve3.g(c7639sQ, mp, c3118bX1B);
                                    Ve3.g(c7639sQ, mp9, ab1N4);
                                    if (c7639sQ.O) {
                                        AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                    } else {
                                        AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                    }
                                    Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                                    if (z2) {
                                        c6986pz0W = AbstractC6726p03.X();
                                    } else {
                                        c6986pz0W = AbstractC6726p03.W();
                                    }
                                    if (z2) {
                                        i13 = R.string.system_ring_unmute;
                                    } else {
                                        i13 = R.string.system_ring_mute;
                                    }
                                    i10 = i9;
                                    z8 = true;
                                    c2527Yh2 = c2527Yh1;
                                    z7 = false;
                                    i11 = 32;
                                    c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                                    c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                                    c7639sQ.r(true);
                                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                                } else {
                                    c2527Yh2 = c2527Yh1;
                                    i10 = i9;
                                    i11 = 32;
                                    z7 = false;
                                    z8 = true;
                                }
                                c7639sQ.r(z7);
                                i7 = i11;
                                c2527Yh1 = c2527Yh2;
                                z6 = z8;
                                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                                c7639sQ.r(z6);
                                c7639sQ.r(z7);
                            } else {
                                i7 = 32;
                                z6 = true;
                                c7639sQ.b0(1281456885);
                                c7639sQ.r(false);
                            }
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                            c7639sQ.r(z6);
                        }
                        z6 = z5;
                    }
                    i7 = 32;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                    c7639sQ.r(z6);
                }
                c6536oI2 = c6536oI;
                interfaceC5041ii2 = interfaceC5041ii;
                c4643hD1 = c4643hD0;
                c1206Lp2 = c1206Lp;
                mp7 = mp6;
                mp8 = mp5;
                z4 = true;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                c1309Mp = C8289uq0.X;
                if (z9) {
                    c7639sQ.b0(1281402171);
                    InterfaceC3170bi1 interfaceC3170bi1D10 = d.d(c2527Yh1, 1.0f);
                    c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                    i15 = c7639sQ.P;
                    ab1N6 = c7639sQ.n();
                    interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D10);
                    if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B3);
                    Ve3.g(c7639sQ, mp7, ab1N6);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                    } else {
                        AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                    }
                    Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                    boolean z13 = z4;
                    a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                    a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                    c7639sQ.r(z13);
                    c7639sQ.r(false);
                    z6 = z13;
                } else {
                    mp9 = mp7;
                    interfaceC5041ii3 = interfaceC5041ii2;
                    c4643hD4 = c4643hD1;
                    mp10 = mp8;
                    if (z3) {
                        c7639sQ.b0(1281413904);
                        z5 = true;
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                        c7639sQ.r(false);
                    } else {
                        z5 = true;
                        if (abstractC9537zV1 instanceof C8465vV1) {
                            c7639sQ.b0(1281418451);
                            InterfaceC3170bi1 interfaceC3170bi1D11 = d.d(c2527Yh1, 1.0f);
                            c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                            i14 = c7639sQ.P;
                            ab1N5 = c7639sQ.n();
                            interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D11);
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD4);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, c3118bX1B2);
                            Ve3.g(c7639sQ, mp9, ab1N5);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                            } else {
                                AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                            }
                            Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                            a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                            c7639sQ.r(true);
                            c7639sQ.r(false);
                        } else if (abstractC9537zV1 instanceof C8733wV1) {
                            c7639sQ.b0(1281430541);
                            mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                            i8 = c7639sQ.P;
                            ab1N3 = c7639sQ.n();
                            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                            i9 = i16;
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD4);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, mmA3);
                            Ve3.g(c7639sQ, mp9, ab1N3);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                            } else {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                            }
                            Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                            c7639sQ.b0(307821921);
                            if (((C8733wV1) abstractC9537zV1).d) {
                                InterfaceC3170bi1 interfaceC3170bi1D12 = d.d(c2527Yh1, 1.0f);
                                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                i12 = c7639sQ.P;
                                ab1N4 = c7639sQ.n();
                                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D12);
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, c3118bX1B);
                                Ve3.g(c7639sQ, mp9, ab1N4);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                } else {
                                    AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                                if (z2) {
                                    c6986pz0W = AbstractC6726p03.X();
                                } else {
                                    c6986pz0W = AbstractC6726p03.W();
                                }
                                if (z2) {
                                    i13 = R.string.system_ring_unmute;
                                } else {
                                    i13 = R.string.system_ring_mute;
                                }
                                i10 = i9;
                                z8 = true;
                                c2527Yh2 = c2527Yh1;
                                z7 = false;
                                i11 = 32;
                                c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                                c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                                c7639sQ.r(true);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                            } else {
                                c2527Yh2 = c2527Yh1;
                                i10 = i9;
                                i11 = 32;
                                z7 = false;
                                z8 = true;
                            }
                            c7639sQ.r(z7);
                            i7 = i11;
                            c2527Yh1 = c2527Yh2;
                            z6 = z8;
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                            c7639sQ.r(z6);
                            c7639sQ.r(z7);
                        } else {
                            i7 = 32;
                            z6 = true;
                            c7639sQ.b0(1281456885);
                            c7639sQ.r(false);
                        }
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                        c7639sQ.r(z6);
                    }
                    z6 = z5;
                }
                i7 = 32;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                c7639sQ.r(z6);
            } else {
                C5442kC1 c5442kC1D4 = AbstractC4743hb3.d(EnumC4104fC1.JARVIS);
                cr0 = new CR0(c5442kC1D4.a, c5442kC1D4.a(), c5442kC1D4.f);
            }
            cr1 = cr0;
            c7639sQ.r(false);
            c2527Yh1 = C2527Yh1.b;
            f = 24;
            InterfaceC3170bi1 interfaceC3170bi1M2 = androidx.compose.foundation.layout.a.m(Dg3.n(a.a(d.c, (AbstractC9449z92) cr1.b, null, 6)), f);
            c1206Lp = C8289uq0.b0;
            c6536oI = AbstractC8255ui.c;
            mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
            i2 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M2);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            interfaceC5041ii = c7639sQ.a;
            if (interfaceC5041ii instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                mp4 = mp2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                }
                mp5 = C4962iQ.d;
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                C7393rV1 c7393rV4 = c7393rV1;
                mp6 = mp4;
                DA2.b(PU1.d(c2527Yh1, 48, c7639sQ, R.string.system_ring_caller, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 0, 0, 65530);
                f2 = 8;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                cv1 = CV1.R;
                cv2 = c7393rV4.a;
                if (cv2 == cv1) {
                    strJ = PU1.c(c7639sQ, 1281353022, R.string.system_ring_incoming, c7639sQ, false);
                } else {
                    c7639sQ.b0(1281355061);
                    c7639sQ.b0(-2080365975);
                    if (cv2 == CV1.Q) {
                        strI = AbstractC5952m63.i(R.string.system_ring_persona_maya, c7639sQ);
                    } else if (cv2 == CV1.R) {
                        strI = "";
                    } else {
                        strI = cv2.P;
                    }
                    c7639sQ.r(false);
                    strJ = AbstractC5952m63.j(R.string.system_ring_from, new Object[]{strI}, c7639sQ);
                    c7639sQ.r(false);
                }
                DA2.b(strJ, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                gv1 = c7393rV4.b;
                if (gv1 == null) {
                    i3 = -1;
                } else {
                    i3 = AbstractC6590oV1.a[gv1.ordinal()];
                }
                switch (i3) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                        numValueOf = null;
                        break;
                    case 0:
                    default:
                        throw new C6288nN();
                    case 1:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_news);
                        break;
                    case 2:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_question);
                        break;
                    case 3:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_reminder);
                        break;
                    case 4:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_job_done);
                        break;
                    case 5:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_call_back);
                        break;
                    case 6:
                        numValueOf = Integer.valueOf(R.string.system_ring_kind_customer);
                        break;
                }
                c7639sQ.b0(1281361798);
                if (numValueOf != null) {
                    DA2.b(PU1.d(c2527Yh1, 4, c7639sQ, numValueOf.intValue(), c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 40));
                b(cr1, c7639sQ, 0);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                z3 = abstractC9537zV1 instanceof C7929tV1;
                if (z3) {
                    c7639sQ.b0(1067847139);
                    DA2.b(AbstractC5952m63.i(R.string.system_ring_connecting, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                    c7639sQ.r(false);
                } else if (abstractC9537zV1 instanceof C8733wV1) {
                    c7639sQ.b0(1281377380);
                    d(((C8733wV1) abstractC9537zV1).c, c7639sQ, 0);
                    c7639sQ.r(false);
                } else {
                    if (abstractC9537zV1 instanceof C8197uV1) {
                        c7639sQ.b0(1068053103);
                        switch (((C8197uV1) abstractC9537zV1).c) {
                            case -1309332014:
                                if (r9.equals("peer_silent")) {
                                    i6 = R.string.system_ring_ended_lost;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case -103321582:
                                if (r9.equals("relay_lost")) {
                                    i6 = R.string.system_ring_ended_lost;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case 96784904:
                                if (r9.equals("error")) {
                                    i6 = R.string.system_ring_ended_error;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case 568196142:
                                if (r9.equals("declined")) {
                                    i6 = R.string.system_ring_ended_declined;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            case 1315904220:
                                if (r9.equals("gsm_call")) {
                                    i6 = R.string.system_ring_ended_gsm;
                                } else {
                                    i6 = R.string.system_ring_ended;
                                }
                                break;
                            default:
                                i6 = R.string.system_ring_ended;
                                break;
                        }
                        DA2.b(AbstractC5952m63.i(i6, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else if (abstractC9537zV1 instanceof C8465vV1) {
                        c7639sQ.b0(1281384070);
                        mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                        i4 = c7639sQ.P;
                        ab1N2 = c7639sQ.n();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (interfaceC5041ii instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c4643hD2 = c4643hD0;
                            c7639sQ.m(c4643hD2);
                        } else {
                            c4643hD2 = c4643hD0;
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, mmA2);
                        Ve3.g(c7639sQ, mp6, ab1N2);
                        if (c7639sQ.O) {
                            c4643hD3 = c4643hD2;
                            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                            }
                            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                            mp7 = mp6;
                            interfaceC5041ii2 = interfaceC5041ii;
                            mp8 = mp5;
                            c6536oI2 = c6536oI;
                            c4643hD1 = c4643hD3;
                            c1206Lp2 = c1206Lp;
                            DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                            str = ((C8465vV1) abstractC9537zV1).c;
                            iHashCode = str.hashCode();
                            if (iHashCode != -1183699191) {
                                if (iHashCode != 108103) {
                                    if (iHashCode != 451121863) {
                                        i5 = R.string.system_ring_failed_relay;
                                    } else {
                                        i5 = R.string.system_ring_failed_mic_permission;
                                    }
                                } else if (str.equals("mic")) {
                                    i5 = R.string.system_ring_failed_relay;
                                } else {
                                    i5 = R.string.system_ring_failed_mic;
                                }
                            } else if (str.equals("invite")) {
                                i5 = R.string.system_ring_failed_invite;
                            } else {
                                i5 = R.string.system_ring_failed_relay;
                            }
                            DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                            z4 = true;
                            c7639sQ.r(true);
                            c7639sQ.r(false);
                        } else {
                            c4643hD3 = c4643hD2;
                        }
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                        mp7 = mp6;
                        interfaceC5041ii2 = interfaceC5041ii;
                        mp8 = mp5;
                        c6536oI2 = c6536oI;
                        c4643hD1 = c4643hD3;
                        c1206Lp2 = c1206Lp;
                        DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                        str = ((C8465vV1) abstractC9537zV1).c;
                        iHashCode = str.hashCode();
                        if (iHashCode != -1183699191) {
                            if (iHashCode != 108103) {
                                if (iHashCode != 451121863) {
                                    i5 = R.string.system_ring_failed_relay;
                                } else {
                                    i5 = R.string.system_ring_failed_mic_permission;
                                }
                            } else if (str.equals("mic")) {
                                i5 = R.string.system_ring_failed_relay;
                            } else {
                                i5 = R.string.system_ring_failed_mic;
                            }
                        } else if (str.equals("invite")) {
                            i5 = R.string.system_ring_failed_invite;
                        } else {
                            i5 = R.string.system_ring_failed_relay;
                        }
                        DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                        z4 = true;
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    } else {
                        c6536oI2 = c6536oI;
                        interfaceC5041ii2 = interfaceC5041ii;
                        c4643hD1 = c4643hD0;
                        c1206Lp2 = c1206Lp;
                        mp7 = mp6;
                        mp8 = mp5;
                        z4 = true;
                        c7639sQ.b0(1281398293);
                        c7639sQ.r(false);
                    }
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                    c1309Mp = C8289uq0.X;
                    if (z9) {
                        c7639sQ.b0(1281402171);
                        InterfaceC3170bi1 interfaceC3170bi1D13 = d.d(c2527Yh1, 1.0f);
                        c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                        i15 = c7639sQ.P;
                        ab1N6 = c7639sQ.n();
                        interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D13);
                        if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD1);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B3);
                        Ve3.g(c7639sQ, mp7, ab1N6);
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                        } else {
                            AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                        }
                        Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                        boolean z14 = z4;
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                        a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                        c7639sQ.r(z14);
                        c7639sQ.r(false);
                        z6 = z14;
                    } else {
                        mp9 = mp7;
                        interfaceC5041ii3 = interfaceC5041ii2;
                        c4643hD4 = c4643hD1;
                        mp10 = mp8;
                        if (z3) {
                            c7639sQ.b0(1281413904);
                            z5 = true;
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                            c7639sQ.r(false);
                        } else {
                            z5 = true;
                            if (abstractC9537zV1 instanceof C8465vV1) {
                                c7639sQ.b0(1281418451);
                                InterfaceC3170bi1 interfaceC3170bi1D14 = d.d(c2527Yh1, 1.0f);
                                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                i14 = c7639sQ.P;
                                ab1N5 = c7639sQ.n();
                                interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D14);
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, c3118bX1B2);
                                Ve3.g(c7639sQ, mp9, ab1N5);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                                } else {
                                    AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                                a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                                c7639sQ.r(true);
                                c7639sQ.r(false);
                            } else if (abstractC9537zV1 instanceof C8733wV1) {
                                c7639sQ.b0(1281430541);
                                mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                                i8 = c7639sQ.P;
                                ab1N3 = c7639sQ.n();
                                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                                i9 = i16;
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, mmA3);
                                Ve3.g(c7639sQ, mp9, ab1N3);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                                } else {
                                    AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                                c7639sQ.b0(307821921);
                                if (((C8733wV1) abstractC9537zV1).d) {
                                    InterfaceC3170bi1 interfaceC3170bi1D15 = d.d(c2527Yh1, 1.0f);
                                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                    i12 = c7639sQ.P;
                                    ab1N4 = c7639sQ.n();
                                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D15);
                                    if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD4);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    Ve3.g(c7639sQ, mp, c3118bX1B);
                                    Ve3.g(c7639sQ, mp9, ab1N4);
                                    if (c7639sQ.O) {
                                        AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                    } else {
                                        AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                    }
                                    Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                                    if (z2) {
                                        c6986pz0W = AbstractC6726p03.X();
                                    } else {
                                        c6986pz0W = AbstractC6726p03.W();
                                    }
                                    if (z2) {
                                        i13 = R.string.system_ring_unmute;
                                    } else {
                                        i13 = R.string.system_ring_mute;
                                    }
                                    i10 = i9;
                                    z8 = true;
                                    c2527Yh2 = c2527Yh1;
                                    z7 = false;
                                    i11 = 32;
                                    c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                                    c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                                    c7639sQ.r(true);
                                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                                } else {
                                    c2527Yh2 = c2527Yh1;
                                    i10 = i9;
                                    i11 = 32;
                                    z7 = false;
                                    z8 = true;
                                }
                                c7639sQ.r(z7);
                                i7 = i11;
                                c2527Yh1 = c2527Yh2;
                                z6 = z8;
                                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                                c7639sQ.r(z6);
                                c7639sQ.r(z7);
                            } else {
                                i7 = 32;
                                z6 = true;
                                c7639sQ.b0(1281456885);
                                c7639sQ.r(false);
                            }
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                            c7639sQ.r(z6);
                        }
                        z6 = z5;
                    }
                    i7 = 32;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                    c7639sQ.r(z6);
                }
                c6536oI2 = c6536oI;
                interfaceC5041ii2 = interfaceC5041ii;
                c4643hD1 = c4643hD0;
                c1206Lp2 = c1206Lp;
                mp7 = mp6;
                mp8 = mp5;
                z4 = true;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                c1309Mp = C8289uq0.X;
                if (z9) {
                    c7639sQ.b0(1281402171);
                    InterfaceC3170bi1 interfaceC3170bi1D16 = d.d(c2527Yh1, 1.0f);
                    c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                    i15 = c7639sQ.P;
                    ab1N6 = c7639sQ.n();
                    interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D16);
                    if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B3);
                    Ve3.g(c7639sQ, mp7, ab1N6);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                    } else {
                        AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                    }
                    Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                    boolean z15 = z4;
                    a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                    a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                    c7639sQ.r(z15);
                    c7639sQ.r(false);
                    z6 = z15;
                } else {
                    mp9 = mp7;
                    interfaceC5041ii3 = interfaceC5041ii2;
                    c4643hD4 = c4643hD1;
                    mp10 = mp8;
                    if (z3) {
                        c7639sQ.b0(1281413904);
                        z5 = true;
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                        c7639sQ.r(false);
                    } else {
                        z5 = true;
                        if (abstractC9537zV1 instanceof C8465vV1) {
                            c7639sQ.b0(1281418451);
                            InterfaceC3170bi1 interfaceC3170bi1D17 = d.d(c2527Yh1, 1.0f);
                            c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                            i14 = c7639sQ.P;
                            ab1N5 = c7639sQ.n();
                            interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D17);
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD4);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, c3118bX1B2);
                            Ve3.g(c7639sQ, mp9, ab1N5);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                            } else {
                                AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                            }
                            Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                            a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                            c7639sQ.r(true);
                            c7639sQ.r(false);
                        } else if (abstractC9537zV1 instanceof C8733wV1) {
                            c7639sQ.b0(1281430541);
                            mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                            i8 = c7639sQ.P;
                            ab1N3 = c7639sQ.n();
                            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                            i9 = i16;
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD4);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, mmA3);
                            Ve3.g(c7639sQ, mp9, ab1N3);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                            } else {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                            }
                            Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                            c7639sQ.b0(307821921);
                            if (((C8733wV1) abstractC9537zV1).d) {
                                InterfaceC3170bi1 interfaceC3170bi1D18 = d.d(c2527Yh1, 1.0f);
                                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                i12 = c7639sQ.P;
                                ab1N4 = c7639sQ.n();
                                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D18);
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, c3118bX1B);
                                Ve3.g(c7639sQ, mp9, ab1N4);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                } else {
                                    AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                                if (z2) {
                                    c6986pz0W = AbstractC6726p03.X();
                                } else {
                                    c6986pz0W = AbstractC6726p03.W();
                                }
                                if (z2) {
                                    i13 = R.string.system_ring_unmute;
                                } else {
                                    i13 = R.string.system_ring_mute;
                                }
                                i10 = i9;
                                z8 = true;
                                c2527Yh2 = c2527Yh1;
                                z7 = false;
                                i11 = 32;
                                c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                                c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                                c7639sQ.r(true);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                            } else {
                                c2527Yh2 = c2527Yh1;
                                i10 = i9;
                                i11 = 32;
                                z7 = false;
                                z8 = true;
                            }
                            c7639sQ.r(z7);
                            i7 = i11;
                            c2527Yh1 = c2527Yh2;
                            z6 = z8;
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                            c7639sQ.r(z6);
                            c7639sQ.r(z7);
                        } else {
                            i7 = 32;
                            z6 = true;
                            c7639sQ.b0(1281456885);
                            c7639sQ.r(false);
                        }
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                        c7639sQ.r(z6);
                    }
                    z6 = z5;
                }
                i7 = 32;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                c7639sQ.r(z6);
            } else {
                mp4 = mp2;
            }
            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            C7393rV1 c7393rV5 = c7393rV1;
            mp6 = mp4;
            DA2.b(PU1.d(c2527Yh1, 48, c7639sQ, R.string.system_ring_caller, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 0, 0, 65530);
            f2 = 8;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            cv1 = CV1.R;
            cv2 = c7393rV5.a;
            if (cv2 == cv1) {
                strJ = PU1.c(c7639sQ, 1281353022, R.string.system_ring_incoming, c7639sQ, false);
            } else {
                c7639sQ.b0(1281355061);
                c7639sQ.b0(-2080365975);
                if (cv2 == CV1.Q) {
                    strI = AbstractC5952m63.i(R.string.system_ring_persona_maya, c7639sQ);
                } else if (cv2 == CV1.R) {
                    strI = "";
                } else {
                    strI = cv2.P;
                }
                c7639sQ.r(false);
                strJ = AbstractC5952m63.j(R.string.system_ring_from, new Object[]{strI}, c7639sQ);
                c7639sQ.r(false);
            }
            DA2.b(strJ, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
            gv1 = c7393rV5.b;
            if (gv1 == null) {
                i3 = -1;
            } else {
                i3 = AbstractC6590oV1.a[gv1.ordinal()];
            }
            switch (i3) {
                case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                    numValueOf = null;
                    break;
                case 0:
                default:
                    throw new C6288nN();
                case 1:
                    numValueOf = Integer.valueOf(R.string.system_ring_kind_news);
                    break;
                case 2:
                    numValueOf = Integer.valueOf(R.string.system_ring_kind_question);
                    break;
                case 3:
                    numValueOf = Integer.valueOf(R.string.system_ring_kind_reminder);
                    break;
                case 4:
                    numValueOf = Integer.valueOf(R.string.system_ring_kind_job_done);
                    break;
                case 5:
                    numValueOf = Integer.valueOf(R.string.system_ring_kind_call_back);
                    break;
                case 6:
                    numValueOf = Integer.valueOf(R.string.system_ring_kind_customer);
                    break;
            }
            c7639sQ.b0(1281361798);
            if (numValueOf != null) {
                DA2.b(PU1.d(c2527Yh1, 4, c7639sQ, numValueOf.intValue(), c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
            }
            c7639sQ.r(false);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 40));
            b(cr1, c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            z3 = abstractC9537zV1 instanceof C7929tV1;
            if (z3) {
                c7639sQ.b0(1067847139);
                DA2.b(AbstractC5952m63.i(R.string.system_ring_connecting, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            } else if (abstractC9537zV1 instanceof C8733wV1) {
                c7639sQ.b0(1281377380);
                d(((C8733wV1) abstractC9537zV1).c, c7639sQ, 0);
                c7639sQ.r(false);
            } else {
                if (abstractC9537zV1 instanceof C8197uV1) {
                    c7639sQ.b0(1068053103);
                    switch (((C8197uV1) abstractC9537zV1).c) {
                        case -1309332014:
                            if (r9.equals("peer_silent")) {
                                i6 = R.string.system_ring_ended_lost;
                            } else {
                                i6 = R.string.system_ring_ended;
                            }
                            break;
                        case -103321582:
                            if (r9.equals("relay_lost")) {
                                i6 = R.string.system_ring_ended_lost;
                            } else {
                                i6 = R.string.system_ring_ended;
                            }
                            break;
                        case 96784904:
                            if (r9.equals("error")) {
                                i6 = R.string.system_ring_ended_error;
                            } else {
                                i6 = R.string.system_ring_ended;
                            }
                            break;
                        case 568196142:
                            if (r9.equals("declined")) {
                                i6 = R.string.system_ring_ended_declined;
                            } else {
                                i6 = R.string.system_ring_ended;
                            }
                            break;
                        case 1315904220:
                            if (r9.equals("gsm_call")) {
                                i6 = R.string.system_ring_ended_gsm;
                            } else {
                                i6 = R.string.system_ring_ended;
                            }
                            break;
                        default:
                            i6 = R.string.system_ring_ended;
                            break;
                    }
                    DA2.b(AbstractC5952m63.i(i6, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                    c7639sQ.r(false);
                } else if (abstractC9537zV1 instanceof C8465vV1) {
                    c7639sQ.b0(1281384070);
                    mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 48);
                    i4 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    if (interfaceC5041ii instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c4643hD2 = c4643hD0;
                        c7639sQ.m(c4643hD2);
                    } else {
                        c4643hD2 = c4643hD0;
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA2);
                    Ve3.g(c7639sQ, mp6, ab1N2);
                    if (c7639sQ.O) {
                        c4643hD3 = c4643hD2;
                        if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        }
                        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                        mp7 = mp6;
                        interfaceC5041ii2 = interfaceC5041ii;
                        mp8 = mp5;
                        c6536oI2 = c6536oI;
                        c4643hD1 = c4643hD3;
                        c1206Lp2 = c1206Lp;
                        DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                        str = ((C8465vV1) abstractC9537zV1).c;
                        iHashCode = str.hashCode();
                        if (iHashCode != -1183699191) {
                            if (iHashCode != 108103) {
                                if (iHashCode != 451121863) {
                                    i5 = R.string.system_ring_failed_relay;
                                } else {
                                    i5 = R.string.system_ring_failed_mic_permission;
                                }
                            } else if (str.equals("mic")) {
                                i5 = R.string.system_ring_failed_relay;
                            } else {
                                i5 = R.string.system_ring_failed_mic;
                            }
                        } else if (str.equals("invite")) {
                            i5 = R.string.system_ring_failed_invite;
                        } else {
                            i5 = R.string.system_ring_failed_relay;
                        }
                        DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                        z4 = true;
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    } else {
                        c4643hD3 = c4643hD2;
                    }
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                    mp7 = mp6;
                    interfaceC5041ii2 = interfaceC5041ii;
                    mp8 = mp5;
                    c6536oI2 = c6536oI;
                    c4643hD1 = c4643hD3;
                    c1206Lp2 = c1206Lp;
                    DA2.b(AbstractC5952m63.i(R.string.system_ring_failed_title, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                    str = ((C8465vV1) abstractC9537zV1).c;
                    iHashCode = str.hashCode();
                    if (iHashCode != -1183699191) {
                        if (iHashCode != 108103) {
                            if (iHashCode != 451121863) {
                                i5 = R.string.system_ring_failed_relay;
                            } else {
                                i5 = R.string.system_ring_failed_mic_permission;
                            }
                        } else if (str.equals("mic")) {
                            i5 = R.string.system_ring_failed_relay;
                        } else {
                            i5 = R.string.system_ring_failed_mic;
                        }
                    } else if (str.equals("invite")) {
                        i5 = R.string.system_ring_failed_invite;
                    } else {
                        i5 = R.string.system_ring_failed_relay;
                    }
                    DA2.b(AbstractC5952m63.i(i5, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65018);
                    z4 = true;
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                } else {
                    c6536oI2 = c6536oI;
                    interfaceC5041ii2 = interfaceC5041ii;
                    c4643hD1 = c4643hD0;
                    c1206Lp2 = c1206Lp;
                    mp7 = mp6;
                    mp8 = mp5;
                    z4 = true;
                    c7639sQ.b0(1281398293);
                    c7639sQ.r(false);
                }
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
                c1309Mp = C8289uq0.X;
                if (z9) {
                    c7639sQ.b0(1281402171);
                    InterfaceC3170bi1 interfaceC3170bi1D19 = d.d(c2527Yh1, 1.0f);
                    c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                    i15 = c7639sQ.P;
                    ab1N6 = c7639sQ.n();
                    interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D19);
                    if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B3);
                    Ve3.g(c7639sQ, mp7, ab1N6);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                    } else {
                        AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                    }
                    Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                    boolean z16 = z4;
                    a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                    a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                    c7639sQ.r(z16);
                    c7639sQ.r(false);
                    z6 = z16;
                } else {
                    mp9 = mp7;
                    interfaceC5041ii3 = interfaceC5041ii2;
                    c4643hD4 = c4643hD1;
                    mp10 = mp8;
                    if (z3) {
                        c7639sQ.b0(1281413904);
                        z5 = true;
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                        c7639sQ.r(false);
                    } else {
                        z5 = true;
                        if (abstractC9537zV1 instanceof C8465vV1) {
                            c7639sQ.b0(1281418451);
                            InterfaceC3170bi1 interfaceC3170bi1D110 = d.d(c2527Yh1, 1.0f);
                            c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                            i14 = c7639sQ.P;
                            ab1N5 = c7639sQ.n();
                            interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D110);
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD4);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, c3118bX1B2);
                            Ve3.g(c7639sQ, mp9, ab1N5);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                            } else {
                                AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                            }
                            Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                            a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                            c7639sQ.r(true);
                            c7639sQ.r(false);
                        } else if (abstractC9537zV1 instanceof C8733wV1) {
                            c7639sQ.b0(1281430541);
                            mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                            i8 = c7639sQ.P;
                            ab1N3 = c7639sQ.n();
                            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                            i9 = i16;
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD4);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, mmA3);
                            Ve3.g(c7639sQ, mp9, ab1N3);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                            } else {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                            }
                            Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                            c7639sQ.b0(307821921);
                            if (((C8733wV1) abstractC9537zV1).d) {
                                InterfaceC3170bi1 interfaceC3170bi1D111 = d.d(c2527Yh1, 1.0f);
                                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                                i12 = c7639sQ.P;
                                ab1N4 = c7639sQ.n();
                                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D111);
                                if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD4);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp, c3118bX1B);
                                Ve3.g(c7639sQ, mp9, ab1N4);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                } else {
                                    AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                                }
                                Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                                if (z2) {
                                    c6986pz0W = AbstractC6726p03.X();
                                } else {
                                    c6986pz0W = AbstractC6726p03.W();
                                }
                                if (z2) {
                                    i13 = R.string.system_ring_unmute;
                                } else {
                                    i13 = R.string.system_ring_mute;
                                }
                                i10 = i9;
                                z8 = true;
                                c2527Yh2 = c2527Yh1;
                                z7 = false;
                                i11 = 32;
                                c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                                c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                                c7639sQ.r(true);
                                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                            } else {
                                c2527Yh2 = c2527Yh1;
                                i10 = i9;
                                i11 = 32;
                                z7 = false;
                                z8 = true;
                            }
                            c7639sQ.r(z7);
                            i7 = i11;
                            c2527Yh1 = c2527Yh2;
                            z6 = z8;
                            a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                            c7639sQ.r(z6);
                            c7639sQ.r(z7);
                        } else {
                            i7 = 32;
                            z6 = true;
                            c7639sQ.b0(1281456885);
                            c7639sQ.r(false);
                        }
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                        c7639sQ.r(z6);
                    }
                    z6 = z5;
                }
                i7 = 32;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                c7639sQ.r(z6);
            }
            c6536oI2 = c6536oI;
            interfaceC5041ii2 = interfaceC5041ii;
            c4643hD1 = c4643hD0;
            c1206Lp2 = c1206Lp;
            mp7 = mp6;
            mp8 = mp5;
            z4 = true;
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z4));
            c1309Mp = C8289uq0.X;
            if (z9) {
                c7639sQ.b0(1281402171);
                InterfaceC3170bi1 interfaceC3170bi1D112 = d.d(c2527Yh1, 1.0f);
                c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                i15 = c7639sQ.P;
                ab1N6 = c7639sQ.n();
                interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D112);
                if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, c3118bX1B3);
                Ve3.g(c7639sQ, mp7, ab1N6);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                } else {
                    AbstractC6494o8.n(i15, c7639sQ, i15, mp3);
                }
                Ve3.g(c7639sQ, mp8, interfaceC3170bi1C6);
                boolean z17 = z4;
                a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_decline, c7639sQ), AbstractC5386k03.f().o, c5250jV1, c7639sQ, (i16 >> 3) & 7168);
                a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_accept, c7639sQ), AbstractC5386k03.f().n, c4984iV1, c7639sQ, i16 & 7168);
                c7639sQ.r(z17);
                c7639sQ.r(false);
                z6 = z17;
            } else {
                mp9 = mp7;
                interfaceC5041ii3 = interfaceC5041ii2;
                c4643hD4 = c4643hD1;
                mp10 = mp8;
                if (z3) {
                    c7639sQ.b0(1281413904);
                    z5 = true;
                    a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                    c7639sQ.r(false);
                } else {
                    z5 = true;
                    if (abstractC9537zV1 instanceof C8465vV1) {
                        c7639sQ.b0(1281418451);
                        InterfaceC3170bi1 interfaceC3170bi1D113 = d.d(c2527Yh1, 1.0f);
                        c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                        i14 = c7639sQ.P;
                        ab1N5 = c7639sQ.n();
                        interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D113);
                        if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD4);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B2);
                        Ve3.g(c7639sQ, mp9, ab1N5);
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                        } else {
                            AbstractC6494o8.n(i14, c7639sQ, i14, mp3);
                        }
                        Ve3.g(c7639sQ, mp10, interfaceC3170bi1C5);
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_close, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i16 >> 6) & 7168);
                        a(AbstractC6726p03.j(), AbstractC5952m63.i(R.string.system_ring_retry, c7639sQ), AbstractC5386k03.f().n, c4984iV2, c7639sQ, (i16 >> 15) & 7168);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    } else if (abstractC9537zV1 instanceof C8733wV1) {
                        c7639sQ.b0(1281430541);
                        mmA3 = KM.a(c6536oI2, c1206Lp2, c7639sQ, 48);
                        i8 = c7639sQ.P;
                        ab1N3 = c7639sQ.n();
                        interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        i9 = i16;
                        if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD4);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, mmA3);
                        Ve3.g(c7639sQ, mp9, ab1N3);
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                        } else {
                            AbstractC6494o8.n(i8, c7639sQ, i8, mp3);
                        }
                        Ve3.g(c7639sQ, mp10, interfaceC3170bi1C3);
                        c7639sQ.b0(307821921);
                        if (((C8733wV1) abstractC9537zV1).d) {
                            InterfaceC3170bi1 interfaceC3170bi1D114 = d.d(c2527Yh1, 1.0f);
                            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.f, c1309Mp, c7639sQ, 6);
                            i12 = c7639sQ.P;
                            ab1N4 = c7639sQ.n();
                            interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D114);
                            if (interfaceC5041ii3 instanceof InterfaceC5041ii) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD4);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, mp, c3118bX1B);
                            Ve3.g(c7639sQ, mp9, ab1N4);
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                            } else {
                                AbstractC6494o8.n(i12, c7639sQ, i12, mp3);
                            }
                            Ve3.g(c7639sQ, mp10, interfaceC3170bi1C4);
                            if (z2) {
                                c6986pz0W = AbstractC6726p03.X();
                            } else {
                                c6986pz0W = AbstractC6726p03.W();
                            }
                            if (z2) {
                                i13 = R.string.system_ring_unmute;
                            } else {
                                i13 = R.string.system_ring_mute;
                            }
                            i10 = i9;
                            z8 = true;
                            c2527Yh2 = c2527Yh1;
                            z7 = false;
                            i11 = 32;
                            c(c6986pz0W, AbstractC5952m63.i(i13, c7639sQ), z2, c5250jV3, c7639sQ, ((i9 >> 12) & 7168) | (i9 & 896));
                            c(AbstractC6726p03.q0(), AbstractC5952m63.i(R.string.system_ring_speaker, c7639sQ), z, interfaceC0035Ai0, c7639sQ, ((i10 << 3) & 896) | ((i10 >> 9) & 7168));
                            c7639sQ.r(true);
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 32));
                        } else {
                            c2527Yh2 = c2527Yh1;
                            i10 = i9;
                            i11 = 32;
                            z7 = false;
                            z8 = true;
                        }
                        c7639sQ.r(z7);
                        i7 = i11;
                        c2527Yh1 = c2527Yh2;
                        z6 = z8;
                        a(AbstractC6726p03.k(), AbstractC5952m63.i(R.string.system_ring_end, c7639sQ), AbstractC5386k03.f().o, c5250jV2, c7639sQ, (i10 >> 6) & 7168);
                        c7639sQ.r(z6);
                        c7639sQ.r(z7);
                    } else {
                        i7 = 32;
                        z6 = true;
                        c7639sQ.b0(1281456885);
                        c7639sQ.r(false);
                    }
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
                    c7639sQ.r(z6);
                }
                z6 = z5;
            }
            i7 = 32;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, i7));
            c7639sQ.r(z6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6054mV1(abstractC9537zV1, z, z2, c4984iV1, c5250jV1, c5250jV2, interfaceC0035Ai0, c5250jV3, c4984iV2, i);
        }
    }

    public static final C6986pz0 f() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.CenterFocusStrong", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(12.0f, 8.0f);
        c0724Gy1C.d(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        c0724Gy1C.k(1.79f, 4.0f, 4.0f, 4.0f);
        c0724Gy1C.k(4.0f, -1.79f, 4.0f, -4.0f);
        c0724Gy1C.k(-1.79f, -4.0f, -4.0f, -4.0f);
        c0724Gy1C.b();
        c0724Gy1C.i(4.0f, 15.0f);
        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c0724Gy1C.m(3.0f);
        c0724Gy1C.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0724Gy1C.f(3.0f);
        c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1C.k(-0.45f, -1.0f, -1.0f, -1.0f);
        c0724Gy1C.g(6.0f, 19.0f);
        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c0724Gy1C.m(-2.0f);
        c0724Gy1C.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c0724Gy1C.b();
        c0724Gy1C.i(5.0f, 6.0f);
        c0724Gy1C.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        c0724Gy1C.f(2.0f);
        c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1C.k(-0.45f, -1.0f, -1.0f, -1.0f);
        c0724Gy1C.g(5.0f, 3.0f);
        c0724Gy1C.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0724Gy1C.m(3.0f);
        c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1C.k(1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1C.g(5.0f, 6.0f);
        c0724Gy1C.b();
        c0724Gy1C.i(19.0f, 3.0f);
        c0724Gy1C.f(-3.0f);
        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c0724Gy1C.k(0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1C.f(2.0f);
        c0724Gy1C.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        c0724Gy1C.m(2.0f);
        c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1C.k(1.0f, -0.45f, 1.0f, -1.0f);
        c0724Gy1C.g(21.0f, 5.0f);
        c0724Gy1C.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c0724Gy1C.b();
        c0724Gy1C.i(19.0f, 18.0f);
        c0724Gy1C.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        c0724Gy1C.f(-2.0f);
        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c0724Gy1C.k(0.45f, 1.0f, 1.0f, 1.0f);
        c0724Gy1C.f(3.0f);
        c0724Gy1C.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0724Gy1C.m(-3.0f);
        c0724Gy1C.d(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c0724Gy1C.k(-1.0f, 0.45f, -1.0f, 1.0f);
        c0724Gy1C.m(2.0f);
        c0724Gy1C.b();
        C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }
}

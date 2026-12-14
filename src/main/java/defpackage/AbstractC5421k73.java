package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: k73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5421k73 {
    public static final C2293Wb a = new C2293Wb(1008);
    public static C6986pz0 b;

    public static final void a(String str, EnumC5004ia1 enumC5004ia1, float f, long j, long j2, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, C3752du0 c3752du0, boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        long jB;
        c7639sQ.d0(113450135);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(enumC5004ia1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.d(f) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.f(j) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= c7639sQ.f(j2) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i3 |= c7639sQ.g(enumC0400Dv1) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i3 |= c7639sQ.g(enumC1543Ov1) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i3 |= c7639sQ.g(c3752du0) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i3 |= c7639sQ.h(z) ? 67108864 : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i3 |= c7639sQ.g(interfaceC3170bi1) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 14) == 0) {
            i4 = i2 | (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i5 & 1533916891) == 306783378 && (i4 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int iOrdinal = enumC5004ia1.ordinal();
            if (iOrdinal == 0) {
                jB = C8427vM.b(0.55f, j);
            } else if (iOrdinal != 4) {
                jB = j;
            } else {
                C4506gi.a.a();
                jB = C4506gi.c().o;
            }
            InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC1460Oa2.a(jB, Ea3.h(600, 0, null, 6), "ring", c7639sQ, 432, 8);
            boolean z2 = enumC0400Dv1.S >= 0;
            c7639sQ.b0(-1444805754);
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-1282064924);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = new C1647Pv1();
                c7639sQ.l0(objQ);
            }
            C1647Pv1 c1647Pv1 = (C1647Pv1) objQ;
            c7639sQ.r(false);
            C6825pN0 c6825pN0F = ((InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a)).f();
            A03.b(Boolean.valueOf(z2), c6825pN0F, new C7154qc(z2, c1647Pv1, context, c6825pN0F), c7639sQ);
            c7639sQ.r(false);
            int i6 = i5 << 3;
            Z93.b(enumC0400Dv1, str, enumC5004ia1, f, ((C8427vM) interfaceC2232Vl2A.getValue()).a, j2, z, enumC1543Ov1, true, c1647Pv1, c3752du0, interfaceC3170bi1, interfaceC0035Ai0, c7639sQ, ((i5 >> 15) & 14) | 1174405120 | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (i6 & 458752) | ((i5 >> 6) & 3670016) | (i6 & 29360128), ((i5 >> 21) & 14) | ((i5 >> 24) & 112) | ((i4 << 6) & 896), 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0884Im1(str, enumC5004ia1, f, j, j2, enumC0400Dv1, enumC1543Ov1, c3752du0, z, interfaceC3170bi1, interfaceC0035Ai0, i, i2);
        }
    }

    public static final QU b(Executor executor) {
        QU qu;
        ExecutorC5115j00 executorC5115j00 = executor instanceof ExecutorC5115j00 ? (ExecutorC5115j00) executor : null;
        return (executorC5115j00 == null || (qu = executorC5115j00.O) == null) ? new C4889i80(executor) : qu;
    }
}

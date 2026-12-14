package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class N32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public final /* synthetic */ C3532d42 U;
    public final /* synthetic */ InterfaceC2142Up0 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC2232Vl2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N32(C3532d42 c3532d42, InterfaceC2142Up0 interfaceC2142Up0, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3532d42;
        this.V = interfaceC2142Up0;
        this.W = context;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((N32) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new N32(this.U, this.V, this.W, (InterfaceC6123mk1) this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a A[LOOP:0: B:15:0x0036->B:21:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0060 A[EDGE_INSN: B:24:0x0060->B:17:0x0060 BREAK  A[LOOP:0: B:15:0x0036->B:21:0x007a], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0074 -> B:20:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0036
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            XU r1 = defpackage.XU.O
            int r2 = r0.T
            UG2 r3 = defpackage.UG2.a
            r4 = 1
            if (r2 == 0) goto L1b
            if (r2 != r4) goto L13
            int r2 = r0.S
            defpackage.Gg3.i(r21)
            goto L77
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1b:
            defpackage.Gg3.i(r21)
            java.util.concurrent.ExecutorService r2 = defpackage.S32.b
            Vl2 r2 = r0.X
            java.lang.Object r2 = r2.getValue()
            g42 r2 = (defpackage.C4335g42) r2
            nC1 r2 = r2.a
            nC1 r5 = defpackage.EnumC6246nC1.P
            if (r2 == r5) goto L2f
            return r3
        L2f:
            r2 = 3
        L30:
            d42 r5 = r0.U
            if (r2 <= 0) goto L7d
            Yl2 r15 = r5.h
        L36:
            java.lang.Object r14 = r15.getValue()
            r5 = r14
            g42 r5 = (defpackage.C4335g42) r5
            r16 = 0
            r17 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r18 = 1007(0x3ef, float:1.411E-42)
            r10 = r2
            r4 = r14
            r14 = r16
            r19 = r15
            r15 = r17
            r16 = r18
            g42 r5 = defpackage.C4335g42.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r6 = r19
            boolean r4 = r6.h(r4, r5)
            if (r4 == 0) goto L7a
            Up0 r4 = r0.V
            bF1 r4 = (defpackage.C3046bF1) r4
            r5 = 9
            r4.a(r5)
            r0.S = r2
            r4 = 1
            r0.T = r4
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r5 = defpackage.R03.b(r5, r0)
            if (r5 != r1) goto L77
            return r1
        L77:
            int r2 = r2 + (-1)
            goto L30
        L7a:
            r15 = r6
            r4 = 1
            goto L36
        L7d:
            da r1 = new da
            java.lang.Class<Up0> r9 = defpackage.InterfaceC2142Up0.class
            java.lang.String r10 = "performHapticFeedback"
            r7 = 1
            Up0 r8 = r0.V
            java.lang.String r11 = "performHapticFeedback-CdsT49E(I)V"
            r12 = 0
            r13 = 15
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            android.content.Context r2 = r0.W
            defpackage.S32.h(r2, r5, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.N32.u(java.lang.Object):java.lang.Object");
    }
}

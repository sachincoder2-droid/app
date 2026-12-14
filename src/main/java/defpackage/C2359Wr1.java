package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: Wr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2359Wr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Iterator S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C3211bs1 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2359Wr1(C3211bs1 c3211bs1, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c3211bs1;
        this.W = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2359Wr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2359Wr1 c2359Wr1 = new C2359Wr1(this.V, this.W, interfaceC4174fU);
        c2359Wr1.U = obj;
        return c2359Wr1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:1: B:27:0x0063->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0084 -> B:36:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0069
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r12) {
        /*
            r11 = this;
            XU r0 = defpackage.XU.O
            int r1 = r11.T
            UG2 r2 = defpackage.UG2.a
            r3 = 0
            r4 = 4
            r5 = 2
            r6 = 1
            bs1 r7 = r11.V
            if (r1 == 0) goto L2c
            if (r1 == r6) goto L26
            if (r1 != r5) goto L1e
            java.util.Iterator r1 = r11.S
            java.lang.Object r6 = r11.U
            java.util.Iterator r6 = (java.util.Iterator) r6
            defpackage.Gg3.i(r12)
            r12 = r6
            goto L8e
        L1e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L26:
            defpackage.Gg3.i(r12)     // Catch: java.lang.Throwable -> L2a
            goto L49
        L2a:
            r12 = move-exception
            goto L4c
        L2c:
            defpackage.Gg3.i(r12)
            java.lang.Object r12 = r11.U
            WU r12 = (defpackage.WU) r12
            s50 r12 = r7.a
            Wq1 r12 = r12.c()
            boolean r12 = r12 instanceof defpackage.C2147Uq1
            if (r12 != 0) goto L3e
            return r2
        L3e:
            Bi0 r12 = r11.W
            r11.T = r6     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r12 = r12.k(r11)     // Catch: java.lang.Throwable -> L2a
            if (r12 != r0) goto L49
            return r0
        L49:
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Throwable -> L2a
            goto L52
        L4c:
            NU1 r1 = new NU1
            r1.<init>(r12)
            r12 = r1
        L52:
            Q50 r1 = defpackage.Q50.O
            boolean r6 = r12 instanceof defpackage.NU1
            if (r6 == 0) goto L59
            r12 = r1
        L59:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.List r12 = defpackage.AbstractC6552oM.l0(r12, r4)
            java.util.Iterator r12 = r12.iterator()
        L63:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto Lb6
            java.lang.Object r1 = r12.next()
            kl2 r1 = (defpackage.C5592kl2) r1
            Or1 r6 = new Or1
            r8 = 3
            r6.<init>(r7, r8)
            tl2 r1 = defpackage.AbstractC8271ul2.c(r1, r6)
            boolean r6 = r1 instanceof defpackage.C7467rl2
            if (r6 == 0) goto L80
            rl2 r1 = (defpackage.C7467rl2) r1
            goto L81
        L80:
            r1 = r3
        L81:
            if (r1 != 0) goto L84
            goto L63
        L84:
            java.util.List r1 = r1.a
            java.util.List r1 = defpackage.AbstractC6552oM.l0(r1, r4)
            java.util.Iterator r1 = r1.iterator()
        L8e:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L63
            java.lang.Object r6 = r1.next()
            pl2 r6 = (defpackage.C6932pl2) r6
            java.lang.String r8 = r6.a
            boolean r8 = defpackage.C3211bs1.f(r7, r8)
            if (r8 != 0) goto L8e
            Vr1 r8 = new Vr1
            r8.<init>(r7, r6, r3)
            r11.U = r12
            r11.S = r1
            r11.T = r5
            r9 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r6 = defpackage.AbstractC6885pb3.q(r9, r8, r11)
            if (r6 != r0) goto L8e
            return r0
        Lb6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2359Wr1.u(java.lang.Object):java.lang.Object");
    }
}

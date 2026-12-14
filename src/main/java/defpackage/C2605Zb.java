package defpackage;

/* JADX INFO: renamed from: Zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2605Zb extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ HJ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2605Zb(HJ1 hj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = hj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2605Zb) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2605Zb c2605Zb = new C2605Zb(this.U, interfaceC4174fU);
        c2605Zb.T = obj;
        return c2605Zb;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0040 -> B:14:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0055
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r9) {
        /*
            r8 = this;
            XU r0 = defpackage.XU.O
            int r1 = r8.S
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r9)
            goto L43
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            defpackage.Gg3.i(r9)
            java.lang.Object r9 = r8.T
            WU r9 = (defpackage.WU) r9
            r1 = r9
        L21:
            boolean r9 = defpackage.AbstractC8746wY2.j(r1)
            if (r9 == 0) goto L5d
            G1 r9 = defpackage.G1.r0
            r8.T = r1
            r8.S = r2
            PU r3 = r8.P
            H53 r4 = defpackage.H53.T
            NU r4 = r3.N(r4)
            defpackage.AbstractC0707Gu0.n(r4)
            mi1 r3 = defpackage.X53.a(r3)
            java.lang.Object r9 = r3.k0(r9, r8)
            if (r9 != r0) goto L43
            return r0
        L43:
            HJ1 r9 = r8.U
            int[] r3 = r9.r0
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.c0
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L59
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L59:
            r9.l()
            goto L21
        L5d:
            UG2 r9 = defpackage.UG2.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2605Zb.u(java.lang.Object):java.lang.Object");
    }
}

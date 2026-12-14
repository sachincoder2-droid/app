package defpackage;

/* JADX INFO: renamed from: Mc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1259Mc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2195Vc1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1259Mc1(C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1259Mc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1259Mc1 c1259Mc1 = new C1259Mc1(this.U, interfaceC4174fU);
        c1259Mc1.T = obj;
        return c1259Mc1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0031 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x0033
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            XU r0 = defpackage.XU.O
            int r1 = r5.S
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r6)
            goto L34
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            defpackage.Gg3.i(r6)
            java.lang.Object r6 = r5.T
            WU r6 = (defpackage.WU) r6
            r1 = r6
        L21:
            boolean r6 = defpackage.AbstractC8746wY2.j(r1)
            if (r6 == 0) goto L40
            r5.T = r1
            r5.S = r2
            r3 = 250(0xfa, double:1.235E-321)
            java.lang.Object r6 = defpackage.R03.b(r3, r5)
            if (r6 != r0) goto L34
            return r0
        L34:
            Vc1 r6 = r5.U
            boolean r6 = r6.t
            if (r6 == 0) goto L21
            Vc1 r6 = r5.U
            r6.e()
            goto L21
        L40:
            UG2 r6 = defpackage.UG2.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1259Mc1.u(java.lang.Object):java.lang.Object");
    }
}

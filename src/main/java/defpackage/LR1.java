package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ NR1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new LR1(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0028 -> B:14:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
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
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.Gg3.i(r6)
            goto L2b
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            defpackage.Gg3.i(r6)
        L18:
            NR1 r6 = r5.T
            Jf3 r6 = r6.B
            boolean r6 = r6 instanceof defpackage.C1026Jw
            if (r6 != 0) goto L33
            r5.S = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = defpackage.R03.b(r3, r5)
            if (r6 != r0) goto L2b
            return r0
        L2b:
            NR1 r6 = r5.T
            dw r1 = defpackage.C3759dw.i
            r6.d(r1)
            goto L18
        L33:
            UG2 r6 = defpackage.UG2.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.LR1.u(java.lang.Object):java.lang.Object");
    }
}

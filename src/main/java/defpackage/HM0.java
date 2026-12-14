package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HM0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public WM0 U;
    public int V;
    public final /* synthetic */ WM0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HM0(WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HM0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new HM0(this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005a -> B:23:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r9) {
        /*
            r8 = this;
            XU r0 = defpackage.XU.O
            int r1 = r8.V
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            int r1 = r8.T
            int r4 = r8.S
            WM0 r5 = r8.U
            defpackage.Gg3.i(r9)
            goto L5d
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            int r1 = r8.T
            int r4 = r8.S
            WM0 r5 = r8.U
            defpackage.Gg3.i(r9)
            goto L4e
        L28:
            defpackage.Gg3.i(r9)
            WM0 r9 = r8.W
            boolean r1 = r9.v()
            if (r1 == 0) goto L36
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L36:
            r1 = 0
            r5 = r9
            r4 = r2
        L39:
            if (r1 >= r4) goto L6a
            if (r1 <= 0) goto L4e
            r8.U = r5
            r8.S = r4
            r8.T = r1
            r8.V = r3
            r6 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r9 = defpackage.R03.b(r6, r8)
            if (r9 != r0) goto L4e
            return r0
        L4e:
            r8.U = r5
            r8.S = r4
            r8.T = r1
            r8.V = r2
            java.lang.Object r9 = defpackage.WM0.c(r5, r8)
            if (r9 != r0) goto L5d
            return r0
        L5d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L68
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L68:
            int r1 = r1 + r3
            goto L39
        L6a:
            cC2 r9 = defpackage.C3302cC2.a
            boolean r9 = defpackage.C3302cC2.a()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.HM0.u(java.lang.Object):java.lang.Object");
    }
}

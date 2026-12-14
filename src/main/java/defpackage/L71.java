package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class L71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public boolean S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ C0442Eg W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        C0442Eg c0442Eg = C0442Eg.a;
        this.V = mayaForegroundService;
        this.W = c0442Eg;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((L71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        L71 l71 = new L71(this.V, interfaceC4174fU);
        l71.U = obj;
        return l71;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:15:0x0045 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0043 -> B:16:0x0046). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r10) {
        /*
            r9 = this;
            XU r0 = defpackage.XU.O
            int r1 = r9.T
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            defpackage.Gg3.i(r10)
            goto L99
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L19:
            boolean r1 = r9.S
            java.lang.Object r4 = r9.U
            WU r4 = (defpackage.WU) r4
            defpackage.Gg3.i(r10)
            goto L46
        L23:
            defpackage.Gg3.i(r10)
            java.lang.Object r10 = r9.U
            WU r10 = (defpackage.WU) r10
            com.getmaya.android.core.MayaForegroundService r1 = r9.V
            boolean r1 = com.getmaya.android.core.MayaForegroundService.a0(r1)
            r4 = r10
        L31:
            boolean r10 = defpackage.AbstractC8746wY2.j(r4)
            if (r10 == 0) goto L99
            r9.U = r4
            r9.S = r1
            r9.T = r3
            r5 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r10 = defpackage.R03.b(r5, r9)
            if (r10 != r0) goto L46
            return r0
        L46:
            com.getmaya.android.core.MayaForegroundService r10 = r9.V
            eb1 r5 = r10.P
            if (r5 != 0) goto L4d
            goto L99
        L4d:
            boolean r10 = r10.e0
            if (r10 != 0) goto L99
            com.getmaya.android.core.MayaForegroundService r10 = r9.V
            boolean r10 = com.getmaya.android.core.MayaForegroundService.a0(r10)
            java.util.Set r6 = defpackage.AbstractC4163fR0.a
            Eg r6 = r9.W
            r6.getClass()     // Catch: java.lang.Throwable -> L69
            Cg r6 = defpackage.C0442Eg.b     // Catch: java.lang.Throwable -> L69
            boolean r6 = r6.d()     // Catch: java.lang.Throwable -> L69
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L69
            goto L70
        L69:
            r6 = move-exception
            NU1 r7 = new NU1
            r7.<init>(r6)
            r6 = r7
        L70:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            boolean r8 = r6 instanceof defpackage.NU1
            if (r8 == 0) goto L77
            r6 = r7
        L77:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            ZQ0 r7 = defpackage.ZQ0.a
            boolean r7 = defpackage.ZQ0.c
            if (r6 == 0) goto L97
            if (r1 == 0) goto L97
            if (r10 != 0) goto L97
            if (r7 == 0) goto L97
            com.getmaya.android.core.MayaForegroundService r10 = r9.V
            r1 = 0
            r9.U = r1
            r9.T = r2
            java.lang.Object r10 = com.getmaya.android.core.MayaForegroundService.s(r9, r5, r10)
            if (r10 != r0) goto L99
            return r0
        L97:
            r1 = r10
            goto L31
        L99:
            UG2 r10 = defpackage.UG2.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.L71.u(java.lang.Object):java.lang.Object");
    }
}

package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class OY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ InterfaceC6289nN0 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OY0(InterfaceC6289nN0 interfaceC6289nN0, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6289nN0;
        this.V = context;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((OY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new OY0(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[PHI: r1
  0x0070: PHI (r1v1 mk1) = (r1v2 mk1), (r1v6 mk1) binds: [B:19:0x0050, B:24:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0084 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0082 -> B:13:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0052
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
            android.content.Context r2 = r9.V
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L25
            if (r1 == r6) goto L21
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            goto L25
        L13:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1b:
            mk1 r1 = r9.S
            defpackage.Gg3.i(r10)
            goto L66
        L21:
            defpackage.Gg3.i(r10)
            goto L48
        L25:
            defpackage.Gg3.i(r10)
        L28:
            nN0 r10 = r9.U
            pN0 r10 = r10.f()
            cN0 r10 = r10.d
            cN0 r1 = defpackage.EnumC3344cN0.R
            boolean r10 = r10.a(r1)
            if (r10 == 0) goto L78
            uX r10 = defpackage.AbstractC5651l00.b
            NY0 r1 = new NY0
            r1.<init>(r2, r5)
            r9.T = r6
            java.lang.Object r10 = defpackage.AbstractC5030if3.h(r10, r1, r9)
            if (r10 != r0) goto L48
            return r0
        L48:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            mk1 r1 = r9.W
            if (r10 == 0) goto L70
            r9.S = r1
            r9.T = r4
            uX r10 = defpackage.AbstractC5651l00.b
            k r7 = new k
            java.lang.String r8 = "app_open"
            r7.<init>(r5, r2, r8)
            java.lang.Object r10 = defpackage.AbstractC5030if3.h(r10, r7, r9)
            if (r10 != r0) goto L66
            return r0
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L70
            r10 = r6
            goto L71
        L70:
            r10 = 0
        L71:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r1.setValue(r10)
        L78:
            r9.S = r5
            r9.T = r3
            r7 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r10 = defpackage.R03.b(r7, r9)
            if (r10 != r0) goto L28
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.OY0.u(java.lang.Object):java.lang.Object");
    }
}

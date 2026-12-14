package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: qZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7141qZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public long T;
    public String U;
    public int V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6289nN0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7141qZ0(Context context, InterfaceC6289nN0 interfaceC6289nN0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = context;
        this.X = interfaceC6289nN0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C7141qZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7141qZ0(this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0038 -> B:13:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x003a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            XU r0 = defpackage.XU.O
            int r1 = r14.V
            r2 = 1
            r3 = 0
            r4 = 1000(0x3e8, double:4.94E-321)
            r6 = 0
            android.content.Context r8 = r14.W
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1a
            long r9 = r14.T
            int r1 = r14.S
            java.lang.String r11 = r14.U
            defpackage.Gg3.i(r15)
            goto L3b
        L1a:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L22:
            defpackage.Gg3.i(r15)
            java.lang.String r15 = defpackage.Bf3.p(r8)
            r11 = r15
            r1 = r3
        L2b:
            r9 = r6
        L2c:
            r14.U = r11
            r14.S = r1
            r14.T = r9
            r14.V = r2
            java.lang.Object r15 = defpackage.R03.b(r4, r14)
            if (r15 != r0) goto L3b
            return r0
        L3b:
            nN0 r15 = r14.X
            pN0 r15 = r15.f()
            cN0 r15 = r15.d
            cN0 r12 = defpackage.EnumC3344cN0.R
            boolean r15 = r15.a(r12)
            if (r15 == 0) goto L2c
            long r9 = r9 + r4
            java.lang.String r15 = defpackage.Bf3.p(r8)
            boolean r11 = defpackage.AbstractC2894ag3.b(r15, r11)
            r11 = r11 ^ r2
            if (r11 != 0) goto L70
            if (r1 > 0) goto L5c
            r12 = 4000(0xfa0, double:1.9763E-320)
            goto L69
        L5c:
            if (r1 != r2) goto L61
            r12 = 8000(0x1f40, double:3.9525E-320)
            goto L69
        L61:
            r12 = 2
            if (r1 != r12) goto L67
            r12 = 15000(0x3a98, double:7.411E-320)
            goto L69
        L67:
            r12 = 30000(0x7530, double:1.4822E-319)
        L69:
            int r12 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r12 < 0) goto L6e
            goto L70
        L6e:
            r11 = r15
            goto L2c
        L70:
            Yl2 r9 = com.getmaya.android.core.MayaForegroundService.q7
            java.lang.Object r9 = r9.getValue()
            z0 r9 = (defpackage.C9401z0) r9
            Rh0 r9 = r9.a
            Rh0 r10 = defpackage.EnumC1798Rh0.V
            if (r9 == r10) goto L7f
            goto L98
        L7f:
            java.util.concurrent.atomic.AtomicBoolean r9 = com.getmaya.android.core.MayaForegroundService.v7
            boolean r9 = r9.compareAndSet(r3, r2)
            if (r9 != 0) goto L88
            goto L98
        L88:
            android.content.Context r9 = r8.getApplicationContext()
            dU r10 = com.getmaya.android.core.MayaForegroundService.U5
            o11 r12 = new o11
            r13 = 0
            r12.<init>(r9, r13)
            r9 = 3
            defpackage.AbstractC5030if3.f(r10, r13, r3, r12, r9)
        L98:
            if (r11 == 0) goto L9c
            r1 = r3
            goto L9e
        L9c:
            int r1 = r1 + 1
        L9e:
            r11 = r15
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7141qZ0.u(java.lang.Object):java.lang.Object");
    }
}

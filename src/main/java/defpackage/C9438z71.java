package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: z71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9438z71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9438z71(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.V = mayaForegroundService;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9438z71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9438z71 c9438z71 = new C9438z71(interfaceC4174fU, this.V, this.W);
        c9438z71.U = obj;
        return c9438z71;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    /* JADX WARN: Code duplicated, block: B:13:0x003e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003c -> B:14:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            XU r0 = defpackage.XU.O
            int r1 = r7.T
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.S
            java.lang.Object r1 = r7.U
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r8)
            goto L3f
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            defpackage.Gg3.i(r8)
            java.lang.Object r8 = r7.U
            WU r8 = (defpackage.WU) r8
            java.util.concurrent.atomic.AtomicLong r1 = defpackage.C4133fJ2.b
            long r3 = r1.get()
            r1 = r8
        L29:
            boolean r8 = defpackage.AbstractC8746wY2.j(r1)
            if (r8 == 0) goto L78
            r7.U = r1
            r7.S = r3
            r7.T = r2
            r5 = 90000(0x15f90, double:4.4466E-319)
            java.lang.Object r8 = defpackage.R03.b(r5, r7)
            if (r8 != r0) goto L3f
            return r0
        L3f:
            com.getmaya.android.core.MayaForegroundService r8 = r7.V
            boolean r8 = r8.e0
            if (r8 != 0) goto L29
            com.getmaya.android.core.MayaForegroundService r8 = r7.V
            boolean r8 = r8.Y0
            if (r8 != 0) goto L29
            com.getmaya.android.core.MayaForegroundService r8 = r7.V
            boolean r8 = r8.n2()
            if (r8 == 0) goto L54
            goto L29
        L54:
            Yl2 r8 = com.getmaya.android.core.MayaForegroundService.h6
            java.lang.Object r8 = r8.getValue()
            ia1 r5 = defpackage.EnumC5004ia1.Q
            if (r8 != r5) goto L29
            fJ2 r8 = defpackage.C4133fJ2.a
            boolean r8 = defpackage.C4133fJ2.b(r3)
            if (r8 == 0) goto L29
            java.util.concurrent.atomic.AtomicLong r8 = defpackage.C4133fJ2.b
            long r3 = r8.get()
            com.getmaya.android.core.MayaForegroundService r8 = r7.V
            eb1 r8 = r8.P
            if (r8 == 0) goto L29
            java.lang.String r5 = r7.W
            r8.A0(r5)
            goto L29
        L78:
            UG2 r8 = defpackage.UG2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9438z71.u(java.lang.Object):java.lang.Object");
    }
}

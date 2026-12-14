package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: x81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8907x81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8907x81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8907x81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8907x81 c8907x81 = new C8907x81(this.U, interfaceC4174fU);
        c8907x81.T = obj;
        return c8907x81;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0031 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0046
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
            if (r6 == 0) goto L7e
            r5.T = r1
            r5.S = r2
            r3 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r6 = defpackage.R03.b(r3, r5)
            if (r6 != r0) goto L34
            return r0
        L34:
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            boolean r6 = r6.e0
            if (r6 != 0) goto L40
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            boolean r6 = r6.C0
            if (r6 == 0) goto L21
        L40:
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            DQ2 r3 = r6.g0
            if (r3 != 0) goto L21
            boolean r6 = r6.r0
            if (r6 != 0) goto L21
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            boolean r6 = r6.t0
            if (r6 != 0) goto L21
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            boolean r6 = r6.n2()
            if (r6 != 0) goto L21
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            boolean r6 = r6.C4
            if (r6 != 0) goto L21
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            Tk2 r6 = r6.i0
            if (r6 == 0) goto L6b
            boolean r6 = r6.c()
            if (r6 != r2) goto L6b
            goto L21
        L6b:
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            Tk2 r6 = r6.l0
            if (r6 == 0) goto L78
            boolean r6 = r6.c()
            if (r6 != r2) goto L78
            goto L21
        L78:
            com.getmaya.android.core.MayaForegroundService r6 = r5.U
            r6.J3()
            goto L21
        L7e:
            UG2 r6 = defpackage.UG2.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8907x81.u(java.lang.Object):java.lang.Object");
    }
}

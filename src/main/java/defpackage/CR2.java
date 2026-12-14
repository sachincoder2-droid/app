package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* JADX INFO: loaded from: classes.dex */
public final class CR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WatchmanActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CR2(WatchmanActivity watchmanActivity, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = watchmanActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((CR2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CR2(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:12:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r10) {
        /*
            r9 = this;
            XU r0 = defpackage.XU.O
            int r1 = r9.S
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.Gg3.i(r10)
            goto L23
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L15:
            defpackage.Gg3.i(r10)
        L18:
            r9.S = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r10 = defpackage.R03.b(r3, r9)
            if (r10 != r0) goto L23
            return r0
        L23:
            com.getmaya.android.ui.facelock.WatchmanActivity r10 = r9.T
            long r3 = r10.n0
            r5 = 0
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 <= 0) goto L18
            long r3 = android.os.SystemClock.elapsedRealtime()
            com.getmaya.android.ui.facelock.WatchmanActivity r10 = r9.T
            long r7 = r10.n0
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 <= 0) goto L18
            com.getmaya.android.ui.facelock.WatchmanActivity r10 = r9.T
            r10.n0 = r5
            android.view.Window r1 = r10.getWindow()
            android.view.Window r10 = r10.getWindow()
            android.view.WindowManager$LayoutParams r10 = r10.getAttributes()
            r3 = 1017370378(0x3ca3d70a, float:0.02)
            r10.screenBrightness = r3
            r1.setAttributes(r10)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.CR2.u(java.lang.Object):java.lang.Object");
    }
}

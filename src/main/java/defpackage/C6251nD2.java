package defpackage;

/* JADX INFO: renamed from: nD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6251nD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ int V;
    public final /* synthetic */ C6787pD2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6251nD2(int i, C6787pD2 c6787pD2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = i;
        this.W = c6787pD2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6251nD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6251nD2 c6251nD2 = new C6251nD2(this.V, this.W, interfaceC4174fU);
        c6251nD2.U = obj;
        return c6251nD2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:26:0x006c, B:28:0x0070), top: B:41:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #1 {all -> 0x003c, blocks: (B:33:0x0085, B:35:0x0089), top: B:43:0x0085 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0080 -> B:7:0x0015). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r11) {
        /*
            r10 = this;
            XU r0 = defpackage.XU.O
            int r1 = r10.T
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            long r4 = r10.S
            java.lang.Object r1 = r10.U
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r11)
        L15:
            r11 = r1
            r6 = r4
            goto L83
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            long r4 = r10.S
            java.lang.Object r1 = r10.U
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r11)
            goto L5b
        L2a:
            defpackage.Gg3.i(r11)
            java.lang.Object r11 = r10.U
            WU r11 = (defpackage.WU) r11
            long r4 = java.lang.System.currentTimeMillis()
            int r1 = r10.V
            long r6 = (long) r1
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r8
            long r6 = r6 + r4
        L3c:
            boolean r1 = defpackage.AbstractC8746wY2.j(r11)
            if (r1 == 0) goto L8f
            long r4 = java.lang.System.currentTimeMillis()
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto L8f
            r10.U = r11
            r10.S = r6
            r10.T = r3
            r4 = 7000(0x1b58, double:3.4585E-320)
            java.lang.Object r1 = defpackage.R03.b(r4, r10)
            if (r1 != r0) goto L59
            return r0
        L59:
            r1 = r11
            r4 = r6
        L5b:
            boolean r11 = defpackage.AbstractC8746wY2.j(r1)
            if (r11 == 0) goto L8f
            long r6 = java.lang.System.currentTimeMillis()
            int r11 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r11 < 0) goto L6a
            goto L8f
        L6a:
            pD2 r11 = r10.W
            android.media.MediaPlayer r11 = r11.h     // Catch: java.lang.Throwable -> L74
            if (r11 == 0) goto L74
            r6 = 0
            r11.setVolume(r6, r6)     // Catch: java.lang.Throwable -> L74
        L74:
            r10.U = r1
            r10.S = r4
            r10.T = r2
            r6 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r11 = defpackage.R03.b(r6, r10)
            if (r11 != r0) goto L15
            return r0
        L83:
            pD2 r1 = r10.W
            android.media.MediaPlayer r1 = r1.h     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L3c
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.setVolume(r4, r4)     // Catch: java.lang.Throwable -> L3c
            goto L3c
        L8f:
            pD2 r11 = r10.W
            r11.j()
            UG2 r11 = defpackage.UG2.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6251nD2.u(java.lang.Object):java.lang.Object");
    }
}

package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: oZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6605oZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public int U;
    public long V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ InterfaceC6289nN0 Z;
    public final /* synthetic */ WM0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6605oZ0(Context context, InterfaceC6289nN0 interfaceC6289nN0, WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = context;
        this.Z = interfaceC6289nN0;
        this.a0 = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C6605oZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6605oZ0 c6605oZ0 = new C6605oZ0(this.Y, this.Z, this.a0, interfaceC4174fU);
        c6605oZ0.X = obj;
        return c6605oZ0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006b -> B:14:0x004c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008f -> B:14:0x004c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x006d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 1000(0x3e8, double:4.94E-321)
            android.content.Context r5 = r0.Y
            r8 = 0
            r9 = 2
            r10 = 1
            if (r2 == 0) goto L3d
            if (r2 == r10) goto L2a
            if (r2 != r9) goto L22
            int r2 = r0.U
            int r11 = r0.T
            java.lang.String r12 = r0.S
            java.lang.Object r13 = r0.X
            WU r13 = (defpackage.WU) r13
            defpackage.Gg3.i(r20)     // Catch: java.lang.Throwable -> La8
            goto La8
        L22:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2a:
            long r11 = r0.V
            int r2 = r0.T
            java.lang.String r13 = r0.S
            java.lang.Object r14 = r0.X
            WU r14 = (defpackage.WU) r14
            defpackage.Gg3.i(r20)
            r18 = r14
            r14 = r2
            r2 = r18
            goto L5d
        L3d:
            defpackage.Gg3.i(r20)
            java.lang.Object r2 = r0.X
            WU r2 = (defpackage.WU) r2
            java.lang.String r11 = defpackage.Bf3.p(r5)
            r14 = r8
            r13 = r11
        L4a:
            r11 = 0
        L4c:
            r0.X = r2
            r0.S = r13
            r0.T = r14
            r0.V = r11
            r0.W = r10
            java.lang.Object r15 = defpackage.R03.b(r3, r0)
            if (r15 != r1) goto L5d
            return r1
        L5d:
            nN0 r15 = r0.Z
            pN0 r15 = r15.f()
            cN0 r15 = r15.d
            cN0 r6 = defpackage.EnumC3344cN0.R
            boolean r6 = r15.a(r6)
            if (r6 == 0) goto L4c
            long r11 = r11 + r3
            java.lang.String r6 = defpackage.Bf3.p(r5)
            boolean r7 = defpackage.AbstractC2894ag3.b(r6, r13)
            r7 = r7 ^ r10
            if (r7 != 0) goto L91
            if (r14 > 0) goto L7e
            r16 = 4000(0xfa0, double:1.9763E-320)
            goto L8a
        L7e:
            if (r14 != r10) goto L83
            r16 = 8000(0x1f40, double:3.9525E-320)
            goto L8a
        L83:
            if (r14 != r9) goto L88
            r16 = 15000(0x3a98, double:7.411E-320)
            goto L8a
        L88:
            r16 = 30000(0x7530, double:1.4822E-319)
        L8a:
            int r13 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r13 < 0) goto L8f
            goto L91
        L8f:
            r13 = r6
            goto L4c
        L91:
            WM0 r11 = r0.a0
            r0.X = r2     // Catch: java.lang.Throwable -> La4
            r0.S = r6     // Catch: java.lang.Throwable -> La4
            r0.T = r14     // Catch: java.lang.Throwable -> La4
            r0.U = r7     // Catch: java.lang.Throwable -> La4
            r0.W = r9     // Catch: java.lang.Throwable -> La4
            java.lang.Object r11 = r11.z(r0)     // Catch: java.lang.Throwable -> La4
            if (r11 != r1) goto La4
            return r1
        La4:
            r13 = r2
            r12 = r6
            r2 = r7
            r11 = r14
        La8:
            if (r2 == 0) goto Lac
            r14 = r8
            goto Lae
        Lac:
            int r11 = r11 + r10
            r14 = r11
        Lae:
            r2 = r13
            r13 = r12
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6605oZ0.u(java.lang.Object):java.lang.Object");
    }
}

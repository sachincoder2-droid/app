package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class ZD1 extends MU1 implements InterfaceC0555Fi0 {
    public int Q;
    public int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AccessibilityNodeInfo U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZD1(AccessibilityNodeInfo accessibilityNodeInfo, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = accessibilityNodeInfo;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ZD1) r((InterfaceC4174fU) obj2, (Y42) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        ZD1 zd1 = new ZD1(this.U, interfaceC4174fU);
        zd1.T = obj;
        return zd1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x0034
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r11) {
        /*
            r10 = this;
            XU r0 = defpackage.XU.O
            int r1 = r10.S
            UG2 r2 = defpackage.UG2.a
            android.view.accessibility.AccessibilityNodeInfo r3 = r10.U
            r4 = 1
            if (r1 == 0) goto L76
            r5 = 2
            if (r1 == r4) goto L24
            if (r1 != r5) goto L1c
            int r1 = r10.R
            int r6 = r10.Q
            java.lang.Object r7 = r10.T
            Y42 r7 = (defpackage.Y42) r7
            defpackage.Gg3.i(r11)
            goto L73
        L1c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L24:
            java.lang.Object r1 = r10.T
            Y42 r1 = (defpackage.Y42) r1
            defpackage.Gg3.i(r11)
            int r11 = r3.getChildCount()
            r6 = 0
            r7 = r1
            r1 = r11
        L32:
            if (r6 >= r1) goto L75
            android.view.accessibility.AccessibilityNodeInfo r11 = r3.getChild(r6)     // Catch: java.lang.Throwable -> L39
            goto L40
        L39:
            r11 = move-exception
            NU1 r8 = new NU1
            r8.<init>(r11)
            r11 = r8
        L40:
            boolean r8 = r11 instanceof defpackage.NU1
            r9 = 0
            if (r8 == 0) goto L47
            r11 = r9
        L47:
            android.view.accessibility.AccessibilityNodeInfo r11 = (android.view.accessibility.AccessibilityNodeInfo) r11
            ZD1 r8 = new ZD1
            r8.<init>(r11, r9)
            r10.T = r7
            r10.Q = r6
            r10.R = r1
            r10.S = r5
            r7.getClass()
            Y42 r11 = defpackage.AbstractC2734a52.c(r8)
            boolean r8 = r11.hasNext()
            if (r8 != 0) goto L65
            r11 = r2
            goto L6c
        L65:
            r7.Q = r11
            r7.O = r5
            r7.R = r10
            r11 = r0
        L6c:
            if (r11 != r0) goto L6f
            goto L70
        L6f:
            r11 = r2
        L70:
            if (r11 != r0) goto L73
            return r0
        L73:
            int r6 = r6 + r4
            goto L32
        L75:
            return r2
        L76:
            defpackage.Gg3.i(r11)
            java.lang.Object r11 = r10.T
            Y42 r11 = (defpackage.Y42) r11
            if (r3 != 0) goto L80
            return r2
        L80:
            r10.T = r11
            r10.S = r4
            r11.b(r10, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ZD1.u(java.lang.Object):java.lang.Object");
    }
}

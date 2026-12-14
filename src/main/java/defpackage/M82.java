package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class M82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public LinkedHashMap T;
    public Iterator U;
    public LinkedHashMap V;
    public Object W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ Context Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M82(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((M82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        M82 m82 = new M82(this.Z, interfaceC4174fU);
        m82.Y = obj;
        return m82;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0078 -> B:23:0x0079). Please report as a decompilation issue!!! */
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
            int r1 = r10.X
            r2 = 1
            if (r1 == 0) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r1 = r10.W
            java.util.LinkedHashMap r3 = r10.V
            java.util.Iterator r4 = r10.U
            java.util.LinkedHashMap r5 = r10.T
            android.content.Context r6 = r10.S
            java.lang.Object r7 = r10.Y
            WU r7 = (defpackage.WU) r7
            defpackage.Gg3.i(r11)     // Catch: java.lang.Throwable -> L1b
            goto L79
        L1b:
            r11 = move-exception
            goto L83
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            defpackage.Gg3.i(r11)
            java.lang.Object r11 = r10.Y
            WU r11 = (defpackage.WU) r11
            m70 r1 = defpackage.GA0.d0
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r4 = 10
            int r4 = defpackage.AbstractC7088qM.r(r1, r4)
            int r4 = defpackage.PU0.f(r4)
            r5 = 16
            if (r4 >= r5) goto L3f
            r4 = r5
        L3f:
            r3.<init>(r4)
            b0 r4 = new b0
            r5 = 0
            r4.<init>(r1, r5)
            android.content.Context r1 = r10.Z
            r7 = r11
            r6 = r1
        L4c:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L97
            java.lang.Object r1 = r4.next()
            r11 = r1
            GA0 r11 = (defpackage.GA0) r11
            dU r5 = defpackage.P82.a     // Catch: java.lang.Throwable -> L81
            r10.Y = r7     // Catch: java.lang.Throwable -> L81
            r10.S = r6     // Catch: java.lang.Throwable -> L81
            r10.T = r3     // Catch: java.lang.Throwable -> L81
            r10.U = r4     // Catch: java.lang.Throwable -> L81
            r10.V = r3     // Catch: java.lang.Throwable -> L81
            r10.W = r1     // Catch: java.lang.Throwable -> L81
            r10.X = r2     // Catch: java.lang.Throwable -> L81
            uX r5 = defpackage.AbstractC5651l00.b     // Catch: java.lang.Throwable -> L81
            L82 r8 = new L82     // Catch: java.lang.Throwable -> L81
            r9 = 0
            r8.<init>(r6, r11, r9)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r11 = defpackage.AbstractC5030if3.h(r5, r8, r10)     // Catch: java.lang.Throwable -> L81
            if (r11 != r0) goto L78
            return r0
        L78:
            r5 = r3
        L79:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1b
            r11.getClass()     // Catch: java.lang.Throwable -> L1b
            goto L89
        L7f:
            r5 = r3
            goto L83
        L81:
            r11 = move-exception
            goto L7f
        L83:
            NU1 r8 = new NU1
            r8.<init>(r11)
            r11 = r8
        L89:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            boolean r9 = r11 instanceof defpackage.NU1
            if (r9 == 0) goto L90
            r11 = r8
        L90:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            r3.put(r1, r11)
            r3 = r5
            goto L4c
        L97:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.M82.u(java.lang.Object):java.lang.Object");
    }
}

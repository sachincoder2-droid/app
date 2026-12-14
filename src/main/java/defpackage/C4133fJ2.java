package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: fJ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4133fJ2 {
    public static final C4133fJ2 a = new C4133fJ2();
    public static final AtomicLong b = new AtomicLong(0);

    public static boolean b(long j) {
        return b.get() > j;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0063 -> B:25:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(long r9, long r11, long r13, defpackage.InterfaceC4174fU r15) {
        /*
            r8 = this;
            boolean r0 = r15 instanceof defpackage.C3865eJ2
            if (r0 == 0) goto L13
            r0 = r15
            eJ2 r0 = (defpackage.C3865eJ2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            eJ2 r0 = new eJ2
            r0.<init>(r8, r15)
        L18:
            java.lang.Object r15 = r0.W
            XU r1 = defpackage.XU.O
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            long r9 = r0.V
            long r11 = r0.U
            long r13 = r0.T
            long r4 = r0.S
            fJ2 r2 = r0.R
            defpackage.Gg3.i(r15)
            goto L66
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            defpackage.Gg3.i(r15)
            boolean r15 = b(r9)
            if (r15 == 0) goto L45
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L45:
            r2 = r8
        L46:
            r4 = 0
            int r15 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r15 <= 0) goto L75
            long r4 = java.lang.Math.min(r13, r11)
            r0.R = r2
            r0.S = r9
            r0.T = r13
            r0.U = r11
            r0.V = r4
            r0.Y = r3
            java.lang.Object r15 = defpackage.R03.b(r4, r0)
            if (r15 != r1) goto L63
            return r1
        L63:
            r6 = r9
            r9 = r4
            r4 = r6
        L66:
            long r11 = r11 - r9
            r2.getClass()
            boolean r9 = b(r4)
            if (r9 == 0) goto L73
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L73:
            r9 = r4
            goto L46
        L75:
            boolean r9 = b(r9)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4133fJ2.a(long, long, long, fU):java.lang.Object");
    }
}

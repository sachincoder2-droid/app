package defpackage;

import java.util.List;

/* JADX INFO: renamed from: y20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9144y20 {
    public static final float a = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[LOOP:0: B:22:0x0064->B:26:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x007c A[EDGE_INSN: B:52:0x007c->B:28:0x007c BREAK  A[LOOP:0: B:22:0x0064->B:26:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0057 -> B:21:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(long r12, defpackage.InterfaceC4174fU r14, defpackage.C3204bq2 r15) {
        /*
            boolean r0 = r14 instanceof defpackage.C6465o20
            if (r0 == 0) goto L13
            r0 = r14
            o20 r0 = (defpackage.C6465o20) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            o20 r0 = new o20
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.T
            XU r1 = defpackage.XU.O
            int r2 = r0.U
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kQ1 r12 = r0.S
            bq2 r13 = r0.R
            defpackage.Gg3.i(r14)
            r15 = r13
            goto L5a
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            defpackage.Gg3.i(r14)
            dq2 r14 = r15.S
            sJ1 r14 = r14.g0
            boolean r14 = f(r14, r12)
            if (r14 == 0) goto L43
            return r4
        L43:
            kQ1 r14 = new kQ1
            r14.<init>()
            r14.O = r12
            r12 = r14
        L4b:
            r0.R = r15
            r0.S = r12
            r0.U = r3
            tJ1 r13 = defpackage.EnumC7881tJ1.P
            java.lang.Object r14 = r15.b(r13, r0)
            if (r14 != r1) goto L5a
            return r1
        L5a:
            sJ1 r14 = (defpackage.C7613sJ1) r14
            java.util.List r13 = r14.a
            int r2 = r13.size()
            r5 = 0
            r6 = r5
        L64:
            if (r6 >= r2) goto L7b
            java.lang.Object r7 = r13.get(r6)
            r8 = r7
            zJ1 r8 = (defpackage.C9489zJ1) r8
            long r8 = r8.a
            long r10 = r12.O
            boolean r8 = defpackage.C9221yJ1.a(r8, r10)
            if (r8 == 0) goto L78
            goto L7c
        L78:
            int r6 = r6 + 1
            goto L64
        L7b:
            r7 = r4
        L7c:
            zJ1 r7 = (defpackage.C9489zJ1) r7
            if (r7 != 0) goto L82
            r7 = r4
            goto Lb7
        L82:
            boolean r13 = defpackage.AbstractC7158qc3.e(r7)
            if (r13 == 0) goto Laa
            java.util.List r13 = r14.a
            int r14 = r13.size()
        L8e:
            if (r5 >= r14) goto L9f
            java.lang.Object r2 = r13.get(r5)
            r6 = r2
            zJ1 r6 = (defpackage.C9489zJ1) r6
            boolean r6 = r6.d
            if (r6 == 0) goto L9c
            goto La0
        L9c:
            int r5 = r5 + 1
            goto L8e
        L9f:
            r2 = r4
        La0:
            zJ1 r2 = (defpackage.C9489zJ1) r2
            if (r2 != 0) goto La5
            goto Lb7
        La5:
            long r13 = r2.a
            r12.O = r13
            goto L4b
        Laa:
            long r13 = defpackage.AbstractC7158qc3.l(r7, r3)
            r5 = 0
            boolean r13 = defpackage.C1935Sp1.c(r13, r5)
            r13 = r13 ^ r3
            if (r13 == 0) goto L4b
        Lb7:
            if (r7 == 0) goto Lc0
            boolean r12 = r7.b()
            if (r12 != 0) goto Lc0
            r4 = r7
        Lc0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC9144y20.a(long, fU, bq2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd A[LOOP:0: B:24:0x00a8->B:28:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4 A[EDGE_INSN: B:67:0x00c4->B:30:0x00c4 BREAK  A[LOOP:0: B:24:0x00a8->B:28:0x00bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0139 -> B:60:0x013d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.C3204bq2 r17, long r18, int r20, defpackage.K r21, defpackage.InterfaceC4174fU r22) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC9144y20.b(bq2, long, int, K, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final Object c(long j, InterfaceC4174fU interfaceC4174fU, C3204bq2 c3204bq2) {
        C7001q20 c7001q20;
        Object obj;
        C9489zJ1 c9489zJ1;
        if (interfaceC4174fU instanceof C7001q20) {
            c7001q20 = (C7001q20) interfaceC4174fU;
            int i = c7001q20.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7001q20.U = i - Integer.MIN_VALUE;
            } else {
                c7001q20 = new C7001q20(interfaceC4174fU);
            }
        } else {
            c7001q20 = new C7001q20(interfaceC4174fU);
        }
        Object obj2 = c7001q20.T;
        Object obj3 = XU.O;
        int i2 = c7001q20.U;
        try {
            if (i2 == 0) {
                Gg3.i(obj2);
                if (f(c3204bq2.S.g0, j)) {
                    return null;
                }
                List list = c3204bq2.S.g0.a;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i3);
                    if (C9221yJ1.a(((C9489zJ1) obj).a, j)) {
                        break;
                    }
                    i3++;
                }
                c9489zJ1 = (C9489zJ1) obj;
                if (c9489zJ1 == null) {
                    return null;
                }
                C5766lQ1 c5766lQ1 = new C5766lQ1();
                C5766lQ1 c5766lQ2 = new C5766lQ1();
                c5766lQ2.O = c9489zJ1;
                long jC = c3204bq2.g().c();
                InterfaceC0555Fi0 c7268r20 = new C7268r20(c5766lQ2, c5766lQ1, null);
                c7001q20.R = c9489zJ1;
                c7001q20.S = c5766lQ1;
                c7001q20.U = 1;
                Object objI = c3204bq2.i(jC, c7268r20, c7001q20);
                j = objI;
                if (objI == obj3) {
                    return obj3;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5766lQ1 c5766lQ3 = c7001q20.S;
                c9489zJ1 = c7001q20.R;
                Gg3.i(obj2);
                j = c5766lQ3;
            }
            return null;
        } catch (C8149uJ1 unused) {
            C9489zJ1 c9489zJ2 = (C9489zJ1) j.O;
            return c9489zJ2 == null ? c9489zJ1 : c9489zJ2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(defpackage.C3204bq2 r4, long r5, defpackage.InterfaceC0139Bi0 r7, defpackage.InterfaceC4174fU r8) {
        /*
            boolean r0 = r8 instanceof defpackage.C8608w20
            if (r0 == 0) goto L13
            r0 = r8
            w20 r0 = (defpackage.C8608w20) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            w20 r0 = new w20
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.T
            XU r1 = defpackage.XU.O
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            Bi0 r4 = r0.S
            bq2 r5 = r0.R
            defpackage.Gg3.i(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.Gg3.i(r8)
        L38:
            r0.R = r4
            r0.S = r7
            r0.U = r3
            java.lang.Object r8 = a(r5, r0, r4)
            if (r8 != r1) goto L45
            return r1
        L45:
            zJ1 r8 = (defpackage.C9489zJ1) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = defpackage.AbstractC7158qc3.e(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.k(r8)
            long r5 = r8.a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC9144y20.d(bq2, long, Bi0, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:0: B:24:0x0088->B:28:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00a9 A[EDGE_INSN: B:75:0x00a9->B:30:0x00a9 BREAK  A[LOOP:0: B:24:0x0088->B:28:0x009f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0079 -> B:23:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(defpackage.C3204bq2 r18, long r19, defpackage.C8072u20 r21, defpackage.InterfaceC4174fU r22) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC9144y20.e(bq2, long, u20, fU):java.lang.Object");
    }

    public static final boolean f(C7613sJ1 c7613sJ1, long j) {
        Object obj;
        List list = c7613sJ1.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (C9221yJ1.a(((C9489zJ1) obj).a, j)) {
                break;
            }
            i++;
        }
        C9489zJ1 c9489zJ1 = (C9489zJ1) obj;
        if (c9489zJ1 != null && c9489zJ1.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float g(JL2 jl2, int i) {
        return AbstractC9301yc3.f(i, 2) ? jl2.d() * a : jl2.d();
    }
}

package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: oD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6518oD1 {
    public final Context a;
    public final InterfaceC0139Bi0 b;
    public final C9304yd1 c;
    public final ET2 d;
    public final C0772Hk1 e = AbstractC9162y53.a();
    public volatile C5911ly1 f;

    public C6518oD1(Context context, C11 c11) {
        this.a = context;
        this.b = c11;
        this.c = new C9304yd1(context);
        this.d = new ET2(context);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [oD1] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    public final Object a(String str, int i, String str2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C5178jD1 c5178jD1;
        ?? r1;
        int i2;
        String str3;
        boolean z2;
        ?? r11;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C5178jD1) {
            c5178jD1 = (C5178jD1) interfaceC4174fU;
            int i3 = c5178jD1.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5178jD1.Z = i3 - Integer.MIN_VALUE;
            } else {
                c5178jD1 = new C5178jD1(this, interfaceC4174fU);
            }
        } else {
            c5178jD1 = new C5178jD1(this, interfaceC4174fU);
        }
        C5178jD1 c5178jD2 = c5178jD1;
        Object objB = c5178jD2.X;
        XU xu = XU.O;
        int i4 = c5178jD2.Z;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    boolean z3 = c5178jD2.W;
                    int i5 = c5178jD2.V;
                    C0772Hk1 c0772Hk2 = c5178jD2.U;
                    String str4 = c5178jD2.T;
                    String str5 = c5178jD2.S;
                    C6518oD1 c6518oD1 = (C6518oD1) c5178jD2.R;
                    Gg3.i(objB);
                    str3 = str4;
                    z2 = z3;
                    i2 = i5;
                    r11 = str5;
                    r1 = c6518oD1;
                    c0772Hk1 = c0772Hk2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek1 = (InterfaceC0460Ek1) c5178jD2.R;
                    Gg3.i(objB);
                    str = interfaceC0460Ek1;
                }
                C4912iD1 c4912iD1 = (C4912iD1) objB;
                ((C0772Hk1) str).f(null);
                return c4912iD1;
            }
            Gg3.i(objB);
            c5178jD2.R = this;
            c5178jD2.S = str;
            c5178jD2.T = str2;
            C0772Hk1 c0772Hk3 = this.e;
            c5178jD2.U = c0772Hk3;
            c5178jD2.V = i;
            c5178jD2.W = z;
            c5178jD2.Z = 1;
            if (c0772Hk3.d(c5178jD2, null) == xu) {
                return xu;
            }
            r1 = this;
            i2 = i;
            str3 = str2;
            z2 = z;
            r11 = str;
            c0772Hk1 = c0772Hk3;
            c5178jD2.R = c0772Hk1;
            c5178jD2.S = null;
            c5178jD2.T = null;
            c5178jD2.U = null;
            c5178jD2.Z = 2;
            objB = r1.b(r11, i2, str3, z2, c5178jD2);
            str = c0772Hk1;
            if (objB == xu) {
                return xu;
            }
            C4912iD1 c4912iD2 = (C4912iD1) objB;
            ((C0772Hk1) str).f(null);
            return c4912iD2;
        } catch (Throwable th) {
            ((C0772Hk1) str).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:202:0x059a  */
    /* JADX WARN: Code duplicated, block: B:205:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:207:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:222:0x0610 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:223:0x0611  */
    /* JADX WARN: Code duplicated, block: B:267:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:269:0x06ef A[EDGE_INSN: B:269:0x06ef->B:277:0x0707 BREAK  A[LOOP:4: B:271:0x06f5->B:351:?]] */
    /* JADX WARN: Code duplicated, block: B:270:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:273:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:278:0x0709  */
    /* JADX WARN: Code duplicated, block: B:282:0x073a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0750  */
    /* JADX WARN: Code duplicated, block: B:285:0x077a  */
    /* JADX WARN: Code duplicated, block: B:289:0x07bf A[EDGE_INSN: B:289:0x07bf->B:296:0x07d6 BREAK  A[LOOP:3: B:291:0x07c5->B:348:?]] */
    /* JADX WARN: Code duplicated, block: B:290:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:293:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:298:0x07de  */
    /* JADX WARN: Code duplicated, block: B:301:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:304:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:308:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:311:0x0811  */
    /* JADX WARN: Code duplicated, block: B:314:0x081d  */
    /* JADX WARN: Code duplicated, block: B:315:0x0820  */
    /* JADX WARN: Code duplicated, block: B:326:0x05d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x06b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x05b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x07fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x07fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:? A[LOOP:2: B:302:0x07e9->B:345:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x07bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x07d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:? A[LOOP:3: B:291:0x07c5->B:348:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x06ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:? A[LOOP:4: B:271:0x06f5->B:351:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x059a -> B:203:0x05b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:223:0x0611 -> B:328:0x0618). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:240:0x0641 -> B:241:0x0647). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:284:0x0750
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.lang.String r36, int r37, java.lang.String r38, boolean r39, defpackage.InterfaceC4174fU r40) {
        /*
            Method dump skipped, instruction units count: 2096
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6518oD1.b(java.lang.String, int, java.lang.String, boolean, fU):java.lang.Object");
    }
}

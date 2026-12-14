package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class XM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C5412k6 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XM2(String str, String str2, C5412k6 c5412k6, Context context, InterfaceC6123mk1 interfaceC6123mk1, String str3, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = str2;
        this.V = c5412k6;
        this.W = context;
        this.X = interfaceC6123mk1;
        this.Y = str3;
        this.Z = c1833Rq;
        this.a0 = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new XM2(this.T, this.U, this.V, this.W, this.X, this.Y, (C1833Rq) this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (r13 == null) goto L22;
     */
    @Override // defpackage.AbstractC5337jp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(java.lang.Object r13) {
        /*
            r12 = this;
            XU r0 = defpackage.XU.O
            int r1 = r12.S
            UG2 r2 = defpackage.UG2.a
            r3 = 0
            r4 = 2
            android.content.Context r5 = r12.W
            r6 = 1
            if (r1 == 0) goto L24
            if (r1 == r6) goto L20
            if (r1 != r4) goto L18
            defpackage.Gg3.i(r13)     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            goto L66
        L15:
            r13 = move-exception
            goto Lae
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            defpackage.Gg3.i(r13)
            goto L44
        L24:
            defpackage.Gg3.i(r13)
            java.lang.String r13 = r12.T
            if (r13 == 0) goto L39
            boolean r1 = defpackage.AbstractC8011tn2.o(r13)
            r1 = r1 ^ r6
            if (r1 == 0) goto L33
            goto L34
        L33:
            r13 = r3
        L34:
            if (r13 != 0) goto L37
            goto L39
        L37:
            r8 = r13
            goto L47
        L39:
            r12.S = r6
            mk1 r13 = r12.X
            java.lang.Object r13 = defpackage.AbstractC6827pN2.j(r12, r13, r5)
            if (r13 != r0) goto L44
            return r0
        L44:
            java.lang.String r13 = (java.lang.String) r13
            goto L37
        L47:
            boolean r13 = defpackage.AbstractC8011tn2.o(r8)
            if (r13 == 0) goto L4e
            return r2
        L4e:
            uX r13 = defpackage.AbstractC5651l00.b     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            WM2 r1 = new WM2     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            java.lang.String r7 = r12.Y     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            java.lang.String r9 = r12.U     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            k6 r10 = r12.V     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            r11 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            r12.S = r4     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            java.lang.Object r13 = defpackage.AbstractC5030if3.h(r13, r1, r12)     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            if (r13 != r0) goto L66
            return r0
        L66:
            T7 r13 = (defpackage.T7) r13     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Exception -> L69
            r3 = r13
        L69:
            if (r3 != 0) goto L6c
            return r2
        L6c:
            java.io.File r13 = defpackage.AbstractC3806e6.a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "AGENTIC vision probe model="
            r13.<init>(r0)
            java.lang.String r0 = r12.U
            r13.append(r0)
            java.lang.String r0 = " sees="
            r13.append(r0)
            boolean r0 = r3.a
            defpackage.AbstractC8442vP2.j(r13, r0)
            k6 r13 = r12.V
            boolean r13 = r13.f
            if (r0 == r13) goto Lad
            android.content.Context r13 = r5.getApplicationContext()
            java.lang.String r1 = "maya_agentic"
            r3 = 0
            android.content.SharedPreferences r13 = r13.getSharedPreferences(r1, r3)
            android.content.SharedPreferences$Editor r13 = r13.edit()
            java.lang.String r1 = "llm_vision"
            r13.putBoolean(r1, r0)
            r13.apply()
            K7 r13 = defpackage.K7.d
            r13.a()
            Ai0 r13 = r12.Z
            mk1 r0 = r12.a0
            defpackage.AbstractC6827pN2.g(r13, r5, r0)
        Lad:
            return r2
        Lae:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.XM2.u(java.lang.Object):java.lang.Object");
    }
}

package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: cv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3489cv0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ EnumC7505rv0 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3489cv0(boolean z, EnumC7505rv0 enumC7505rv0, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = z;
        this.W = enumC7505rv0;
        this.X = context;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3489cv0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3489cv0 c3489cv0 = new C3489cv0(this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
        c3489cv0.U = obj;
        return c3489cv0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        if (r10.W == defpackage.EnumC7505rv0.P) goto L19;
     */
    @Override // defpackage.AbstractC5337jp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(java.lang.Object r11) {
        /*
            r10 = this;
            XU r0 = defpackage.XU.O
            int r1 = r10.T
            mk1 r2 = r10.a0
            android.content.Context r3 = r10.X
            r4 = 2
            mk1 r5 = r10.Z
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L29
            if (r1 == r7) goto L1f
            if (r1 != r4) goto L17
            defpackage.Gg3.i(r11)     // Catch: java.lang.Throwable -> L7f
            goto L7d
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1f:
            mk1 r1 = r10.S
            java.lang.Object r8 = r10.U
            WU r8 = (defpackage.WU) r8
            defpackage.Gg3.i(r11)
            goto L49
        L29:
            defpackage.Gg3.i(r11)
            java.lang.Object r11 = r10.U
            WU r11 = (defpackage.WU) r11
            uX r1 = defpackage.AbstractC5651l00.b
            Vu0 r8 = new Vu0
            r8.<init>(r3, r6)
            r10.U = r11
            mk1 r11 = r10.Y
            r10.S = r11
            r10.T = r7
            java.lang.Object r1 = defpackage.AbstractC5030if3.h(r1, r8, r10)
            if (r1 != r0) goto L46
            return r0
        L46:
            r9 = r1
            r1 = r11
            r11 = r9
        L49:
            java.util.List r11 = (java.util.List) r11
            r1.setValue(r11)
            int r11 = defpackage.Ve3.b(r5)
            int r11 = r11 + r7
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r5.setValue(r11)
            boolean r11 = r10.V
            if (r11 != 0) goto L64
            rv0 r11 = defpackage.EnumC7505rv0.P
            rv0 r1 = r10.W
            if (r1 != r11) goto L90
        L64:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r2.setValue(r11)
            uX r11 = defpackage.AbstractC5651l00.b     // Catch: java.lang.Throwable -> L7f
            Wu0 r1 = new Wu0     // Catch: java.lang.Throwable -> L7f
            r1.<init>(r3, r6)     // Catch: java.lang.Throwable -> L7f
            r10.U = r6     // Catch: java.lang.Throwable -> L7f
            r10.S = r6     // Catch: java.lang.Throwable -> L7f
            r10.T = r4     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r11 = defpackage.AbstractC5030if3.h(r11, r1, r10)     // Catch: java.lang.Throwable -> L7f
            if (r11 != r0) goto L7d
            return r0
        L7d:
            AH2 r11 = (defpackage.AH2) r11     // Catch: java.lang.Throwable -> L7f
        L7f:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r2.setValue(r11)
            int r11 = defpackage.Ve3.b(r5)
            int r11 = r11 + r7
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r5.setValue(r11)
        L90:
            UG2 r11 = defpackage.UG2.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3489cv0.u(java.lang.Object):java.lang.Object");
    }
}
